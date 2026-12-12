package lk.ashan.routenetlkserverapllication.module.farecollection.model.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import lk.ashan.routenetlkserverapllication.module.branch.model.dto.BranchSummaryDto;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
@Schema(description = "Data transfer object for ticket machine")
public class TicketMachineDto {
    @Schema(description = "Unique identifier for id", example = "1")
    private Integer id;
    @Schema(description = "Name of the ticket machine", example = "Kasun Perera")
    private String name;
    @Schema(description = "Branch details")
    private BranchSummaryDto branch;
}
