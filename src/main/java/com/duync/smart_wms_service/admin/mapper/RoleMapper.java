package com.duync.smart_wms_service.admin.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

import com.duync.smart_wms_service.admin.entity.Role;
import com.duync.smart_wms_service.admin.model.response.RoleSummaryResponse;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.ERROR)
public interface RoleMapper {

    RoleSummaryResponse toSummaryResponse(Role role);

    List<RoleSummaryResponse> toSummaryResponses(List<Role> roles);
}
