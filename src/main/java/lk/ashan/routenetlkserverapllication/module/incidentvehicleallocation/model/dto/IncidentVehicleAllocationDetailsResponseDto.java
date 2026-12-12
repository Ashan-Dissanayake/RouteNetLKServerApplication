package lk.ashan.routenetlkserverapllication.module.incidentvehicleallocation.model.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import lk.ashan.routenetlkserverapllication.module.branch.model.dto.BranchSummaryDto;
import lk.ashan.routenetlkserverapllication.module.incident.model.dto.IncidentSummaryDto;
import lk.ashan.routenetlkserverapllication.module.vehicle.model.dto.VehicleSummaryDto;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "Response payload containing incident vehicle allocation details details")
public class IncidentVehicleAllocationDetailsResponseDto {
    @Schema(description = "Unique identifier for id", example = "1")
    private Integer id;
    @Schema(description = "Incident details")
    private IncidentSummaryDto incident;
    @Schema(description = "Vehicle details")
    private VehicleSummaryDto vehicle;
    @Schema(description = "Provided branch details")
    private BranchSummaryDto providedbranch;
    @Schema(description = "Incident vehicle allocation status details")
    private IncidentVehicleAllocationStatusDto incidentvehicleallocationstatus;
    @Schema(description = "Date of  assigned", example = "2025-01-15")
    private LocalDateTime doassigned;
    @Schema(description = "Date of  released", example = "2025-01-15")
    private LocalDateTime doreleased;
}
