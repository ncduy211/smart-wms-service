package com.duync.smart_wms_service.admin.entity;

import java.time.LocalDate;
import java.time.LocalDateTime;

import com.duync.smart_wms_service.admin.constant.enums.Gender;
import com.duync.smart_wms_service.admin.constant.enums.UserStatus;
import com.duync.smart_wms_service.common.entity.BaseEntity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.FieldDefaults;

@Entity
@Table(name = "users")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class User extends BaseEntity {

    @Column(name = "keycloak_id", length = 64, unique = true)
    String keycloakId;

    @Column(name = "username", nullable = false, unique = true, length = 100)
    String username;

    @Column(name = "employee_code", nullable = false, unique = true, length = 30)
    String employeeCode;

    @Column(name = "email", nullable = false, unique = true, length = 150)
    String email;

    @Column(name = "full_name", nullable = false, length = 150)
    String fullName;

    @Enumerated(EnumType.STRING)
    @Column(name = "gender", length = 10)
    Gender gender;

    @Column(name = "birth_date")
    LocalDate birthDate;

    @Column(name = "phone", length = 20)
    String phone;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 20)
    @Builder.Default
    UserStatus status = UserStatus.ACTIVE;

    @Column(name = "all_warehouses", nullable = false)
    @Builder.Default
    Boolean allWarehouses = false;

    @Column(name = "last_login_at")
    LocalDateTime lastLoginAt;
}
