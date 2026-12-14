package com.duync.smart_wms_service.admin.repository;

import java.util.Set;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.duync.smart_wms_service.admin.entity.Permission;

public interface PermissionRepository extends JpaRepository<Permission, Long>, JpaSpecificationExecutor<Permission> {

    @Query("SELECT p.code FROM Permission p WHERE p.isDeleted = :isDeleted")
    Set<String> findAllCodesByIsDeleted(@Param("isDeleted") Integer isDeleted);
}
