package com.duync.smart_wms_service.admin.constant;

import java.util.Locale;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;

// Các hằng số kỹ thuật, regex, giới hạn độ dài và tên field riêng của phân hệ admin
@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class AdminConst {

    // Tên cache Spring/Caffeine (tải danh sách vai trò theo user)
    public static final String CACHE_USER_ROLES = "userRoles";

    // Mã vai trò hệ thống (ROLE_ADMIN tái sử dụng từ CommonConst.ROLE_ADMIN)
    public static final String ROLE_WH_MANAGER = "WH_MANAGER";
    public static final String ROLE_WH_STAFF = "WH_STAFF";
    public static final String ROLE_SALE = "SALE";

    // Ngưỡng cập nhật last_login_at khi gọi /auth/me và sắp xếp menu tiếng Việt
    public static final long LAST_LOGIN_UPDATE_INTERVAL_MINUTES = 5L;
    public static final int DEFAULT_SORT_ORDER = 0;
    public static final Locale VI_LOCALE = Locale.of("vi", "VN");

    // Tham số kỹ thuật cho Keycloak Admin REST Client
    public static final long KEYCLOAK_TOKEN_EXPIRY_BUFFER_SECONDS = 30L;
    public static final int KEYCLOAK_CONNECT_TIMEOUT_SECONDS = 5;
    public static final int KEYCLOAK_READ_TIMEOUT_SECONDS = 10;
    public static final String KEYCLOAK_GRANT_TYPE_CLIENT_CREDENTIALS = "client_credentials";
    public static final String KEYCLOAK_CREDENTIAL_TYPE_PASSWORD = "password";

    // Biểu thức chính quy kiểm tra định dạng dữ liệu đầu vào (@Pattern)
    public static final String USERNAME_REGEX = "^[a-zA-Z0-9._-]+$";
    public static final String EMPLOYEE_CODE_REGEX = "^[A-Za-z0-9_-]+$";
    public static final String PHONE_REGEX = "^[0-9+\\-\\s()]{8,20}$";
    public static final String ROLE_CODE_REGEX = "^[A-Z][A-Z0-9_]*[A-Z0-9]$";
    public static final String MENU_CODE_REGEX = "^[A-Z][A-Z0-9_]*[A-Z0-9]$";
    public static final String PERMISSION_CODE_REGEX = "^[a-z0-9_]+(:[a-z0-9_]+)+$";
    public static final String ROUTE_PATH_REGEX = "^/[a-zA-Z0-9/_-]*$";

    // Giới hạn độ dài khớp schema bảng users
    public static final int USERNAME_MIN = 3;
    public static final int USERNAME_MAX = 100;
    public static final int EMPLOYEE_CODE_MAX = 30;
    public static final int EMAIL_MAX = 150;
    public static final int FULL_NAME_MAX = 150;
    public static final int GENDER_MAX = 10;
    public static final int PHONE_MAX = 20;
    public static final int AVATAR_URL_MAX = 500;
    public static final int PASSWORD_MIN = 6;
    public static final int PASSWORD_MAX = 100;

    // Giới hạn độ dài khớp schema bảng roles
    public static final int ROLE_CODE_MAX = 50;
    public static final int ROLE_NAME_MAX = 100;
    public static final int ROLE_DESC_MAX = 255;

    // Giới hạn độ dài khớp schema bảng menus
    public static final int MENU_CODE_MAX = 60;
    public static final int MENU_NAME_MAX = 120;
    public static final int ROUTE_PATH_MAX = 200;
    public static final int ICON_MAX = 80;
    public static final int ICON_COLOR_MAX = 30;

    // Giới hạn độ dài khớp schema bảng permissions
    public static final int PERMISSION_CODE_MAX = 100;
    public static final int PERMISSION_NAME_MAX = 200;
    public static final int PERMISSION_MODULE_MAX = 50;
    public static final int PERMISSION_DESC_MAX = 255;

    // Tên field trả về trong fieldErrors khi lỗi 400/409
    public static final String FIELD_USERNAME = "username";
    public static final String FIELD_EMAIL = "email";
    public static final String FIELD_EMPLOYEE_CODE = "employeeCode";
    public static final String FIELD_CODE = "code";
    public static final String FIELD_PARENT_ID = "parentId";
    public static final String FIELD_PERMISSIONS = "permissions";
    public static final String FIELD_ROLE_IDS = "roleIds";
    public static final String FIELD_WAREHOUSES = "warehouses";
}
