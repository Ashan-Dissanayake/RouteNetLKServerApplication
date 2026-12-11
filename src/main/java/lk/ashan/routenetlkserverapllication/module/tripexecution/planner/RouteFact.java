package lk.ashan.routenetlkserverapllication.module.tripexecution.planner;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class RouteFact {
    private Integer id;
    private Integer requiredFamiliarityLevel;
    private double distanceKm;
}
