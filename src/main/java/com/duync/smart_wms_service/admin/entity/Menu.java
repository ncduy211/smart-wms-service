package com.duync.smart_wms_service.admin.entity;

import com.duync.smart_wms_service.common.entity.BaseEntity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.FieldDefaults;

@Entity
@Table(name = "menus")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Menu extends BaseEntity {

    @Column(name = "parent_id")
    Long parentId;

    @Column(name = "code", nullable = false, unique = true, length = 60)
    String code;

    @Column(name = "name", nullable = false, length = 120)
    String name;

    @Column(name = "route_path", length = 200)
    String routePath;

    @Column(name = "icon", length = 80)
    String icon;

    @Column(name = "icon_color", length = 30)
    String iconColor;

    @Column(name = "sort_order", nullable = false)
    @Builder.Default
    Integer sortOrder = 0;

    @Column(name = "is_public", nullable = false)
    @Builder.Default
    Boolean isPublic = false;

    @Column(name = "active", nullable = false)
    @Builder.Default
    Boolean active = true;
}
