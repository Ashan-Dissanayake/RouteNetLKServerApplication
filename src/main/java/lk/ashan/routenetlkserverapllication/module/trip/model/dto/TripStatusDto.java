package lk.ashan.routenetlkserverapllication.module.trip.model.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import lombok.*;

import java.io.Serializable;

/**
 * Data Transfer Object (DTO) representing the status of a trip.
 * This class is used to transfer trip status data between different layers of the application.
 * It includes fields for the unique identifier and the name of the trip status.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
@Schema(description = "Data transfer object for trip status")
public class TripStatusDto {
    @Schema(description = "Unique identifier for id", example = "1")
    private Integer id;
    @Schema(description = "Name of the trip status", example = "Kasun Perera")
    private String name;
}
