package com.duync.smart_wms_service.admin.service.contract.dto;

import java.util.Set;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.FieldDefaults;

// Thông tin phạm vi kho (Data Scope) của nhân viên hiện tại, mở ra cho các module inventory/order
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class UserDataScopeDto {

    Long userId;
    String username;
    String fullName;
    boolean allWarehouses;
    Set<Long> warehouseIds;
}
