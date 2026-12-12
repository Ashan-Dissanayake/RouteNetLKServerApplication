package lk.ashan.routenetlkserverapllication.module.privilege.model.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import lk.ashan.routenetlkserverapllication.module.user.model.dto.RoleDto;
import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Response payload containing privilege details")
public class PrivilegeResponseDto {
    @Schema(description = "Unique identifier for id", example = "1")
    private Integer id;
    @Schema(description = "Authority of the privilege", example = "employee-insert")
    private String authority;
    @Schema(description = "Module details")
    private ModuleDto module;
    @Schema(description = "Operation details")
    private OperationDto operation;
    @Schema(description = "Role details")
    private RoleDto role;
}
