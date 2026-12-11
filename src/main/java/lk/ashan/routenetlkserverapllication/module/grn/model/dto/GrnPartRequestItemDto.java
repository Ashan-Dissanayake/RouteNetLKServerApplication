package lk.ashan.routenetlkserverapllication.module.grn.model.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import lk.ashan.routenetlkserverapllication.module.partreqest.model.dto.PartRequestItemDto;
import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "Data transfer object for grn part request item")
public class GrnPartRequestItemDto {
    @Schema(description = "Unique identifier for id", example = "1")
    private Integer id;
    @Schema(description = "Quantity of the grn part request item", example = "1500.00")
    private BigDecimal quantity;
    @Schema(description = "Part request item details")
    private PartRequestItemDto partrequestitem;
}
