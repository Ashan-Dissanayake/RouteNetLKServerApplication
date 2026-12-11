package lk.ashan.routenetlkserverapllication.report.model.dto;

import lombok.*;

import java.util.List;

@Setter
@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ChartDataDTO {

    private List<String> labels;
    private List<DatasetDTO> datasets;

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class DatasetDTO {
        private String label;
        private List<?> data;
    }


}
