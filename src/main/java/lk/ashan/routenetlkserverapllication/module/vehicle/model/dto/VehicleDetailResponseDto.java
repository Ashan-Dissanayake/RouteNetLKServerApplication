package lk.ashan.routenetlkserverapllication.module.vehicle.model.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import lk.ashan.routenetlkserverapllication.module.branch.model.dto.BranchSummaryDto;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
@Schema(description = "Response payload containing vehicle detail details")
public class VehicleDetailResponseDto {
    @Schema(description = "Unique identifier for id", example = "1")
    private Integer id;
    @Schema(description = "Number of the vehicle detail", example = "Sample number")
    private String number;
    @Schema(description = "Model details")
    private ModelDto model;
    @Schema(description = "Bustype details")
    private BusTypeDto bustype;
    @Schema(description = "Mileage of the vehicle detail", example = "10")
    private Integer mileage;
    @Schema(description = "Fueltype details")
    private FueltypeDto fueltype;
    @Schema(description = "Conditionrate details")
    private ConditionrateDto conditionrate;
    @Schema(description = "Additional remarks or notes", example = "Standard operational record")
    private String remarks;
    @Schema(description = "Vehiclestatus details")
    private VehiclestatusDto vehiclestatus;
    @Schema(description = "Branch details")
    private BranchSummaryDto branch;
}
