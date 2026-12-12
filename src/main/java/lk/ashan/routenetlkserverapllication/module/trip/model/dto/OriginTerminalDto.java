package lk.ashan.routenetlkserverapllication.module.trip.model.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import lombok.*;

/**
 * Data Transfer Object (DTO) representing an Origin Terminal.
 * This class is used to transfer data related to origin terminals
 * between different layers of the application.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
@Schema(description = "Data transfer object for origin terminal")
public class OriginTerminalDto {
    @Schema(description = "Unique identifier for id", example = "1")
    private Integer id;
    @Schema(description = "Name of the origin terminal", example = "Kasun Perera")
    private String name;
}
