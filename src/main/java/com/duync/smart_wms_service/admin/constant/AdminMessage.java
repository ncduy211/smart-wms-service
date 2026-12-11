package com.duync.smart_wms_service.admin.constant;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;

// Các câu thông báo lỗi nghiệp vụ của phân hệ admin (dùng trong Service & Exception)
@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class AdminMessage {

    // Xác thực & phạm vi dữ liệu kho
    public static final String USER_NOT_PROVISIONED = "Tài khoản chưa được khai báo trên hệ thống";
    public static final String WAREHOUSE_ACCESS_DENIED = "Bạn không có quyền thao tác trên kho này";

    // Nhân viên (users)
    public static final String USER_NOT_FOUND = "Không tìm thấy nhân viên";
    public static final String USERNAME_EXISTS = "Tên đăng nhập đã tồn tại";
    public static final String EMAIL_EXISTS = "Email đã được sử dụng";
    public static final String EMPLOYEE_CODE_EXISTS = "Mã nhân viên đã tồn tại";
    public static final String CANNOT_CHANGE_OWN_STATUS = "Không thể tự thay đổi trạng thái tài khoản của chính mình";
    public static final String CANNOT_DELETE_SELF = "Không thể tự xóa tài khoản của chính mình";
    public static final String USER_NO_KEYCLOAK_LINK = "Nhân viên chưa được liên kết tài khoản Keycloak";
    public static final String ROLE_INACTIVE_OR_NOT_FOUND = "Một hoặc nhiều vai trò không tồn tại hoặc đang ngừng hoạt động";
    public static final String WAREHOUSE_ID_DUPLICATE = "Danh sách kho được gán không được trùng lặp";
    public static final String WAREHOUSE_DEFAULT_MULTIPLE = "Chỉ được chọn tối đa một kho mặc định";
    public static final String WAREHOUSE_NOT_FOUND = "Kho không tồn tại hoặc đã ngừng hoạt động";

    // Vai trò (roles)
    public static final String ROLE_NOT_FOUND = "Không tìm thấy vai trò";
    public static final String ROLE_CODE_EXISTS = "Mã vai trò đã tồn tại";
    public static final String SYSTEM_ROLE_CANNOT_DELETE = "Không thể xóa vai trò hệ thống";
    public static final String ADMIN_ROLE_CANNOT_DISABLE = "Không thể tắt hoạt động vai trò quản trị hệ thống";
    public static final String ROLE_IN_USE = "Vai trò đang được gán cho %d nhân viên, vui lòng gỡ trước khi xóa";
    public static final String PERMISSION_NOT_FOUND_IN_LIST = "Một hoặc nhiều mã quyền không tồn tại trong hệ thống";

    // Menu & Mã quyền (menus, permissions)
    public static final String MENU_NOT_FOUND = "Không tìm thấy menu";
    public static final String MENU_PARENT_NOT_FOUND = "Không tìm thấy menu cha";
    public static final String MENU_CODE_EXISTS = "Mã menu đã tồn tại";
    public static final String MENU_SELF_PARENT = "Menu không thể chọn chính nó làm menu cha";
    public static final String MENU_CYCLIC_PARENT = "Không thể chọn menu con hoặc cháu làm menu cha";
    public static final String MENU_GROUP_CANNOT_HAVE_PERMISSIONS = "Menu nhóm cha không được phép khai báo mã quyền";
    public static final String MENU_HAS_CHILDREN = "Menu còn menu con, vui lòng xóa hết menu con trước";
    public static final String PERMISSION_NOT_FOUND = "Không tìm thấy mã quyền";
    public static final String PERMISSION_CODE_DUPLICATE_IN_REQUEST = "Mã quyền '%s' bị trùng trong danh sách gửi lên";
    public static final String PERMISSION_CODE_BELONGS_TO_OTHER_MENU = "Mã quyền '%s' đang thuộc menu '%s'";

    // Đồng bộ Keycloak Admin REST API
    public static final String KEYCLOAK_TOKEN_FAILED = "Không thể lấy token quản trị từ Keycloak";
    public static final String KEYCLOAK_USER_ALREADY_EXISTS = "Tài khoản đã tồn tại trên Keycloak";
    public static final String KEYCLOAK_CREATE_USER_FAILED = "Không thể tạo tài khoản trên Keycloak";
    public static final String KEYCLOAK_UPDATE_USER_FAILED = "Không thể cập nhật thông tin tài khoản trên Keycloak";
    public static final String KEYCLOAK_RESET_PASSWORD_FAILED = "Không thể đặt lại mật khẩu trên Keycloak";
    public static final String KEYCLOAK_DELETE_USER_FAILED = "Không thể xóa tài khoản trên Keycloak";
    public static final String KEYCLOAK_SYNC_ERROR = "Lỗi đồng bộ dữ liệu với Keycloak";
}
