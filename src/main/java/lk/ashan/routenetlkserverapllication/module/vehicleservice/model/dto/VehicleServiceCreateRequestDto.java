package lk.ashan.routenetlkserverapllication.module.vehicleservice.model.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import jakarta.validation.constraints.NotNull;
import lk.ashan.routenetlkserverapllication.module.branch.model.dto.BranchSummaryDto;
import lk.ashan.routenetlkserverapllication.module.incident.model.dto.IncidentSummaryDto;
import lk.ashan.routenetlkserverapllication.module.vehicle.model.dto.VehicleSummaryDto;
import lombok.*;

import java.util.List;

@Getter
@Setter
@ToString
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Request payload for creating a new vehicle service")
public class VehicleServiceCreateRequestDto {
    @NotNull(message = "Branch is required")
    @Schema(description = "Branch details")
    private BranchSummaryDto branch;
    @NotNull(message = "Vehicle is required")
    @Schema(description = "Vehicle details")
    private VehicleSummaryDto vehicle;
    @NotNull(message = "Service Type is required")
    @Schema(description = "Vehicle service type details")
    private VehicleServiceTypeDto vehicleservicetype;
    @Schema(description = "Incident details")
    private IncidentSummaryDto incident;
    @NotNull(message = "Service Status is required")
    @Schema(description = "Vehicle service status details")
    private VehicleServiceStatusDto vehicleservicestatus;
    @NotNull(message = "Service Priority is required")
    @Schema(description = "Vehicle service priority details")
    private VehicleServicePriorityDto vehicleservicepriority;
    @NotNull(message = "Service Parts are required")
    @Schema(description = "Vehicle service parts details")
    private List<VehicleServicePartDto> vehicleserviceparts;

}
