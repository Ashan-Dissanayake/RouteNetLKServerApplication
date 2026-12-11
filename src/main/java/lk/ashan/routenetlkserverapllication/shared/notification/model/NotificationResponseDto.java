package lk.ashan.routenetlkserverapllication.shared.notification.model;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.time.LocalDateTime;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Response payload containing notification details")
public class NotificationResponseDto {

    @Schema(description = "Unique identifier of the notification", example = "101")
    private Integer id;

    @Schema(description = "Notification title", example = "New Incident Reported")
    private String title;

    @Schema(description = "Detailed notification message", example = "Bus WP NC-4512 reported a breakdown near Kandy.")
    private String message;

    @Schema(description = "Flag indicating whether the notification has been read", example = "false")
    private Boolean isRead;

    @Schema(description = "Timestamp when the notification was created", example = "2026-11-28T19:30:00")
    private LocalDateTime createdAt;

    @Schema(description = "Target user ID", example = "5")
    private Integer userId;
}
