package lk.ashan.routenetlkserverapllication.module.permit.model.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "Data transfer object for waypoint")
public class WaypointDto {
    @Schema(description = "Order of the waypoint", example = "10")
    private Integer order;
    @Schema(description = "Location of the waypoint", example = "Sample location")
    private String location;
    @Schema(description = "Lat of the waypoint", example = "1500.00")
    private Double lat;
    @Schema(description = "Lng of the waypoint", example = "1500.00")
    private Double lng;
}
