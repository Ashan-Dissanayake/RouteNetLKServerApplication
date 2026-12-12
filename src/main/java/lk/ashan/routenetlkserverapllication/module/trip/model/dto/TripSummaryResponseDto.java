package lk.ashan.routenetlkserverapllication.module.trip.model.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import lk.ashan.routenetlkserverapllication.module.permit.model.dto.PermitSummaryResponseDto;
import lombok.*;

/**
 * A Data Transfer Object (DTO) representing a summary of a trip.
 * This class includes details such as the trip ID and the associated permit summary.
 * It is annotated with Lombok annotations for boilerplate code reduction.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
@Schema(description = "Response payload containing trip summary details")
public class TripSummaryResponseDto {
    @Schema(description = "Unique identifier for id", example = "1")
    private Integer id;
    @Schema(description = "Permit details")
    private PermitSummaryResponseDto permit;
}
