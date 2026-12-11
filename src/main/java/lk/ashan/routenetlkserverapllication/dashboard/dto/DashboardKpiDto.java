package lk.ashan.routenetlkserverapllication.dashboard.dto;

import lombok.*;

@Setter
@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DashboardKpiDto {
    private long activeTrips;
    private long pendingIncidents;
    private long standbyDrivers;
    private long standbyConductors;
}
