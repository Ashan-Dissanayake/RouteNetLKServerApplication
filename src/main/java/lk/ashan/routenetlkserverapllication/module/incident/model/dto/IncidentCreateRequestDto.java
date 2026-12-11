package lk.ashan.routenetlkserverapllication.module.incident.model.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lk.ashan.routenetlkserverapllication.module.branch.model.dto.BranchSummaryDto;
import lk.ashan.routenetlkserverapllication.module.branch.model.dto.RegionalOfficeDto;
import lk.ashan.routenetlkserverapllication.module.tripexecution.model.dto.TripExecutionSummaryDto;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalTime;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "Request payload for creating a new incident")
public class IncidentCreateRequestDto{
    @NotNull(message = "Branch is mandatory")
    @Schema(description = "Branch details")
    private BranchSummaryDto branch;
    @NotNull(message = "Trip Execution is mandatory")
    @Schema(description = "Trip execution details")
    private TripExecutionSummaryDto tripexecution;
    @NotNull(message = "Incident type is mandatory")
    @Schema(description = "Incident type details")
    private IncidentTypeDto incidenttype;
    @NotNull(message = "Regional area is mandatory")
    @Schema(description = "Regional area details")
    private RegionalOfficeDto regionalarea;
    @NotNull(message = "Time is mandatory")
    @Schema(description = "Time of reported", example = "08:30:00")
    private LocalTime toreported;
    @NotNull(message = "Date is mandatory")
    @Schema(description = "Date of reported", example = "2025-01-15")
    private LocalDate doreported;
    @NotNull(message = "Description is mandatory")
    @Schema(description = "Additional remarks or notes", example = "Standard operational record")
    private String remarks;
    @NotNull(message = "Status is mandatory")
    @Schema(description = "Incident status details")
    private IncidentStatusDto incidentstatus;
}
