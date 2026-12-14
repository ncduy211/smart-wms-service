package com.duync.smart_wms_service.admin.service.impl;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.duync.smart_wms_service.admin.constant.AdminMessage;
import com.duync.smart_wms_service.admin.entity.User;
import com.duync.smart_wms_service.admin.mapper.UserMapper;
import com.duync.smart_wms_service.admin.repository.UserRepository;
import com.duync.smart_wms_service.admin.repository.UserWarehouseRepository;
import com.duync.smart_wms_service.admin.service.contract.UserAccessContract;
import com.duync.smart_wms_service.admin.service.contract.dto.UserDataScopeDto;
import com.duync.smart_wms_service.admin.service.contract.dto.UserSummaryDto;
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
public class UserAccessContractImpl implements UserAccessContract {

    UserRepository userRepository;
    UserWarehouseRepository userWarehouseRepository;
    UserMapper userMapper;

    // Lấy phạm vi các kho user hiện tại được phép truy cập
    @Override
    @Transactional(readOnly = true)
    public UserDataScopeDto getCurrentUserDataScope() {
        User user = getCurrentUser();

        // Kiểm tra an toàn. Tránh trường hợp xấu nhất là allWarehouses bị null
        boolean allWarehouses = Boolean.TRUE.equals(user.getAllWarehouses());
        List<Long> warehouseScope = allWarehouses
                ? List.of()
                : userWarehouseRepository.findWarehouseScope(user.getId(), CommonConst.NOT_DELETED);

        return userMapper.toDataScopeDto(user, allWarehouses, warehouseScope);
    }

    // Kiểm tra nhân viên hiện tại có quyền thao tác trên kho này hay không
    @Override
    @Transactional(readOnly = true)
    public void assertWarehouseAccess(Long warehouseId) {
        if (warehouseId == null) {
            throw new BusinessException(HttpStatus.BAD_REQUEST, CommonMessage.VALIDATION_ERROR);
        }

        UserDataScopeDto scope = getCurrentUserDataScope();
        if (scope.isAllWarehouses() || scope.getWarehouseIds().contains(warehouseId)) {
            return;
        }

        throw new BusinessException(HttpStatus.FORBIDDEN, AdminMessage.WAREHOUSE_ACCESS_DENIED);
    }

    // Lấy thông tin rút gọn của user
    @Override
    @Transactional(readOnly = true)
    public Map<Long, UserSummaryDto> findUserSummariesByIds(Collection<Long> userIds) {
        if (userIds == null || userIds.isEmpty()) {
            return Map.of();
        }

        Set<Long> distinctIds = userIds.stream()
                .filter(Objects::nonNull)
                .collect(Collectors.toSet());
        if (distinctIds.isEmpty()) {
            return Map.of();
        }

        return userRepository.findAllByIdInAndIsDeleted(distinctIds, CommonConst.NOT_DELETED)
                .stream()
                .map(user -> userMapper.toSummaryDto(user))
                .collect(Collectors.toMap(user -> user.getId(), user -> user, (u1, u2) -> u1));
    }

    // Lấy thông tin user hiện tại bằng sub
    private User getCurrentUser() {
        String sub = SecurityUtil.getKeycloakId()
                .orElseThrow(() -> new BusinessException(HttpStatus.UNAUTHORIZED, CommonMessage.UNAUTHORIZED));

        return userRepository.findByKeycloakIdAndIsDeleted(sub, CommonConst.NOT_DELETED)
                .orElseThrow(() -> new ResourceNotFoundException(AdminMessage.USER_NOT_FOUND));
    }
}
