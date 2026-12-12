package lk.ashan.routenetlkserverapllication.module.trip.model.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import lombok.*;

/**
 * Data Transfer Object (DTO) representing a summary of an operational calendar.
 * This class is used to encapsulate the data for transferring between layers.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
@Schema(description = "Summary representation of op calender")
public class OpCalenderSummaryDto {
    @Schema(description = "Unique identifier for id", example = "1")
    private Integer id;
    @Schema(description = "Name of the op calender", example = "Kasun Perera")
    private String name;
}
