package lk.ashan.routenetlkserverapllication.report.model.dto;

import lombok.*;

import java.util.List;

@Setter
@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Report1ResponseDto {
    // A single list of days guarantees alignment across all datasets
    private List<String> days;
    private List<Integer> successfulTrips;
    private List<Integer> breakdownCounts;
}
