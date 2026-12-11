package lk.ashan.routenetlkserverapllication.module.branch.model.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
@Schema(description = "DTO representing branch classification type")
public class BranchTypeDto {
   @Schema(description = "Type ID", example = "1")
   private Integer id;

   @Schema(description = "Type name", example = "Main Depot")
   private String name;
}
