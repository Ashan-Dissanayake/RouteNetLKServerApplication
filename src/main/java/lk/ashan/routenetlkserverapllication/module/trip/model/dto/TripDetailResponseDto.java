package lk.ashan.routenetlkserverapllication.module.trip.model.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import lk.ashan.routenetlkserverapllication.module.branch.model.dto.BranchSummaryDto;
import lk.ashan.routenetlkserverapllication.module.permit.model.dto.PermitSummaryResponseDto;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalTime;

/**
 * Data Transfer Object (DTO) for representing detailed information about a trip.
 * This class includes details such as the trip's ID, associated branch, trip type,
 * permit, break minutes, departure and arrival times, remarks, origin terminal,
 * trip status, and operational calendar.
 *
 * <p>It uses Lombok annotations to reduce boilerplate code for getters, setters,
 * constructors, builders, and the toString method.</p>
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
@Schema(description = "Response payload containing trip detail details")
public class TripDetailResponseDto {
    @Schema(description = "Unique identifier for id", example = "1")
    private Integer id;
    @Schema(description = "Branch details")
    private BranchSummaryDto branch;
    @Schema(description = "Triptype details")
    private TripTypeDto triptype;
    @Schema(description = "Permite details")
    private PermitSummaryResponseDto permite;
    @Schema(description = "Breakminutes of the trip detail", example = "10")
    private Integer breakminutes;
    @Schema(description = "Time of todepature", example = "08:30:00")
    private LocalTime todepature;
    @Schema(description = "Time of toarrival", example = "08:30:00")
    private LocalTime toarrival;
    @Schema(description = "Additional remarks or notes", example = "Standard operational record")
    private String remarks;
    @Schema(description = "Originterminal details")
    private OriginTerminalDto originterminal;
    @Schema(description = "Tripstatus details")
    private TripStatusDto tripstatus;
    @Schema(description = "Opcalender details")
    private OpCalenderSummaryDto opcalender;
}
