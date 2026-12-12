package lk.ashan.routenetlkserverapllication.report.model.dto;

import lombok.*;

import java.math.BigDecimal;
import java.util.List;

@Setter
@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Report2ResponseDto {
    private List<String> depots;
    private List<BigDecimal> cashAmounts;
    private List<BigDecimal> digitalAmounts;
}
