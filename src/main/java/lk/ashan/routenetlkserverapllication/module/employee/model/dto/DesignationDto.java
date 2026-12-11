package lk.ashan.routenetlkserverapllication.module.employee.model.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
@Schema(description = "DTO representing an employee designation or job title")
public class DesignationDto {
    @Schema(description = "Designation ID", example = "1")
    private Integer id;

    @Schema(description = "Designation name", example = "Driver")
    private String name;
}
