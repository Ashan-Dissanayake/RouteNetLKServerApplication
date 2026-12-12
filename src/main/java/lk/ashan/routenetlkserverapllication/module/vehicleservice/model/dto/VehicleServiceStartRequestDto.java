package lk.ashan.routenetlkserverapllication.module.vehicleservice.model.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Schema(description = "Data transfer object for vehicle service start request")
public class VehicleServiceStartRequestDto {

    @NotNull(message = "Start odometer reading is required")
    @Min(value = 0, message = "Start odometer reading cannot be negative")
    @Schema(description = "Startodometer of the vehicle service start", example = "110020")
    private Integer startodometer;

    @NotNull(message = "Main technician ID is required")
    @Schema(description = "Unique identifier for maintechnician id", example = "1")
    private Integer maintechnicianId;
}
