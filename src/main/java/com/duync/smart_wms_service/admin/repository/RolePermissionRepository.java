package com.duync.smart_wms_service.admin.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.duync.smart_wms_service.admin.entity.RolePermission;
import com.duync.smart_wms_service.admin.model.dto.RolePermissionDto;

public interface RolePermissionRepository extends JpaRepository<RolePermission, Long> {

    @Query("""
            SELECT new com.duync.smart_wms_service.admin.model.dto.RolePermissionDto(r.code, p.code)
            FROM RolePermission rp
            JOIN Role r ON r.id = rp.roleId
            JOIN Permission p ON p.id = rp.permissionId
            WHERE r.isDeleted = :isDeleted AND
                  p.isDeleted = :isDeleted AND
                  rp.isDeleted = :isDeleted
            """)
    List<RolePermissionDto> findAllRolesPermission(@Param("isDeleted") Integer isDeleted);
}
