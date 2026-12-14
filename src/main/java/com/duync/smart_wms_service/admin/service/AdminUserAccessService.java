package com.duync.smart_wms_service.admin.service;

import com.duync.smart_wms_service.common.security.UserAccessLoader;

// Mở rộng UserAccessLoader của common để thêm hàm xóa cache vai trò khi admin khóa/xóa/đổi vai trò nhân viên
public interface AdminUserAccessService extends UserAccessLoader {

    // Xóa cache userRoles của 1 nhân viên theo keycloakId (gọi sau khi đổi trạng thái, xóa, hoặc đổi vai trò user)
    void deleteUserRolesCache(String keycloakId);

    // Xóa toàn bộ cache userRoles (gọi khi xóa vai trò hoặc có thay đổi ảnh hưởng nhiều nhân viên)
    void deleteAllUserRolesCache();
}
