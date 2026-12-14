package com.duync.smart_wms_service.admin.service;

import com.duync.smart_wms_service.admin.model.response.CurrentUserResponse;

// Nghiệp vụ ngữ cảnh đăng nhập và hồ sơ cá nhân (/admin/api/v1/auth/me)
public interface AuthService {

    // Lấy thông tin hồ sơ, vai trò, danh sách mã quyền và phạm vi kho của người đang đăng nhập
    CurrentUserResponse getMe();
}
