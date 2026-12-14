package com.duync.smart_wms_service.admin.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.duync.smart_wms_service.admin.entity.UserWarehouse;

public interface UserWarehouseRepository extends JpaRepository<UserWarehouse, Long> {

    @Query("""
            SELECT uw.warehouseId FROM UserWarehouse uw
            WHERE uw.userId = :userId AND
                  uw.isDeleted = :isDeleted
            """)
    List<Long> findWarehouseScope(@Param("userId") Long userId, @Param("isDeleted") Integer isDeleted);
}
