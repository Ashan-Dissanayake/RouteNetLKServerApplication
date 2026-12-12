package lk.ashan.routenetlkserverapllication.module.sparepart.model.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "Data transfer object for part master")
public class PartMasterDto {
    @Schema(description = "Unique identifier for id", example = "1")
    private Integer id;
    @Schema(description = "Sku of the part master", example = "Sample sku")
    private String sku;
    @Schema(description = "Name of the part master", example = "Kasun Perera")
    private String name;
    @Schema(description = "Partcategory details")
    private PartCategoryDto partcategory;
    @Schema(description = "Unitofmeasure details")
    private UnitOfMeasureDto unitofmeasure;
}
