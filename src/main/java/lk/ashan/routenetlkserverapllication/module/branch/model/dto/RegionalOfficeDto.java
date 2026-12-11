package lk.ashan.routenetlkserverapllication.module.branch.model.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
@Schema(description = "DTO representing regional administrative office")
public class RegionalOfficeDto {
   @Schema(description = "Regional Office ID", example = "1")
   private Integer id;

   @Schema(description = "Regional Office Name", example = "Western Region Office")
   private String name;
}
