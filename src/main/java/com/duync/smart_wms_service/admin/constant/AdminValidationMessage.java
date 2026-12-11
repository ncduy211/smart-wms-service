package com.duync.smart_wms_service.admin.constant;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;

// Các câu thông báo kiểm tra dữ liệu đầu vào (@Valid) cho Request DTO của phân hệ admin
@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class AdminValidationMessage {

    // Nhân viên (User)
    public static final String USERNAME_REQUIRED = "Tên đăng nhập không được để trống";
    public static final String USERNAME_SIZE = "Tên đăng nhập phải từ {min} đến {max} ký tự";
    public static final String USERNAME_INVALID = "Tên đăng nhập chỉ được chứa chữ không dấu, số, dấu chấm, gạch dưới và gạch ngang";
    public static final String EMPLOYEE_CODE_REQUIRED = "Mã nhân viên không được để trống";
    public static final String EMPLOYEE_CODE_MAX = "Mã nhân viên tối đa {max} ký tự";
    public static final String EMPLOYEE_CODE_INVALID = "Mã nhân viên chỉ được chứa chữ không dấu, số, gạch dưới và gạch ngang";
    public static final String EMAIL_REQUIRED = "Email không được để trống";
    public static final String EMAIL_INVALID = "Email không đúng định dạng";
    public static final String EMAIL_MAX = "Email tối đa {max} ký tự";
    public static final String FULL_NAME_REQUIRED = "Họ và tên không được để trống";
    public static final String FULL_NAME_MAX = "Họ và tên tối đa {max} ký tự";
    public static final String PHONE_INVALID = "Số điện thoại không đúng định dạng";
    public static final String AVATAR_URL_MAX = "Đường dẫn ảnh đại diện tối đa {max} ký tự";
    public static final String PASSWORD_REQUIRED = "Mật khẩu không được để trống";
    public static final String PASSWORD_SIZE = "Mật khẩu phải từ {min} đến {max} ký tự";
    public static final String STATUS_REQUIRED = "Trạng thái tài khoản không được để trống";
    public static final String ROLE_IDS_REQUIRED = "Danh sách vai trò không được để trống";
    public static final String WAREHOUSE_ID_REQUIRED = "Mã kho không được để trống";
    public static final String WAREHOUSE_ID_INVALID = "Mã kho phải là số nguyên dương";

    // Vai trò (Role)
    public static final String ROLE_CODE_REQUIRED = "Mã vai trò không được để trống";
    public static final String ROLE_CODE_MAX = "Mã vai trò tối đa {max} ký tự";
    public static final String ROLE_CODE_INVALID = "Mã vai trò chỉ gồm chữ in hoa không dấu, số và gạch dưới, bắt đầu bằng chữ cái và không kết thúc bằng gạch dưới";
    public static final String ROLE_NAME_REQUIRED = "Tên vai trò không được để trống";
    public static final String ROLE_NAME_MAX = "Tên vai trò tối đa {max} ký tự";
    public static final String ROLE_DESC_MAX = "Mô tả vai trò tối đa {max} ký tự";
    public static final String PERMISSION_IDS_REQUIRED = "Danh sách mã quyền không được để trống";

    // Menu & Mã quyền (Menu, Permission)
    public static final String MENU_CODE_REQUIRED = "Mã menu không được để trống";
    public static final String MENU_CODE_MAX = "Mã menu tối đa {max} ký tự";
    public static final String MENU_CODE_INVALID = "Mã menu chỉ gồm chữ in hoa không dấu, số và gạch dưới, bắt đầu bằng chữ cái và không kết thúc bằng gạch dưới";
    public static final String MENU_NAME_REQUIRED = "Tên menu không được để trống";
    public static final String MENU_NAME_MAX = "Tên menu tối đa {max} ký tự";
    public static final String ROUTE_PATH_MAX = "Đường dẫn menu tối đa {max} ký tự";
    public static final String ROUTE_PATH_INVALID = "Đường dẫn menu phải bắt đầu bằng dấu '/' và không chứa khoảng trắng";
    public static final String ICON_MAX = "Tên icon tối đa {max} ký tự";
    public static final String ICON_COLOR_MAX = "Mã màu icon tối đa {max} ký tự";
    public static final String PERMISSION_CODE_REQUIRED = "Mã quyền không được để trống";
    public static final String PERMISSION_CODE_MAX = "Mã quyền tối đa {max} ký tự";
    public static final String PERMISSION_CODE_INVALID = "Mã quyền phải có dạng module:resource:action (chữ thường, số và gạch dưới)";
    public static final String PERMISSION_NAME_REQUIRED = "Tên quyền không được để trống";
    public static final String PERMISSION_NAME_MAX = "Tên quyền tối đa {max} ký tự";
    public static final String PERMISSION_MODULE_MAX = "Tên phân hệ tối đa {max} ký tự";
    public static final String PERMISSION_DESC_MAX = "Mô tả quyền tối đa {max} ký tự";
}
