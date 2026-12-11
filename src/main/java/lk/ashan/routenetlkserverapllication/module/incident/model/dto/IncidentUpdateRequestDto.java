package lk.ashan.routenetlkserverapllication.module.incident.model.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lk.ashan.routenetlkserverapllication.module.trip.model.dto.TripSummaryResponseDto;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalTime;


@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Request payload for updating an existing incident")
public class IncidentUpdateRequestDto{
    @NotNull
    @Schema(description = "Unique identifier for id", example = "1")
    private Integer id;
    @NotNull(message = "Trip is mandatory")
    @Schema(description = "Trip details")
    private TripSummaryResponseDto trip;
    @NotNull(message = "Incident type is mandatory")
    @Schema(description = "Incident type details")
    private IncidentTypeDto incidenttype;
    @NotNull(message = "Remark is mandatory")
    @Schema(description = "Additional remarks or notes", example = "Standard operational record")
    private String remarks;
    @NotNull(message = "Time is mandatory")
    @Schema(description = "Time of reported", example = "08:30:00")
    private LocalTime toreported;
    @NotNull(message = "Date is mandatory")
    @Schema(description = "Date of  reported", example = "2025-01-15")
    private LocalDate doreported;
    @NotNull(message = "Status is mandatory")
    @Schema(description = "Incident status details")
    private IncidentStatusDto incidentstatus;
}
