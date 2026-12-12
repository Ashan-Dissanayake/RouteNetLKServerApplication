package lk.ashan.routenetlkserverapllication.module.user.model.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Request payload for activating or locking/deactivating a user account")
public class UserActiveDeactiveDto {
    @NotBlank(message = "Username is mandatory")
    @Schema(description = "Username of the target account", example = "john_doe")
    private String username;

    @NotNull(message = "Account lock status is mandatory")
    @Schema(description = "True to lock/deactivate the account, false to unlock/activate", example = "false")
    private Boolean accountLocked;
}
