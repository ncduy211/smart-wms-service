package com.duync.smart_wms_service.admin.controller.web.api;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.duync.smart_wms_service.admin.model.response.CurrentUserResponse;
import com.duync.smart_wms_service.common.response.ApiResponse;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

// Tiền tố /admin do ModuleUrlPrefixConfig tự gắn -> URL đầy đủ: /admin/api/v1/auth/...
@Tag(name = "Auth", description = "Ngữ cảnh đăng nhập và hồ sơ cá nhân")
@RequestMapping("/api/v1/auth")
public interface AuthApi {

    @Operation(summary = "Lấy thông tin hồ sơ, vai trò, quyền và phạm vi kho của người đang đăng nhập")
    @GetMapping("/me")
    ApiResponse<CurrentUserResponse> getMe();
}
