package com.duync.smart_wms_service.admin.entity;

import com.duync.smart_wms_service.common.entity.BaseEntity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.FieldDefaults;

@Entity
@Table(
        name = "user_warehouses",
        uniqueConstraints = @UniqueConstraint(name = "uk_user_warehouses", columnNames = { "user_id", "warehouse_id" }))
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class UserWarehouse extends BaseEntity {

    @Column(name = "user_id", nullable = false)
    Long userId;

    @Column(name = "warehouse_id", nullable = false)
    Long warehouseId;

    @Column(name = "is_default", nullable = false)
    @Builder.Default
    Boolean isDefault = false;
}
