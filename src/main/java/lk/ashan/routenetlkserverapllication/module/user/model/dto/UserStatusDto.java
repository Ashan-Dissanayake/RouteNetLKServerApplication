package lk.ashan.routenetlkserverapllication.module.user.model.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
@Schema(description = "DTO representing user account status")
public class UserStatusDto {
    @Schema(description = "Status ID", example = "1")
    private Integer id;

    @Schema(description = "Status name", example = "Active")
    private String name;
}
