package com.duync.smart_wms_service.admin.model.response;

import java.time.LocalDate;
import java.util.List;
import java.util.Set;

import com.duync.smart_wms_service.admin.constant.enums.Gender;
import com.duync.smart_wms_service.admin.constant.enums.UserStatus;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.FieldDefaults;

// Thông tin ngữ cảnh người đăng nhập hiện tại trả về từ GET/PUT /admin/api/v1/auth/me
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class CurrentUserResponse {

    Long id;
    String username;
    String employeeCode;
    String email;
    String fullName;
    Gender gender;
    LocalDate birthDate;
    String phone;
    UserStatus status;
    Boolean allWarehouses;
    List<Long> warehouseIds;
    List<RoleSummaryResponse> roles;
    Set<String> permissions;
}
