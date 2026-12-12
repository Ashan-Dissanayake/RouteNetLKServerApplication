package lk.ashan.routenetlkserverapllication.module.employee.model.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
@Schema(description = "DTO representing employee employment status")
public class EmployeeStatusDto {
    @Schema(description = "Status ID", example = "1")
    private Integer id;

    @Schema(description = "Status name", example = "Active")
    private String name;
}
