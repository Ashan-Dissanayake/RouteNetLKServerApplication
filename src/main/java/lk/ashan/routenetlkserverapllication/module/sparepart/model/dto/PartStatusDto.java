package lk.ashan.routenetlkserverapllication.module.sparepart.model.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "Data transfer object for part status")
public class PartStatusDto {
    @Schema(description = "Unique identifier for id", example = "1")
    private Integer id;
    @Schema(description = "Name of the part status", example = "Kasun Perera")
    private String name;
}
