package lk.ashan.routenetlkserverapllication.module.user.model.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import jakarta.validation.constraints.NotEmpty;
import lombok.*;

import java.util.List;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Data transfer object for user role assign request")
public class UserRoleAssignRequestDto {

    @NotEmpty(message = "At least one role must be selected")
    @Schema(description = "Roles details")
    private List<RoleDto> roles;

}
