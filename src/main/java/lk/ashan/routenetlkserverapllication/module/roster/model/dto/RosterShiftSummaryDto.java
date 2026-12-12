package lk.ashan.routenetlkserverapllication.module.roster.model.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import lk.ashan.routenetlkserverapllication.module.employee.model.dto.DesignationDto;
import lombok.*;

import java.time.LocalDate;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "Summary representation of roster shift")
public class RosterShiftSummaryDto {
    @Schema(description = "Unique identifier for id", example = "1")
    private Integer id;
    @Schema(description = "Shift details")
    private ShiftSummaryDto shift;
    @Schema(description = "Date of doshift", example = "2025-01-15")
    private LocalDate doshift;
    @Schema(description = "Designation details")
    private DesignationDto designation;
}
