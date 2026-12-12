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
@Schema(description = "Request payload for resetting a user password by an administrator")
public class ResetPasswordRequestDto {
    @NotBlank(message = "New password is mandatory")
    @Pattern(regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d).+$", message = "Invalid Password")
    @Schema(description = "New replacement password", example = "ResetPass@1234")
    private String newPassword;
}
