package com.duync.smart_wms_service.admin.controller.web;

import org.springframework.web.bind.annotation.RestController;

import com.duync.smart_wms_service.admin.controller.web.api.AuthApi;
import com.duync.smart_wms_service.admin.model.response.CurrentUserResponse;
import com.duync.smart_wms_service.admin.service.AuthService;
import com.duync.smart_wms_service.common.constant.CommonMessage;
import com.duync.smart_wms_service.common.response.ApiResponse;
import com.duync.smart_wms_service.common.response.ApiResponseFactory;

import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;

@RestController
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class AuthController implements AuthApi {

    AuthService authService;
    ApiResponseFactory apiResponseFactory;

    @Override
    public ApiResponse<CurrentUserResponse> getMe() {
        return apiResponseFactory.success(authService.getMe(), CommonMessage.SUCCESS);
    }
}
