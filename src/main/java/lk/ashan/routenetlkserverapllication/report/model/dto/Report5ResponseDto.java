package lk.ashan.routenetlkserverapllication.report.model.dto;

import lombok.*;

import java.util.List;

@Setter
@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Report5ResponseDto {
    private List<String> types;
    private List<Long> counts;
}
