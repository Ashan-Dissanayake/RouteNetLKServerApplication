package lk.ashan.routenetlkserverapllication.module.crew.model.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Pattern;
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
@Schema(description = "Request payload for updating an existing driver")
public class DriverUpdateRequestDto{

    @NotNull(message = "Id is mandatory")
    @Schema(description = "Unique identifier for id", example = "1")
    private Integer id;

    @Pattern(regexp = "^B\\d{7}$",message = "Invalid License Number")
    @NotNull(message = "License number can not be empty")
    @Schema(description = "Licensenumber of the driver update", example = "Sample licensenumber")
    private String licensenumber;

    @NotNull(message = "License issued date is mandatory")
    @PastOrPresent(message = "License issued date is cannot be in the future")
    @Schema(description = "Date of dolicenseissued", example = "2025-01-15")
    private LocalDate dolicenseissued;

    @NotNull(message = "License expired date is mandatory")
    @Future(message = "License Expired date cannot be in the past or present")
    @Schema(description = "Date of dolicenseexpired", example = "2025-01-15")
    private LocalDate dolicenseexpired;

    @NotNull(message = "Medical issued date is mandatory")
    @PastOrPresent(message = "Medical issued date is cannot be in the future")
    @Schema(description = "Date of domedicalissued", example = "2025-01-15")
    private LocalDate domedicalissued;

    @NotNull(message = "Medical expired date is mandatory")
    @Future(message = "Medical expired date cannot be in the past or present")
    @Schema(description = "Date of domedicalexpired", example = "2025-01-15")
    private LocalDate domedicalexpired;

    @NotNull(message = "License Category is mandatory")
    @Schema(description = "Licensecategory details")
    private LicenseCategoryDto licensecategory;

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
