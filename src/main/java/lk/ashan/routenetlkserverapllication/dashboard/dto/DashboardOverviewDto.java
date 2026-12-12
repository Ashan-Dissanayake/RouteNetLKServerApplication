package lk.ashan.routenetlkserverapllication.dashboard.dto;

import lombok.*;

import java.util.List;

@Setter
@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DashboardOverviewDto {
    private String depotName;
    private DashboardKpiDto kpis;
    private DepotRevenueDto revenue;
    private List<ActiveIncidentDto> activeIncidents;
    private List<ShiftCoverageDto> todayShiftCoverage;
}
