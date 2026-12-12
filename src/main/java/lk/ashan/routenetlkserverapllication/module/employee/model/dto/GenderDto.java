package lk.ashan.routenetlkserverapllication.module.employee.model.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
@Schema(description = "DTO representing gender classification")
public class GenderDto {
    @Schema(description = "Gender ID", example = "1")
    private Integer id;

    @Schema(description = "Gender name", example = "Male")
    private String name;
}
