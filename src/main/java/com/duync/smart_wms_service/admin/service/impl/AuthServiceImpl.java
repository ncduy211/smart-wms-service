package com.duync.smart_wms_service.admin.service.impl;

import java.util.List;
import java.util.Set;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.duync.smart_wms_service.admin.constant.AdminMessage;
import com.duync.smart_wms_service.admin.entity.User;
import com.duync.smart_wms_service.admin.mapper.RoleMapper;
import com.duync.smart_wms_service.admin.mapper.UserMapper;
import com.duync.smart_wms_service.admin.model.response.CurrentUserResponse;
import com.duync.smart_wms_service.admin.model.response.RoleSummaryResponse;
import com.duync.smart_wms_service.admin.repository.PermissionRepository;
import com.duync.smart_wms_service.admin.repository.RoleRepository;
import com.duync.smart_wms_service.admin.repository.UserRepository;
import com.duync.smart_wms_service.admin.repository.UserWarehouseRepository;
import com.duync.smart_wms_service.admin.service.AuthService;
import com.duync.smart_wms_service.common.constant.CommonConst;
import com.duync.smart_wms_service.common.constant.CommonMessage;
import com.duync.smart_wms_service.common.exception.BusinessException;
import com.duync.smart_wms_service.common.exception.ResourceNotFoundException;
import com.duync.smart_wms_service.common.util.SecurityUtil;

import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class AuthServiceImpl implements AuthService {

    UserRepository userRepository;
    RoleRepository roleRepository;
    PermissionRepository permissionRepository;
    UserWarehouseRepository userWarehouseRepository;
    UserMapper userMapper;
    RoleMapper roleMapper;

    // Trả về thông tin user hiện tại. Dùng khi xác thực thông tin lần đầu
    @Override
    @Transactional(readOnly = true)
    public CurrentUserResponse getMe() {
        User currentUser = getCurrentUser();

        return buildCurrentUserResponse(currentUser);
    }

    // Lấy toàn bộ thông tin của user gửi request
    private User getCurrentUser() {
        String sub = SecurityUtil.getKeycloakId()
                .orElseThrow(() -> new BusinessException(HttpStatus.UNAUTHORIZED, CommonMessage.UNAUTHORIZED));

        return userRepository.findByKeycloakIdAndIsDeleted(sub, CommonConst.NOT_DELETED)
                .orElseThrow(() -> new ResourceNotFoundException(AdminMessage.USER_NOT_FOUND));
    }

    // Tổng hợp current user response từ danh sách role, permission, phạm vi warehouse
    private CurrentUserResponse buildCurrentUserResponse(User user) {
        List<RoleSummaryResponse> roleResponses = roleMapper.toSummaryResponses(
                roleRepository.findAllRolesByUserId(user.getId(), CommonConst.NOT_DELETED));

        Set<String> permissions;
        if (SecurityUtil.hasRole(CommonConst.ROLE_ADMIN)) {
            permissions = permissionRepository.findAllCodesByIsDeleted(CommonConst.NOT_DELETED);
        } else {
            permissions = SecurityUtil.getPermissions();
        }

        // Kiểm tra an toàn. Tránh trường hợp xấu nhất là allWarehouses bị null
        boolean allWarehouses = Boolean.TRUE.equals(user.getAllWarehouses());
        List<Long> warehouseScope = allWarehouses
                ? List.of()
                : userWarehouseRepository.findWarehouseScope(user.getId(), CommonConst.NOT_DELETED);

        return userMapper.toCurrentUserResponse(user, roleResponses, permissions, warehouseScope);
    }
}
