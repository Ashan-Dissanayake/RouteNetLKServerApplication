package lk.ashan.routenetlkserverapllication.module.crew.model.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import lk.ashan.routenetlkserverapllication.module.employee.model.dto.EmployeeSummaryDto;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.time.LocalDate;

@Getter
@Setter
@ToString
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Request payload for updating an existing conductor")
public class ConductorUpdateRequestDto{

    @NotNull(message = "ID is mandatory")
    @Schema(description = "Unique identifier for id", example = "1")
    private Integer id;

    @NotNull(message = "Medical issued date is mandatory")
    @PastOrPresent(message = "Medical issued date is cannot be in the future")
    @Schema(description = "Date of domedicalissued", example = "2025-01-15")
    private LocalDate domedicalissued;

    @NotNull(message = "Medical expired date is mandatory")
    @Future(message = "Medical expired date cannot be in the past or present")
    @Schema(description = "Date of domedicalexpired", example = "2025-01-15")
    private LocalDate domedicalexpired;

    @NotNull(message = "Crew status is mandatory")
    @Schema(description = "Crewstatus details")
    private CrewStatusDto crewstatus;

    @NotNull(message = "Route Familiarity Level is mandatory")
    @Schema(description = "Routefamiliaritylevel details")
    private RouteFamiliarityLevelDto routefamiliaritylevel;

    @NotNull(message = "Employee is mandatory")
    @Schema(description = "Employee details")
    private EmployeeSummaryDto employee;
}
