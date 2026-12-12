package lk.ashan.routenetlkserverapllication.report.model.dto;

import lombok.*;

import java.util.List;

@Setter
@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Report4ResponseDto {
    private List<String> logDates;
    private List<Long> totalPassengers;
    private List<Double> totalDistances;
}
