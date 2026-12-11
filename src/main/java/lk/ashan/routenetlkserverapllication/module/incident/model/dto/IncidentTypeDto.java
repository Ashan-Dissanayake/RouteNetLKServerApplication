package lk.ashan.routenetlkserverapllication.module.incident.model.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "Data transfer object for incident type")
public class IncidentTypeDto {
    @Schema(description = "Unique identifier for id", example = "1")
    private Integer id;
    @Schema(description = "Name of the incident type", example = "Kasun Perera")
    private String name;
}
