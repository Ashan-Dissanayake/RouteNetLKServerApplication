package lk.ashan.routenetlkserverapllication.module.permit.model.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
@Schema(description = "Response payload containing permit summary details")
public class PermitSummaryResponseDto {
    @Schema(description = "Unique identifier for id", example = "1")
    private Integer id;
    @Schema(description = "Number of the permit", example = "12487")
    private String number;
    @Schema(description = "Route details")
    private RouteSummaryResponseDto route;
    @Schema(description = "Vehicle of the permit", example = "NB-1212")
    private String vehicle;
}
