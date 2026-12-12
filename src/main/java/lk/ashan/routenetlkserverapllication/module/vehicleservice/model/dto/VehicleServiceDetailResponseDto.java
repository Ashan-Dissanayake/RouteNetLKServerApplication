package lk.ashan.routenetlkserverapllication.module.vehicleservice.model.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import lk.ashan.routenetlkserverapllication.module.branch.model.dto.BranchSummaryDto;
import lk.ashan.routenetlkserverapllication.module.incident.model.dto.IncidentSummaryDto;
import lk.ashan.routenetlkserverapllication.module.vehicle.model.dto.VehicleSummaryDto;
import lombok.*;

import java.time.LocalDate;
import java.util.List;

@Getter
@Setter
@ToString
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Response payload containing vehicle service detail details")
public class VehicleServiceDetailResponseDto {
    @Schema(description = "Unique identifier for id", example = "1")
    private Integer id;
    @Schema(description = "Branch details")
    private BranchSummaryDto branch;
    @Schema(description = "Number of the vehicle service detail", example = "Sample number")
    private String number;
    @Schema(description = "Vehicle details")
    private VehicleSummaryDto vehicle;
    @Schema(description = "Vehicle service type details")
    private VehicleServiceTypeDto vehicleservicetype;
    @Schema(description = "Incident details")
    private IncidentSummaryDto incident;
    @Schema(description = "Vehicle service status details")
    private VehicleServiceStatusDto vehicleservicestatus;
    @Schema(description = "Vehicle service priority details")
    private VehicleServicePriorityDto vehicleservicepriority;
    @Schema(description = "Date of created", example = "2025-01-15")
    private LocalDate docreated;
    @Schema(description = "Vehicle service parts details")
    private List<VehicleServicePartDto> vehicleserviceparts;
}
