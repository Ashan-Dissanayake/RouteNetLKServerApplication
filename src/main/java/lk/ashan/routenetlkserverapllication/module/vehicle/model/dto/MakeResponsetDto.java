package lk.ashan.routenetlkserverapllication.module.vehicle.model.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
@Schema(description = "Response payload containing make responset details")
public class MakeResponsetDto {
    @Schema(description = "Unique identifier for id", example = "1")
    private  Integer id;
    @Schema(description = "Name of the make responset", example = "Kasun Perera")
    private  String name;
    @Schema(description = "Flag indicating whether airconditioned", example = "true")
    private  boolean airconditioned;
}
