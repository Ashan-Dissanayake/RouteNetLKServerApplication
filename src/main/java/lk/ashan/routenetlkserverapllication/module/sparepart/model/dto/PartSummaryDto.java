package lk.ashan.routenetlkserverapllication.module.sparepart.model.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import lombok.*;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "Summary representation of part")
public class PartSummaryDto {
    @Schema(description = "Unique identifier for id", example = "1")
    private Integer id;
    @Schema(description = "Name of the part", example = "Kasun Perera")
    private String name;
}
