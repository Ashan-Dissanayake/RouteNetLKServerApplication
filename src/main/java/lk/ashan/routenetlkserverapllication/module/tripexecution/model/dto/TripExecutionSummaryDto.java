package lk.ashan.routenetlkserverapllication.module.tripexecution.model.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import lombok.*;

@Builder
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "Summary representation of trip execution")
public class TripExecutionSummaryDto {
    @Schema(description = "Unique identifier for id", example = "1")
    private Integer id;
    @Schema(description = "Name of the trip execution", example = "Kasun Perera")
    private String name;
}
