package com.duync.smart_wms_service.admin.mapper;

import java.util.List;
import java.util.Set;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

import com.duync.smart_wms_service.admin.entity.User;
import com.duync.smart_wms_service.admin.model.response.CurrentUserResponse;
import com.duync.smart_wms_service.admin.model.response.RoleSummaryResponse;
import com.duync.smart_wms_service.admin.service.contract.dto.UserDataScopeDto;
import com.duync.smart_wms_service.admin.service.contract.dto.UserSummaryDto;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.ERROR)
public interface UserMapper {

    UserSummaryDto toSummaryDto(User user);

    @Mapping(target = "userId", source = "user.id")
    @Mapping(target = "allWarehouses", source = "allWarehouses")
    @Mapping(target = "warehouseIds", source = "warehouseIds")
    UserDataScopeDto toDataScopeDto(User user, boolean allWarehouses, List<Long> warehouseIds);

    @Mapping(target = "roles", source = "roles")
    @Mapping(target = "permissions", source = "permissions")
    @Mapping(target = "warehouseIds", source = "warehouseIds")
    CurrentUserResponse toCurrentUserResponse(
            User user,
            List<RoleSummaryResponse> roles,
            Set<String> permissions,
            List<Long> warehouseIds);
}
