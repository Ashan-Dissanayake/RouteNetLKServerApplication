package lk.ashan.routenetlkserverapllication.module.farecollection.model.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import jakarta.validation.constraints.NotNull;
import lk.ashan.routenetlkserverapllication.module.branch.model.dto.BranchSummaryDto;
import lk.ashan.routenetlkserverapllication.module.tripexecution.model.dto.TripExecutionSummaryDto;
import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Builder
@Schema(description = "Request payload for creating a new fare collection")
public class FareCollectionCreateRequestDto {
    @NotNull(message = "Branch is mandatory")
    @Schema(description = "Branch details")
    private BranchSummaryDto branch;
    @NotNull(message = "Trip Execution is mandatory")
    @Schema(description = "Tripexecution details")
    private TripExecutionSummaryDto tripexecution;
    @NotNull(message = "Ticket Machine is mandatory")
    @Schema(description = "Ticketmachine details")
    private TicketMachineDto ticketmachine;
    @NotNull(message = "Total Ticket Amount is mandatory")
    @Schema(description = "Totaltickets of the fare collection create", example = "10")
    private Integer totaltickets;
    @NotNull(message = "Cache Collected Amount is mandatory")
    @Schema(description = "Cachecollected of the fare collection create", example = "1500.00")
    private BigDecimal cachecollected;
    @NotNull(message = "Digital Payment Amount is mandatory")
    @Schema(description = "Digitalpayments of the fare collection create", example = "1500.00")
    private BigDecimal digitalpayments;
}
