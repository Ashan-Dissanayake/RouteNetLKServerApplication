package lk.ashan.routenetlkserverapllication.report.model.dto;

import lombok.*;

import java.util.List;

@Setter
@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Report3ResponseDto {
    private List<String> weeks;
    private List<Integer> completedServices;
    private List<Integer> pendingBacklog;
}
