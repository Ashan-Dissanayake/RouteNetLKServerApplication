package lk.ashan.routenetlkserverapllication.module.privilege.model.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import lombok.*;

import java.util.List;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Data transfer object for privilege assign request")
public class PrivilegeAssignRequestDto {

    @NotEmpty(message = "At least one privilege must be selected")
    @Valid
    @Schema(description = "Privileges details")
    private List<PrivilegeRequestDto> privileges;

}
