package lk.ashan.routenetlkserverapllication.module.trip.model.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import lombok.*;

import java.io.Serializable;

/**
 * Data Transfer Object (DTO) representing a type of trip.
 * This class is used to transfer trip type data between different layers of the application.
 * It includes fields for the trip type ID and name.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
@Schema(description = "Data transfer object for trip type")
public class TripTypeDto {
    @Schema(description = "Unique identifier for id", example = "1")
    private Integer id;
    @Schema(description = "Name of the trip type", example = "Kasun Perera")
    private String name;
}
