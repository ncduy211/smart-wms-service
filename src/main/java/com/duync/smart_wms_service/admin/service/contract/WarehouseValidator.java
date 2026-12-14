package com.duync.smart_wms_service.admin.service.contract;

import java.util.Collection;

// Hook tùy chọn để module inventory triển khai kiểm tra danh sách warehouseId có tồn tại và đang hoạt động hay không.
// Khi module inventory chưa có bean triển khai, admin chỉ kiểm tra warehouseId > 0.
public interface WarehouseValidator {

    void validateActiveWarehouses(Collection<Long> warehouseIds);
}
