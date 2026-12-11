package lk.ashan.routenetlkserverapllication.module.vehicle.model.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import lombok.*;
import lombok.experimental.SuperBuilder;

@Getter
@Setter
@ToString
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Request payload for updating an existing vehicle")
public class VehicleUpdateRequestDto {
    @NotNull(message = "Id Can Not be Empty")
    @Schema(description = "Unique identifier for id", example = "1")
    private Integer id;

    @NotBlank(message = "Plate Number Can Not be Empty")
    @Pattern(regexp = "^N[A-Z]-[0-9]{4}$",message = "Invalid Plate Number")
    @Schema(description = "Number of the vehicle update", example = "Sample number")
    private String number;

    //    @NotNull(message = "Mileage Can Not be Empty")
    //@Digits(integer = 7, fraction = 2,message = "Numeric value out of bounds (<7 digits> expected)")
    @Positive(message = "Mileage must be positive")
    @Schema(description = "Mileage of the vehicle update", example = "10")
    private Integer mileage;

    @Schema(description = "Additional remarks or notes", example = "Standard operational record")
    private String remarks;

    @NotNull(message = "Fuel Type Can Not be Empty")
    @Schema(description = "Fueltype details")
    private FueltypeDto fueltype;

    @NotNull(message = "Condition Rate Can Not be Empty")
    @Schema(description = "Conditionrate details")
    private ConditionrateDto conditionrate;

    @NotNull(message = "Vehicle Status Can Not be Empty")
    @Schema(description = "Vehiclestatus details")
    private VehiclestatusDto vehiclestatus;

//    @NotNull(message = "Branch Can Not be Empty")
//    private BranchSummaryDto branch;

    @NotNull(message = "Model can not be Empty")
    @Schema(description = "Model details")
    private ModelDto model;

    @NotNull(message = "Bus type can not be Empty")
    @Schema(description = "Bustype details")
    private BusTypeDto bustype;
}
