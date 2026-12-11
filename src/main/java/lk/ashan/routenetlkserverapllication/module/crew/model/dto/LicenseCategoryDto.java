package lk.ashan.routenetlkserverapllication.module.crew.model.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
@Schema(description = "Data transfer object for license category")
public class LicenseCategoryDto {
    @Schema(description = "Category ID", example = "1")
    private Integer id;

    @Schema(description = "Category name", example = "D1")
    private String name;
}
