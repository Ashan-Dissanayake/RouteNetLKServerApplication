package lk.ashan.routenetlkserverapllication.module.user.model.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Request payload for changing user password")
public class ChangePasswordRequestDto {

    @NotBlank(message = "Current password is mandatory")
    @Schema(description = "Current account password", example = "OldPass@123")
    private String currentPassword;

    @NotBlank(message = "New password is mandatory")
    @Pattern(regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d).+$", message = "Invalid Password")
    @Schema(description = "New password meeting complexity requirements", example = "NewPass@1234")
    private String newPassword;
}
