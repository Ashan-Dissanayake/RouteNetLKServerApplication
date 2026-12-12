package lk.ashan.routenetlkserverapllication.module.grn.model.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import lk.ashan.routenetlkserverapllication.module.branch.model.dto.BranchSummaryDto;
import lk.ashan.routenetlkserverapllication.module.partreqest.model.dto.PartRequestSummaryResponseDto;
import lombok.*;

import java.time.LocalDate;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "Response payload containing grn detail details")
public class GrnDetailResponseDto {
    @Schema(description = "Unique identifier for id", example = "1")
    private Integer id;
    @Schema(description = "Branch details")
    private BranchSummaryDto branch;
    @Schema(description = "Part details")
    private PartRequestSummaryResponseDto part;
    @Schema(description = "Number of the grn detail", example = "Sample number")
    private String number;
    @Schema(description = "Date of received", example = "2025-01-15")
    private LocalDate doreceived;
    @Schema(description = "Additional remarks or notes", example = "Standard operational record")
    private String remarks;
    @Schema(description = "Grn status details")
    private GrnStatusDto grnstatus;
    @Schema(description = "Grn part request items details")
    private List<GrnPartRequestItemDto> grnpartrequestitems;
}
