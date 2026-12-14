package com.duync.smart_wms_service.admin.service.contract.dto;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.FieldDefaults;

// Thông tin rút gọn của nhân viên, dùng để module khác hiển thị tên người lập/duyệt phiếu mà không JOIN chéo bảng
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class UserSummaryDto {

    Long id;
    String username;
    String employeeCode;
    String fullName;
}
