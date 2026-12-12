package lk.ashan.routenetlkserverapllication.module.incident.model.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lk.ashan.routenetlkserverapllication.module.branch.model.dto.BranchSummaryDto;
import lk.ashan.routenetlkserverapllication.module.branch.model.dto.RegionalOfficeDto;
import lk.ashan.routenetlkserverapllication.module.tripexecution.model.dto.TripExecutionSummaryDto;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "Response payload containing incident detail details")
public class IncidentDetailResponseDto {
    @Schema(description = "Unique identifier for id", example = "1")
    private Integer id;
    @Schema(description = "Branch details")
    private BranchSummaryDto branch;
    @Schema(description = "Trip execution details")
    private TripExecutionSummaryDto tripexecution;
    @Schema(description = "Incident type details")
    private IncidentTypeDto incidenttype;
    @Schema(description = "Regional area details")
    private RegionalOfficeDto regionalarea;
    @Schema(description = "Time of  reported", example = "08:30:00")
    private LocalTime toreported;
    @Schema(description = "Date of  reported", example = "2025-01-15")
    private LocalDate doreported;
    @Schema(description = "Odometer at incident of the incident detail", example = "10")
    private Integer odometeratincident;
    @Schema(description = "Additional remarks or notes", example = "Standard operational record")
    private String remarks;
    @Schema(description = "Incident status details")
    private IncidentStatusDto incidentstatus;

}
