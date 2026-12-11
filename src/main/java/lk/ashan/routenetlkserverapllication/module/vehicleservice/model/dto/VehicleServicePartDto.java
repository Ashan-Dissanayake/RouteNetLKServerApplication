package lk.ashan.routenetlkserverapllication.module.vehicleservice.model.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import lk.ashan.routenetlkserverapllication.module.sparepart.model.dto.PartSummaryDto;
import lombok.*;

import java.math.BigDecimal;


@Getter
@Setter
@ToString
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Data transfer object for vehicle service part")
public class VehicleServicePartDto {
    @Schema(description = "Unique identifier for id", example = "1")
    private Integer id;
    @Schema(description = "Vehicle service details")
    private VehicleServiceSummaryDto vehicleservice;
    @Schema(description = "Part details")
    private PartSummaryDto part;
    @Schema(description = "Quantity of the vehicle service part", example = "1500ml")
    private BigDecimal quantity;
}
