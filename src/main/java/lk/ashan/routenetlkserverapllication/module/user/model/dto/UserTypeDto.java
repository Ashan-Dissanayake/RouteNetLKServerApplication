package lk.ashan.routenetlkserverapllication.module.user.model.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
@Schema(description = "DTO representing user account type")
public class UserTypeDto {
    @Schema(description = "Type ID", example = "1")
    private Integer id;

    @Schema(description = "Type name", example = "Depot Staff")
    private String name;
}
