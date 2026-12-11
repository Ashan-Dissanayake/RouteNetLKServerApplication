package lk.ashan.routenetlkserverapllication.module.tripexecution.model.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import lk.ashan.routenetlkserverapllication.module.branch.model.dto.BranchSummaryDto;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalTime;

@Builder
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "Response payload containing trip execution details details")
public class TripExecutionDetailsResponseDto {
    @Schema(description = "Branch details")
    private BranchSummaryDto branch;
    @Schema(description = "Unique identifier for id", example = "1")
    private Integer id;
    @Schema(description = "Date of doservice", example = "2025-01-15")
    private LocalDate doservice;
    @Schema(description = "Status of the trip execution details", example = "Sample status")
    private String status;

    @Schema(description = "Unique identifier for trip id", example = "1")
    private Integer tripId;
    @Schema(description = "Name of the trip execution details", example = "Kasun Perera")
    private String routeName;
    @Schema(description = "Time of planned departure", example = "08:30:00")
    private LocalTime plannedDeparture;
    @Schema(description = "Time of planned arrival", example = "08:30:00")
    private LocalTime plannedArrival;
    @Schema(description = "Trip type of the trip execution details", example = "Sample trip type")
    private String tripType;

    @Schema(description = "Startodometer of the trip execution details", example = "10")
    private Integer startodometer;
    @Schema(description = "Endodometer of the trip execution details", example = "10")
    private Integer endodometer;
    @Schema(description = "Passengercount of the trip execution details", example = "10")
    private Integer passengercount;

    // Resource Indicators (Will be null/empty initially)
    @Schema(description = "Vehicle number of the trip execution details", example = "Sample vehicle number")
    private String vehicleNumber;
    @Schema(description = "Name of the trip execution details", example = "Kasun Perera")
    private String driverName;
    @Schema(description = "Name of the trip execution details", example = "Kasun Perera")
    private String conductorName;

}
