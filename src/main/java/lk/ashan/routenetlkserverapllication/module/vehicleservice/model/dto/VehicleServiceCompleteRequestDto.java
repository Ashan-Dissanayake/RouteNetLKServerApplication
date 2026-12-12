package lk.ashan.routenetlkserverapllication.module.vehicleservice.model.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Schema(description = "Data transfer object for vehicle service complete request")
public class VehicleServiceCompleteRequestDto {

    @NotBlank(message = "Completion remarks/technical report is required")
    @Schema(description = "Additional remarks or notes", example = "Standard operational record")
    private String remarks;

    @NotNull(message = "Service interval distance (in KM) is required")
    @Min(value = 1, message = "Service interval must be at least 1 KM")
    @Schema(description = "Service interval km of the vehicle service complete", example = "125440")
    private Integer serviceIntervalKm;
}
