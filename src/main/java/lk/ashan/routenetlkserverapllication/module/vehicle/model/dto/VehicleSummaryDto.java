package lk.ashan.routenetlkserverapllication.module.vehicle.model.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
@Schema(description = "Summary representation of vehicle")
public class VehicleSummaryDto {
    @Schema(description = "Unique identifier for id", example = "1")
    private  Integer id;
    @Schema(description = "Number of the vehicle", example = "Sample number")
    private String number;
    @Schema(description = "Unique identifier for branch id", example = "1")
    private Integer branchId;
}
