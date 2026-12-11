package lk.ashan.routenetlkserverapllication.module.crew.model.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
@Schema(description = "Data transfer object for crew status")
public class CrewStatusDto {
    @Schema(description = "Status ID", example = "1")
    private Integer id;

    @Schema(description = "Status name", example = "Available")
    private String name;
}
