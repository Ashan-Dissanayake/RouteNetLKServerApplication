package lk.ashan.routenetlkserverapllication.module.user.model.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lk.ashan.routenetlkserverapllication.module.employee.model.dto.EmployeeSummaryDto;
import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Request payload for updating user details")
public class UserUpdateRequestDto {

    @NotNull
    @Schema(description = "User ID", example = "1")
    private Integer id;

    @NotNull(message = "Employee is mandatory")
    @Schema(description = "Employee associated with this user account")
    private EmployeeSummaryDto employee;

    @NotBlank(message = "Username is mandatory")
    @Size(max = 45)
    @Pattern(regexp = "^([a-zA-Z0-9_.-]+)$", message = "Invalid Username")
    @Schema(description = "Unique username", example = "john_doe")
    private String username;

    @NotNull(message = "User Type is mandatory")
    @Schema(description = "User account type classification")
    private UserTypeDto usertype;

    @Pattern(regexp = "^.*$", message = "Invalid Description")
    @Schema(description = "Additional remarks or notes", example = "Updated user details")
    private String remarks;
}
