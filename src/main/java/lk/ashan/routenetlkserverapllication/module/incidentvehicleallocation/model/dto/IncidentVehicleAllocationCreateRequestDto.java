package lk.ashan.routenetlkserverapllication.module.incidentvehicleallocation.model.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import jakarta.validation.constraints.NotNull;
import lk.ashan.routenetlkserverapllication.module.branch.model.dto.BranchSummaryDto;
import lk.ashan.routenetlkserverapllication.module.incident.model.dto.IncidentSummaryDto;
import lk.ashan.routenetlkserverapllication.module.vehicle.model.dto.VehicleSummaryDto;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Request payload for creating a new incident vehicle allocation")
public class IncidentVehicleAllocationCreateRequestDto{
    @NotNull(message = "Incident is mandatory")
    @Schema(description = "Incident details")
    private IncidentSummaryDto incident;
    @NotNull(message = "Vehicle is mandatory")
    @Schema(description = "Vehicle details")
    private VehicleSummaryDto vehicle;
    @NotNull(message = "Provided Branch is mandatory")
    @Schema(description = "Provided branch details")
    private BranchSummaryDto providedbranch;
    @NotNull(message = "Status is mandatory")
    @Schema(description = "Incident vehicle allocation status details")
    private IncidentVehicleAllocationStatusDto incidentvehicleallocationstatus;

}
