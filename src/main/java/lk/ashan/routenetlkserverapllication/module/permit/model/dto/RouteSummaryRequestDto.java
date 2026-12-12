package lk.ashan.routenetlkserverapllication.module.permit.model.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
@Schema(description = "Summary representation of route")
public class RouteSummaryRequestDto {
    @Schema(description = "Unique identifier for id", example = "1")
    private Integer id;
    @Schema(description = "Number of the route", example = "255")
    private String number;
    @Schema(description = "Min gap minutes of the route", example = "10")
    private Integer mingapminutes;
}
