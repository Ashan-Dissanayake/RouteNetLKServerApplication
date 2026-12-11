package lk.ashan.routenetlkserverapllication.module.tripexecution.model.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import lombok.*;

@Setter
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Builder
@Schema(description = "Data transfer object for trip execution status")
public class TripExecutionStatusDto {
    @Schema(description = "Unique identifier for id", example = "1")
    private Integer id;
    @Schema(description = "Name of the trip execution status", example = "Kasun Perera")
    private String name;
}
