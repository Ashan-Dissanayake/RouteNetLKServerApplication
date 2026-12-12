package lk.ashan.routenetlkserverapllication.module.roster.model.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
@Schema(description = "Response payload containing roster generation response details")
public class RosterGenerationResponse {
   @Schema(description = "Unique identifier for roster id", example = "1")
   private Integer rosterId;
    @Schema(description = "Message of the roster generation response", example = "Sample message")
    private String message;
    @Schema(description = "Status of the roster generation response", example = "Sample status")
    private String status;
    @Schema(description = "Timestamp for start time", example = "2025-01-15T08:30:00")
    private LocalDateTime startTime;
}
