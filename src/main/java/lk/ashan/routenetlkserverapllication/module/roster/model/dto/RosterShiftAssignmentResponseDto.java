package lk.ashan.routenetlkserverapllication.module.roster.model.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import lombok.*;

import java.time.LocalDate;
import java.time.LocalTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
@Schema(description = "Response payload containing roster shift assignment details")
public class RosterShiftAssignmentResponseDto {
    @Schema(description = "Unique identifier for id", example = "1")
    private Integer id;
    @Schema(description = "Name of the roster shift assignment", example = "Kasun Perera")
    private String rosterName;
    @Schema(description = "Name of the roster shift assignment", example = "Kasun Perera")
    private String shiftName;
    @Schema(description = "Name of the roster shift assignment", example = "Kasun Perera")
    private String employeeName;
    @Schema(description = "Employee number of the roster shift assignment", example = "Sample employee number")
    private String employeeNumber;
    @Schema(description = "Designation of the roster shift assignment", example = "Sample designation")
    private String designation;
    @Schema(description = "Date of shift date", example = "2025-01-15")
    private LocalDate shiftDate;
    @Schema(description = "Time of start time", example = "08:30:00")
    private LocalTime startTime;
    @Schema(description = "Time of end time", example = "08:30:00")
    private LocalTime endTime;
    @Schema(description = "Status of the roster shift assignment", example = "Sample status")
    private String status;
}
