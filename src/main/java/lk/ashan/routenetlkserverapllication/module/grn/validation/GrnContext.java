package lk.ashan.routenetlkserverapllication.module.grn.validation;

import lk.ashan.routenetlkserverapllication.module.grn.model.dto.GrnPartRequestItemDto;
import lk.ashan.routenetlkserverapllication.module.grn.model.entity.Grn;
import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.List;

@Setter
@Builder
@Getter
public class GrnContext {
    private Grn grn;
    private Integer partRequestId;
    private BigDecimal receivedQty;
    private BigDecimal expectedQty;
    private List<GrnPartRequestItemDto> itemUpdates;
}
