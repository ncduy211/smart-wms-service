package com.duync.smart_wms_service.admin.model.response;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.FieldDefaults;

// Thông tin rút gọn của Vai trò (dùng chung trong /auth/me, dropdown chọn Role, và danh sách User)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class RoleSummaryResponse {

    Long id;
    String code;
    String name;
}
