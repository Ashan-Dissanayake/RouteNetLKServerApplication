package lk.ashan.routenetlkserverapllication.shared.notification.controller;

import io.swagger.v3.oas.annotations.Hidden;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lk.ashan.routenetlkserverapllication.shared.api.APIResponseBuilder;
import lk.ashan.routenetlkserverapllication.shared.api.dto.APISuccessResponse;
import lk.ashan.routenetlkserverapllication.shared.notification.model.Notification;
import lk.ashan.routenetlkserverapllication.shared.notification.model.NotificationResponseDto;
import lk.ashan.routenetlkserverapllication.shared.notification.service.NotificationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

import java.util.List;

@RestController
@RequestMapping("/notifications")
@RequiredArgsConstructor
@Tag(name = "Notifications", description = "Endpoints for managing real-time and historical user notifications")
public class NotificationController {

    private final NotificationService notificationService;

    // 1. SSE Stream Endpoint (Hidden from Swagger UI as SseEmitter streams are not testable via standard REST UI)
    @Hidden
    @GetMapping(value = "/stream", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public SseEmitter streamNotifications(@RequestParam Integer userId) {
        return notificationService.subscribe(userId);
    }

    // 2. Fetch past notifications
    @Operation(
            summary = "Get user notifications",
            description = "Retrieves all past notifications for a specific user."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Successfully retrieved user notifications"),
            @ApiResponse(responseCode = "404", description = "User not found")
    })
    @GetMapping("/user/{userId}")
    public ResponseEntity<APISuccessResponse<List<NotificationResponseDto>>> getUserNotifications(
            @Parameter(description = "Unique identifier of the user", example = "5")
            @PathVariable Integer userId) {

        List<Notification> notifications = notificationService.getUserNotifications(userId);

        // Map entities to DTOs to prevent exposing database relationships and avoid infinite recursion
        List<NotificationResponseDto> dtoList = notifications.stream()
                .map(n -> NotificationResponseDto.builder()
                        .id(n.getId())
                        .title(n.getTitle())
                        .message(n.getMessage())
                        .isRead(n.getIsread())
                        .createdAt(n.getTocreated())
                        .userId(n.getUser() != null ? n.getUser().getId() : null)
                        .build())
                .toList();

        return APIResponseBuilder.list(dtoList, dtoList.size());
    }

    // 3. Mark a specific notification as read
    @Operation(
            summary = "Mark notification as read",
            description = "Marks a specific notification as read by its unique ID."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Notification successfully marked as read"),
            @ApiResponse(responseCode = "404", description = "Notification not found")
    })
    @PatchMapping("/{notificationId}/read")
    public ResponseEntity<APISuccessResponse<Void>> markAsRead(
            @Parameter(description = "Unique identifier of the notification", example = "101")
            @PathVariable Integer notificationId) {

        notificationService.markNotificationAsRead(notificationId);
        return APIResponseBuilder.ok(null);
    }
}
