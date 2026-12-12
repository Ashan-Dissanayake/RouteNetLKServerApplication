package lk.ashan.routenetlkserverapllication.module.partreqest.model.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import lk.ashan.routenetlkserverapllication.module.branch.model.dto.BranchSummaryDto;
import lombok.*;

import java.time.LocalDate;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "Request payload for updating an existing part request")
public class PartRequestUpdateRequestDto{

    @NotNull(message = "Id is mandatory")
    @Schema(description = "Unique identifier for id", example = "1")
    private Integer id;
    @NotNull(message = "Branch is mandatory")
    @Schema(description = "Branch details")
    private BranchSummaryDto branch;
    @Schema(description = "Number of the part request update", example = "Sample number")
    private String number;
    @NotNull(message = "Requested date is mandatory")
    @PastOrPresent(message = "Requested date cannot be in the future")
    @Schema(description = "Date of  requested", example = "2025-01-15")
    private LocalDate dorequested;
    @Schema(description = "Additional remarks or notes", example = "Standard operational record")
    private String remarks;
    @NotNull(message = "Status is mandatory")
    @Schema(description = "Part request status details")
    private PartRequestStatusDto partrequeststatus;
    @NotNull(message = "Request items are mandatory")
    @Schema(description = "Part request items details")
    private List<PartRequestItemDto> partrequestitems;
}
