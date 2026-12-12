package lk.ashan.routenetlkserverapllication.module.permit.model.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lk.ashan.routenetlkserverapllication.module.branch.model.dto.BranchSummaryDto;
import lk.ashan.routenetlkserverapllication.module.vehicle.model.dto.VehicleSummaryDto;
import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
@Schema(description = "Response payload containing permit details")
public class PermitDetailResponseDto {
    @Schema(description = "Unique identifier for id", example = "1")
    private Integer id;
    @Schema(description = "Number of the permit", example = "12487")
    private String number;
    @Schema(description = "Vehicle")
    private VehicleSummaryDto vehicle;
    @Schema(description = "Date of issued", example = "2025-01-15")
    private LocalDate doissued;
    @Schema(description = "Date of expired", example = "2025-01-15")
    private LocalDate doexpired;
    @Schema(description = "Branch")
    private BranchSummaryDto branch;
    @Schema(description = "Permit status")
    private PermitStatusDto permitestatus;
    @Schema(description = "Service type ")
    private ServiceTypeDto servicetype;
    @Schema(description = "Route")
    private RouteSummaryResponseDto route;

}
