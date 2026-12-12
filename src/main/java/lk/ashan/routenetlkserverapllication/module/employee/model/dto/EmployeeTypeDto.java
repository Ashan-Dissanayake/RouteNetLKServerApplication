package lk.ashan.routenetlkserverapllication.module.employee.model.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
@Schema(description = "DTO representing employee contract/employment type")
public class EmployeeTypeDto {
    @Schema(description = "Type ID", example = "1")
    private Integer id;

    @Schema(description = "Type name", example = "Permanent")
    private String name;
}
