package lk.ashan.routenetlkserverapllication.module.trip.model.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import lk.ashan.routenetlkserverapllication.module.branch.model.dto.BranchSummaryDto;
import lk.ashan.routenetlkserverapllication.module.permit.model.dto.PermitSummaryRequestDto;
import lk.ashan.routenetlkserverapllication.module.roster.model.dto.ShiftSummaryDto;
import lk.ashan.routenetlkserverapllication.module.trip.validation.annotation.ValidTimeRange;
import lombok.*;
import lombok.experimental.SuperBuilder;

import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;
import java.time.LocalTime;


/**
 * Data Transfer Object (DTO) for updating trip details.
 * This class is used to encapsulate the data required for updating a trip.
 * It includes fields such as trip ID, branch, trip type, permit, departure and arrival times, remarks, status, shift, and origin terminal.
 * Validation annotations are used to ensure mandatory fields are provided.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Builder
@Schema(description = "Request payload for updating an existing trip")
public class TripUpdateRequestDto {
    @NotNull(message = "ID is mandatory for updates")
    @Schema(description = "Unique identifier for id", example = "1")
    private Integer id;

    @NotNull(message = "Branch is mandatory")
    @Schema(description = "Branch details")
    private BranchSummaryDto branch;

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

    @NotNull(message = "Status is mandatory")
    @Schema(description = "Tripstatus details")
    private TripStatusDto tripstatus;

    @NotNull(message = "Shift is Mandatory")
    @Schema(description = "Shift details")
    private ShiftSummaryDto shift;

    @NotNull(message = "Origin terminal is mandatory")
    @Schema(description = "Originterminal details")
    private OriginTerminalDto originterminal;
}
