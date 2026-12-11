package lk.ashan.routenetlkserverapllication.module.employee.model.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
@Schema(description = "DTO representing an organization department")
public class DepartmentDto {
    @Schema(description = "Department ID", example = "1")
    private Integer id;

    @Schema(description = "Department name", example = "Operations")
    private String name;
}
