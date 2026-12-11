package lk.ashan.routenetlkserverapllication.module.vehicleservice.model.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import lk.ashan.routenetlkserverapllication.module.branch.model.dto.BranchSummaryDto;
import lk.ashan.routenetlkserverapllication.module.vehicle.model.dto.VehicleSummaryDto;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
@Schema(description = "Summary representation of vehicle service")
public class VehicleServiceSummaryDto {
    @Schema(description = "Unique identifier for id", example = "1")
    private Integer id;
    @Schema(description = "Vehicle details")
    private VehicleSummaryDto vehicle;
    @Schema(description = "Branch details")
    private BranchSummaryDto branch;
}
