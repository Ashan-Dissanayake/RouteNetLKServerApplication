package lk.ashan.routenetlkserverapllication.module.crew.model.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import lk.ashan.routenetlkserverapllication.module.employee.model.dto.EmployeeSummaryDto;
import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
@Schema(description = "Response payload containing conductor detail details")
public class ConductorDetailResponseDto {
    @Schema(description = "Unique identifier for id", example = "1")
    private Integer id;
    @Schema(description = "Number of the conductor detail", example = "Sample number")
    private String number;
    @Schema(description = "Date of domedicalissued", example = "2025-01-15")
    private LocalDate domedicalissued;
    @Schema(description = "Date of domedicalexpired", example = "2025-01-15")
    private LocalDate domedicalexpired;
    @Schema(description = "Crewstatus details")
    private CrewStatusDto crewstatus;
    @Schema(description = "Route familiarity level details")
    private RouteFamiliarityLevelDto routefamiliaritylevel;
    @Schema(description = "Employee details")
    private EmployeeSummaryDto employee;
}
