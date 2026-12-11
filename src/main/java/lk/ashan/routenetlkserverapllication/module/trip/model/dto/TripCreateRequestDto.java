package lk.ashan.routenetlkserverapllication.module.trip.model.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import jakarta.validation.constraints.NotNull;
import lk.ashan.routenetlkserverapllication.module.permit.model.dto.PermitSummaryRequestDto;
import lk.ashan.routenetlkserverapllication.module.roster.model.dto.ShiftSummaryDto;
import lombok.*;

import java.time.LocalTime;

/**
 * Data Transfer Object (DTO) for creating a new trip.
 * This class contains the necessary fields required to create a trip,
 * including branch, trip type, permit, departure and arrival times, and more.
 * It uses Lombok annotations for boilerplate code reduction.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Builder
@Schema(description = "Request payload for creating a new trip")
public class TripCreateRequestDto {

    @NotNull(message = "Trip type is mandatory")
    @Schema(description = "Triptype details")
    private TripTypeDto triptype;

    @NotNull(message = "Permit is mandatory")
    @Schema(description = "Permite details")
    private PermitSummaryRequestDto permite;

    @NotNull(message = "Departure time is mandatory")
    @Schema(description = "Time of todepature", example = "08:30:00")
    private LocalTime todepature;

    @NotNull(message = "Arrival time is mandatory")
    @Schema(description = "Time of toarrival", example = "08:30:00")
    private LocalTime toarrival;

    @Schema(description = "Additional remarks or notes", example = "Standard operational record")
    private String remarks;

    @Schema(description = "Tripstatus details")
    private TripStatusDto tripstatus;

    @NotNull(message = "Shift is Mandatory")
    @Schema(description = "Shift details")
    private ShiftSummaryDto shift;

    @NotNull(message = "Origin terminal is mandatory")
    @Schema(description = "Originterminal details")
    private OriginTerminalDto originterminal;

    @NotNull(message = "OP Calender is mandatory")
    @Schema(description = "Opcalender details")
    private OpCalenderSummaryDto opcalender;
}
