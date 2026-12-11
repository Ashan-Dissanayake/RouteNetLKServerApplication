package lk.ashan.routenetlkserverapllication.module.user.model.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
@Schema(description = "Summary DTO representing a system user for references")
public class UserSummaryDto {
    @Schema(description = "User ID", example = "1")
    private Integer id;

    @Schema(description = "Username", example = "john_doe")
    private String username;
}
