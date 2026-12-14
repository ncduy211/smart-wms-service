package com.duync.smart_wms_service.admin.repository;

import java.util.List;
import java.util.Set;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.duync.smart_wms_service.admin.entity.Role;

public interface RoleRepository extends JpaRepository<Role, Long>, JpaSpecificationExecutor<Role> {

    @Query("""
                SELECT r FROM Role r
                JOIN UserRole ur ON r.id = ur.roleId
                WHERE ur.userId = :userId AND
                      r.isDeleted = :isDeleted AND
                      ur.isDeleted = :isDeleted
            """)
    List<Role> findAllRolesByUserId(@Param("userId") Long userId, @Param("isDeleted") Integer isDeleted);

    // Chỉ lấy role code. Dùng khi lấy code nạp vào converter
    @Query("""
                SELECT r.code FROM Role r
                JOIN UserRole ur ON r.id = ur.roleId
                WHERE ur.userId = :userId AND
                      r.isDeleted = :isDeleted AND
                      ur.isDeleted = :isDeleted
            """)
    Set<String> findAllRoleCodesByUserId(@Param("userId") Long userId, @Param("isDeleted") Integer isDeleted);
}
