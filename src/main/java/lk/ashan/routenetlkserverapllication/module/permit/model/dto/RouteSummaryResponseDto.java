package lk.ashan.routenetlkserverapllication.module.permit.model.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import lombok.*;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
@Schema(description = "Response payload containing route summary details")
public class RouteSummaryResponseDto {
    @Schema(description = "Unique identifier for id", example = "1")
    private Integer id;
    @Schema(description = "Name of the route summary", example = "Monday-Morning")
    private String name;
    @Schema(description = "Waypoints details")
    private List<WaypointDto> waypoints;
}

