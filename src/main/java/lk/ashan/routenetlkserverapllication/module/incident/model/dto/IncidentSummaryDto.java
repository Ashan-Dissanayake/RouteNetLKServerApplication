package lk.ashan.routenetlkserverapllication.module.incident.model.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "Summary representation of incident")
public class IncidentSummaryDto {
    @Schema(description = "Unique identifier for id", example = "1")
    private Integer id;
    @Schema(description = "Name of the incident", example = "Kasun Perera")
    private String name;
    @Schema(description = "Unique identifier for regional area id", example = "1")
    private Integer regionalareaId;
}
