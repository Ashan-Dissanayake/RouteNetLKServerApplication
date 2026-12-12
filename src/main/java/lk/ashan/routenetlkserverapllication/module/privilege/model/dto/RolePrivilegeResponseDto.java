package lk.ashan.routenetlkserverapllication.module.privilege.model.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import lombok.*;

import java.util.List;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Response payload containing role privilege details")
public class RolePrivilegeResponseDto {
    @Schema(description = "Unique identifier for role id", example = "1")
    private Integer roleId;
    @Schema(description = "Name of the role privilege", example = "Add")
    private String roleName;
    @Schema(description = "Privileges details")
    private List<PrivilegeResponseDto> privileges;

}
