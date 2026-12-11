package lk.ashan.routenetlkserverapllication.module.privilege.model.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
@Schema(description = "Data transfer object for operation")
public class OperationDto {
    @Schema(description = "Unique identifier for id", example = "1")
    private Integer id;
    @Schema(description = "Name of the operation", example = "Approve")
    private String displayname;
    @Schema(description = "Operation of the operation", example = "Sample operation")
    private String operation;
    @Schema(description = "Module details")
    private ModuleDto module;
}
