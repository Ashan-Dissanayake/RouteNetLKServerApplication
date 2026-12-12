package lk.ashan.routenetlkserverapllication.module.tripexecution.model.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import lombok.*;

import java.time.LocalDate;

@Builder
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "Data transfer object for trip execution assignment")
public class TripExecutionAssignmentDto {
    @Schema(description = "Unique identifier for branch id", example = "1")
    private Integer branchId;
    @Schema(description = "Date of date", example = "2025-01-15")
    private LocalDate date;
}
