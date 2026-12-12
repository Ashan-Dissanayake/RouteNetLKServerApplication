package lk.ashan.routenetlkserverapllication.module.farecollection.model.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import lk.ashan.routenetlkserverapllication.module.branch.model.dto.BranchSummaryDto;
import lk.ashan.routenetlkserverapllication.module.tripexecution.model.dto.TripExecutionSummaryDto;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Builder
@Schema(description = "Response payload containing fare collection detail details")
public class FareCollectionDetailResponseDto {
    @Schema(description = "Unique identifier for id", example = "1")
    private Integer id;
    @Schema(description = "Branch details")
    private BranchSummaryDto branch;
    @Schema(description = "Tripexecution details")
    private TripExecutionSummaryDto tripexecution;
    @Schema(description = "Ticketmachine details")
    private TicketMachineDto ticketmachine;
    @Schema(description = "Totaltickets of the fare collection detail", example = "10")
    private Integer totaltickets;
    @Schema(description = "Cachecollected of the fare collection detail", example = "1500.00")
    private BigDecimal cachecollected;
    @Schema(description = "Digitalpayments of the fare collection detail", example = "1500.00")
    private BigDecimal digitalpayments;
    @Schema(description = "Flag indicating whether isreconciled", example = "true")
    private Boolean isreconciled;
    @Schema(description = "Time of tocollected", example = "08:30:00")
    private LocalTime tocollected;
}
