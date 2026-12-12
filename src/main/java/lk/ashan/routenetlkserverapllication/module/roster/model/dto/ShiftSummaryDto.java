package lk.ashan.routenetlkserverapllication.module.roster.model.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "Summary representation of shift")
public class ShiftSummaryDto {
    @Schema(description = "Unique identifier for id", example = "1")
    private Integer id;
    @Schema(description = "Name of the shift", example = "Kasun Perera")
    private String name;
    @Schema(description = "Time of tostart", example = "08:30:00")
    private LocalTime tostart;
    @Schema(description = "Time of toend", example = "08:30:00")
    private LocalTime toend;
    @Schema(description = "Name of the shift", example = "Kasun Perera")
    private String shiftFullName;
}
