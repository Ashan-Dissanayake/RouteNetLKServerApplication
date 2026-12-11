package lk.ashan.routenetlkserverapllication.module.roster.model.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotNull;
import lk.ashan.routenetlkserverapllication.module.branch.model.dto.BranchSummaryDto;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "Data transfer object for roster request")
public class RosterRequestDto {
    @NotNull(message = "Branch is mandatory")
    @Schema(description = "Branch details")
    private BranchSummaryDto branch;
    @NotNull(message = "Start date is mandatory")
    @Future(message = "Start date must be in the future")
    @Schema(description = "Date of dostartofweek", example = "2025-01-15")
    private LocalDate dostartofweek;
    @NotNull(message = "End date is mandatory")
    @Schema(description = "Date of doendofweek", example = "2025-01-15")
    private LocalDate doendofweek;
}

