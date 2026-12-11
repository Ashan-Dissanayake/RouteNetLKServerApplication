package lk.ashan.routenetlkserverapllication.module.permit.model.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import lk.ashan.routenetlkserverapllication.module.vehicle.model.dto.VehicleSummaryDto;
import lombok.*;

import java.time.LocalDate;


@Getter
@Setter
@ToString
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Request payload for creating a new permit")
public class PermitCreateRequestDto{
    @NotBlank(message = "Number is mandatory")
    @Pattern(regexp = "^(?:[AF]\\d{5}|\\d{4})$",message = "Invalid Permit Number")
    @Schema(description = "Number of the permit being created", example = "12487")
    private String number;
    @NotNull(message = "Vehicle is mandatory")
    @Schema(description = "Vehicle details")
    private VehicleSummaryDto vehicle;
    @NotNull(message = "Date of issued is mandatory")
    @PastOrPresent(message = "Issued date cannot be in the future")
    @Schema(description = "Date of issued", example = "2025-01-15")
    private LocalDate doissued;

    @NotNull(message = "Trip count is mandatory")
    @Positive(message = "Negative values are not allowed")
    @Schema(description = "No trips per day of the permit create", example = "10")
    private Integer notripsperday;

    @NotNull(message = "Permit status is mandatory")
    @Schema(description = "Permit status details")
    private PermitStatusDto permitestatus;
    @NotNull(message = "Service type is mandatory")
    @Schema(description = "Service type details")
    private ServiceTypeDto servicetype;
    @NotNull(message = "Route is mandatory")
    @Schema(description = "Route details")
    private RouteSummaryRequestDto route;
}
