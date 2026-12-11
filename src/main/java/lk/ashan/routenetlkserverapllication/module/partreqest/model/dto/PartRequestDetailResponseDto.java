package lk.ashan.routenetlkserverapllication.module.partreqest.model.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import lk.ashan.routenetlkserverapllication.module.branch.model.dto.BranchSummaryDto;
import lombok.*;

import java.time.LocalDate;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "Response payload containing part request detail details")
public class PartRequestDetailResponseDto {
    @Schema(description = "Unique identifier for id", example = "1")
    private Integer id;
    @Schema(description = "Branch details")
    private BranchSummaryDto branch;
    @Schema(description = "Number of the part request detail", example = "Sample number")
    private String number;
    @Schema(description = "Additional remarks or notes", example = "Standard operational record")
    private String remarks;
    @Schema(description = "Date of requested", example = "2025-01-15")
    private LocalDate dorequested;
    @Schema(description = "Part request status details")
    private PartRequestStatusDto partrequeststatus;
    @Schema(description = "Part request items details")
    private List<PartRequestItemDto> partrequestitems;
}
