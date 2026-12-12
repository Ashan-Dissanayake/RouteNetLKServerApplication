package lk.ashan.routenetlkserverapllication.dashboard.dto;

import lombok.*;

import java.math.BigDecimal;

@Setter
@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ActiveIncidentDto {
    private String routeNumber;
    private String vehicleNumber;
    private String issueDescription;
    private String status;
}
