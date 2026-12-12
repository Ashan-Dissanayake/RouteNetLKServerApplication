package lk.ashan.routenetlkserverapllication.module.user.model.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lk.ashan.routenetlkserverapllication.module.employee.model.dto.EmployeeSummaryDto;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
@Schema(description = "Detailed user account response DTO")
public class UserDetailResponseDto {
    @Schema(description = "User ID", example = "1")
    private Integer id;

    @Schema(description = "Associated employee summary")
    private EmployeeSummaryDto employee;

    @Schema(description = "Username", example = "john_doe")
    private String username;

    @Schema(description = "User type classification")
    private UserTypeDto usertype;

    @Schema(description = "User account status")
    private UserStatusDto userstatus;

    @Schema(description = "Whether the user account is locked", example = "false")
    private boolean accountlocked;

    @Schema(description = "Additional remarks", example = "Depot manager account")
    private String remarks;
}
