package lk.ashan.routenetlkserverapllication.module.branch.model.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
@Schema(description = "Summary DTO representing a branch for dropdowns and references")
public class BranchSummaryDto {
   @Schema(description = "Branch ID", example = "1")
   private Integer id;

   @Schema(description = "Branch Name", example = "Colombo Central Depot")
   private String name;

   @Schema(description = "Regional Office ID", example = "2")
   private Integer regionalOfficeId;
}
