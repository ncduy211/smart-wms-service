package com.duync.smart_wms_service.admin.service.impl;

import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.security.authentication.DisabledException;
import org.springframework.security.authentication.LockedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.duync.smart_wms_service.admin.constant.AdminConst;
import com.duync.smart_wms_service.admin.constant.AdminMessage;
import com.duync.smart_wms_service.admin.constant.enums.UserStatus;
import com.duync.smart_wms_service.admin.entity.User;
import com.duync.smart_wms_service.admin.model.dto.RolePermissionDto;
import com.duync.smart_wms_service.admin.repository.RolePermissionRepository;
import com.duync.smart_wms_service.admin.repository.RoleRepository;
import com.duync.smart_wms_service.admin.repository.UserRepository;
import com.duync.smart_wms_service.admin.service.AdminUserAccessService;
import com.duync.smart_wms_service.common.constant.CommonConst;
import com.duync.smart_wms_service.common.constant.CommonMessage;

import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class AdminUserAccessServiceImpl implements AdminUserAccessService {

    UserRepository userRepository;
    RoleRepository roleRepository;
    RolePermissionRepository rolePermissionRepository;

    // Lấy role của user nạp vào converter để map sang permission rồi lưu vào authority
    // Method này chạy ở tầng filter nên sẽ không đi qua GlobalExceptionHandler
    // -> Trả thẳng LockedException hoặc DisabledException để RestSecurityExceptionHandler bắt
    // Mỗi request đều sẽ gọi vào method này 1 lần để lấy role
    // Giữ trong cache để spam request không ảnh hưởng đến db
    @Override
    @Transactional
    @Cacheable(cacheNames = AdminConst.CACHE_USER_ROLES, key = "#keycloakId", condition = "#keycloakId != null")
    public Set<String> getRolesByKeycloakId(String keycloakId, String preferredUsername) {
        if (keycloakId == null || keycloakId.isBlank()) {
            throw new DisabledException(AdminMessage.USER_NOT_PROVISIONED);
        }

        // Tìm bằng sub trước, chỉ có những tài khoản được seed sẵn trong db (như ADMIN) thì khi đăng nhập lần đầu tiên mới không có sub
        // -> Tìm bằng username
        User user = userRepository.findByKeycloakIdAndIsDeleted(keycloakId, CommonConst.NOT_DELETED)
                .orElse(null);
        if (user == null) {
            if (preferredUsername == null || preferredUsername.isBlank()) {
                throw new DisabledException(AdminMessage.USER_NOT_PROVISIONED);
            }
            user = userRepository.findByUsernameAndIsDeleted(preferredUsername, CommonConst.NOT_DELETED)
                    .orElseThrow(() -> new DisabledException(AdminMessage.USER_NOT_PROVISIONED));
        }

        // Tài khoản được seed sẵn trong db sẽ không có sub của keycloak
        // -> Lưu luôn vào db
        if (user.getKeycloakId() == null) {
            user.setKeycloakId(keycloakId);
            userRepository.save(user);
        }
        if (!Objects.equals(user.getKeycloakId(), keycloakId)) {
            throw new DisabledException(AdminMessage.USER_NOT_PROVISIONED);
        }

        if (user.getStatus() == UserStatus.LOCKED) {
            throw new LockedException(CommonMessage.ACCOUNT_LOCKED);
        }
        if (user.getStatus() != UserStatus.ACTIVE) {
            throw new DisabledException(CommonMessage.ACCOUNT_DISABLED);
        }

        return roleRepository.findAllRoleCodesByUserId(user.getId(), CommonConst.NOT_DELETED);
    }

    // Lấy toàn bộ map role permission để nạp vào cache
    @Override
    @Transactional(readOnly = true)
    public Map<String, Set<String>> getAllRolePermissions() {
        List<RolePermissionDto> rolePermission = rolePermissionRepository
                .findAllRolesPermission(CommonConst.NOT_DELETED);

        return rolePermission.stream()
                .collect(Collectors.groupingBy(rp -> rp.getRoleCode(),
                        Collectors.mapping(rp -> rp.getPermissionCode(), Collectors.toSet())));
    }

    // Xóa cache chứa role của 1 user. Dùng khi chỉnh sửa hoặc xóa roles của 1 user
    @Override
    @CacheEvict(cacheNames = AdminConst.CACHE_USER_ROLES, key = "#keycloakId", condition = "#keycloakId != null")
    public void deleteUserRolesCache(String keycloakId) {
        log.debug("Đã xóa roles cache của keycloakId={}", keycloakId);
    }

    // Xóa roles cache của toàn bộ user. Dùng khi xóa role hoặc những thao tác ảnh hưởng đến nhiều user
    @Override
    @CacheEvict(cacheNames = AdminConst.CACHE_USER_ROLES, allEntries = true)
    public void deleteAllUserRolesCache() {
        log.debug("Đã xóa toàn bộ roles cache");
    }
}
