package com.duync.smart_wms_service.admin.repository;

import java.util.Collection;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import com.duync.smart_wms_service.admin.entity.User;

public interface UserRepository extends JpaRepository<User, Long>, JpaSpecificationExecutor<User> {

    Optional<User> findByKeycloakIdAndIsDeleted(String keycloakId, Integer isDeleted);

    Optional<User> findByUsernameAndIsDeleted(String username, Integer isDeleted);

    List<User> findAllByIdInAndIsDeleted(Collection<Long> ids, Integer isDeleted);
}
