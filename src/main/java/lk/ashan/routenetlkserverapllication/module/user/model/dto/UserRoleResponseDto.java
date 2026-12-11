package lk.ashan.routenetlkserverapllication.module.user.model.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.util.List;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Response DTO containing user role assignments")
public class UserRoleResponseDto {
    @Schema(description = "User ID", example = "1")
    private Integer userId;

    @Schema(description = "Username", example = "john_doe")
    private String username;

    @Schema(description = "List of assigned roles")
    private List<RoleDto> roles;
}
