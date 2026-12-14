package com.duync.smart_wms_service.admin.service.contract;

import java.util.Collection;
import java.util.Map;

import com.duync.smart_wms_service.admin.service.contract.dto.UserDataScopeDto;
import com.duync.smart_wms_service.admin.service.contract.dto.UserSummaryDto;

// Hợp đồng giao tiếp cross-module mở ra cho inventory và order (Spring Modulith @NamedInterface("contract"))
public interface UserAccessContract {

    // Lấy thông tin phạm vi kho (allWarehouses + warehouseIds) của nhân viên đang đăng nhập
    UserDataScopeDto getCurrentUserDataScope();

    // Kiểm tra nhân viên hiện tại có quyền thao tác trên warehouseId hay không; không có quyền thì ném BusinessException 403
    void assertWarehouseAccess(Long warehouseId);

    // Tra cứu thông tin rút gọn (username, employeeCode, fullName) theo lô userIds, trả về Map<userId, UserSummaryDto>
    Map<Long, UserSummaryDto> findUserSummariesByIds(Collection<Long> userIds);
}
