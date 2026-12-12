package lk.ashan.routenetlkserverapllication.module.roster.model.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lk.ashan.routenetlkserverapllication.module.employee.model.dto.EmployeeSummaryDto;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "Summary representation of roster shift assignment")
public class RosterShiftAssignmentSummaryDto {
    @Schema(description = "Unique identifier for id", example = "1")
    private Integer id;
    @Schema(description = "Rostershift details")
    private RosterShiftSummaryDto rostershift;
    @Schema(description = "Employee details")
    private EmployeeSummaryDto employee;
}
