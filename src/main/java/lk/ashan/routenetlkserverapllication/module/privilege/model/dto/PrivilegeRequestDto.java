package lk.ashan.routenetlkserverapllication.module.privilege.model.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import lombok.*;

import jakarta.validation.constraints.NotNull;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Data transfer object for privilege request")
public class PrivilegeRequestDto {

    @NotNull(message = "Module is mandatory")
    @Schema(description = "Module details")
    private ModuleDto module;

    @NotNull(message = "Operation is mandatory")
    @Schema(description = "Operation details")
    private OperationDto operation;

}
