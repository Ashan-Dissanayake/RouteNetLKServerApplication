package lk.ashan.routenetlkserverapllication.module.crew.model.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
@Schema(description = "Data transfer object for route familiarity level")
public class RouteFamiliarityLevelDto {
    @Schema(description = "Familiarity Level ID", example = "1")
    private Integer id;

    @Schema(description = "Familiarity Level name", example = "Medium")
    private String name;
}
