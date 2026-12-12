package lk.ashan.routenetlkserverapllication.module.user.model.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
@Schema(description = "DTO representing an authority role")
public class RoleDto {
    @Schema(description = "Role ID", example = "1")
    private Integer id;

    @Schema(description = "Role name", example = "ROLE_ADMIN")
    private String name;
}
