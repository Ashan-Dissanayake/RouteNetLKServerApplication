package lk.ashan.routenetlkserverapllication.module.partreqest.model.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import lk.ashan.routenetlkserverapllication.module.sparepart.model.dto.PartSummaryDto;
import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "Data transfer object for part request item")
public class PartRequestItemDto {
    @Schema(description = "Unique identifier for id", example = "1")
    private Integer id;
    @Schema(description = "Quantity of the part request item", example = "1500.00")
    private BigDecimal quantity;
    @Schema(description = "Part details")
    private PartSummaryDto part;
}
