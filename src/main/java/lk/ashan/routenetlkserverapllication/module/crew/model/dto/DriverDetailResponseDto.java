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
@Schema(description = "Response payload containing driver detail details")
public class DriverDetailResponseDto {
    @Schema(description = "Unique identifier for id", example = "1")
    private Integer id;
    @Schema(description = "Number of the driver detail", example = "Sample number")
    private String number;
    @Schema(description = "Licensenumber of the driver detail", example = "Sample licensenumber")
    private String licensenumber;
    @Schema(description = "Date of dolicenseissued", example = "2025-01-15")
    private LocalDate dolicenseissued;
    @Schema(description = "Date of dolicenseexpired", example = "2025-01-15")
    private LocalDate dolicenseexpired;
    @Schema(description = "Date of domedicalissued", example = "2025-01-15")
    private LocalDate domedicalissued;
    @Schema(description = "Date of domedicalexpired", example = "2025-01-15")
    private LocalDate domedicalexpired;
    @Schema(description = "Licensecategory details")
    private LicenseCategoryDto licensecategory;
    @Schema(description = "Crewstatus details")
    private CrewStatusDto crewstatus;
    @Schema(description = "Routefamiliaritylevel details")
    private RouteFamiliarityLevelDto routefamiliaritylevel;
    @Schema(description = "Employee details")
    private EmployeeSummaryDto employee;
}
