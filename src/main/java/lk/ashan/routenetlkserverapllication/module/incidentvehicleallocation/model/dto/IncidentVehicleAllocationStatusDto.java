package lk.ashan.routenetlkserverapllication.module.incidentvehicleallocation.model.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "Data transfer object for incident vehicle allocation status")
public class IncidentVehicleAllocationStatusDto {
    @Schema(description = "Unique identifier for id", example = "1")
    private Integer id;
    @Schema(description = "Name of the incident vehicle allocation status", example = "Kasun Perera")
    private String name;
}
