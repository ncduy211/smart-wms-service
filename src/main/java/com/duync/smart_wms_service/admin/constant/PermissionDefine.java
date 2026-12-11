package com.duync.smart_wms_service.admin.constant;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;

// Bộ mã quyền chuẩn của phân hệ quản trị (dùng trong @RequiresPermission)
@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class PermissionDefine {

    // Quản lý nhân viên (USER_MGMT)
    public static final String USER_VIEW = "admin:user:view";
    public static final String USER_CREATE = "admin:user:create";
    public static final String USER_UPDATE = "admin:user:update";
    public static final String USER_DELETE = "admin:user:delete";
    public static final String USER_RESET_PASSWORD = "admin:user:reset_password";
    public static final String USER_ASSIGN_ROLE = "admin:user:assign_role";
    public static final String USER_ASSIGN_WAREHOUSE = "admin:user:assign_warehouse";

    // Quản lý vai trò (ROLE_MGMT)
    public static final String ROLE_VIEW = "admin:role:view";
    public static final String ROLE_CREATE = "admin:role:create";
    public static final String ROLE_UPDATE = "admin:role:update";
    public static final String ROLE_DELETE = "admin:role:delete";
    public static final String ROLE_ASSIGN_PERMISSION = "admin:role:assign_permission";

    // Quản lý menu & mã quyền (MENU_MGMT)
    public static final String MENU_VIEW = "admin:menu:view";
    public static final String MENU_CREATE = "admin:menu:create";
    public static final String MENU_UPDATE = "admin:menu:update";
    public static final String MENU_DELETE = "admin:menu:delete";
    public static final String PERMISSION_VIEW = "admin:permission:view";
}
