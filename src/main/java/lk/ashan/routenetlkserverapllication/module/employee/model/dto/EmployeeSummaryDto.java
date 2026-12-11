package lk.ashan.routenetlkserverapllication.module.employee.model.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lk.ashan.routenetlkserverapllication.module.branch.model.dto.BranchSummaryDto;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
@Schema(description = "Summary DTO representing an employee for dropdown lists and compact references")
public class EmployeeSummaryDto {
    @Schema(description = "Employee ID", example = "1")
    private Integer id;

    @Schema(description = "Calling name", example = "Kamal")
    private String callingname;

    @Schema(description = "Branch summary")
    private BranchSummaryDto branch;
}
