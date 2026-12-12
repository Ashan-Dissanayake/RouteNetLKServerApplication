package lk.ashan.routenetlkserverapllication.module.tripexecution.planner;

import lombok.*;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class CrewFact {
    private Integer id;
    private Integer familiarityLevel;
    private Integer licenseCategory;
    private Integer totalDutyMinutes = 0;
}
