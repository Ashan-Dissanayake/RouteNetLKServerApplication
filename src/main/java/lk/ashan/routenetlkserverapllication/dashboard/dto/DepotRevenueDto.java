package lk.ashan.routenetlkserverapllication.dashboard.dto;

import lombok.*;

import java.math.BigDecimal;

@Setter
@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DepotRevenueDto {
    private long totalTickets;
    private BigDecimal cashCollected;
    private BigDecimal digitalPayments;
    private boolean isReconciled;
}
