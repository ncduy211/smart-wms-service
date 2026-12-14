package com.duync.smart_wms_service.admin.model.request;

import java.time.LocalDate;

import com.duync.smart_wms_service.admin.constant.AdminConst;
import com.duync.smart_wms_service.admin.constant.AdminValidationMessage;
import com.duync.smart_wms_service.admin.constant.enums.Gender;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.FieldDefaults;

// Dữ liệu nhân viên tự cập nhật hồ sơ cá nhân qua PUT /admin/api/v1/auth/me
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class UpdateProfileRequest {

    @NotBlank(message = AdminValidationMessage.FULL_NAME_REQUIRED)
    @Size(max = AdminConst.FULL_NAME_MAX, message = AdminValidationMessage.FULL_NAME_MAX)
    String fullName;

    Gender gender;

    LocalDate birthDate;

    @Pattern(regexp = AdminConst.PHONE_REGEX, message = AdminValidationMessage.PHONE_INVALID)
    String phone;
}
