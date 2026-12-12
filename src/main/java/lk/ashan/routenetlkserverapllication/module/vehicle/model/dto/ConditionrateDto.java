package lk.ashan.routenetlkserverapllication.module.vehicle.model.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
@Schema(description = "Data transfer object for conditionrate")
public class ConditionrateDto {
    @Schema(description = "Unique identifier for id", example = "1")
    private  Integer id;
    @Schema(description = "Name of the conditionrate", example = "Kasun Perera")
    private  String name;
}
