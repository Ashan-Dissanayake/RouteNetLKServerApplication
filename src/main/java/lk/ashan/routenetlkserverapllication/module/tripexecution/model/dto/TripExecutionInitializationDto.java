package lk.ashan.routenetlkserverapllication.module.tripexecution.model.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import lk.ashan.routenetlkserverapllication.module.branch.model.dto.BranchSummaryDto;
import lombok.*;

import java.time.LocalDate;

@Builder
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "Data transfer object for trip execution initialization")
public class TripExecutionInitializationDto {
    @Schema(description = "Branch details")
    private BranchSummaryDto branch;
    @Schema(description = "Date of doservice", example = "2025-01-15")
    private LocalDate doservice;
}
