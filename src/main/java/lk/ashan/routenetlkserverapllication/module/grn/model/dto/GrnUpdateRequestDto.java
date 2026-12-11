package lk.ashan.routenetlkserverapllication.module.grn.model.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.LocalDate;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
@Schema(description = "Request payload for updating an existing grn")
public class GrnUpdateRequestDto {
    @NotNull(message = "GRN ID is mandatory")
    @Schema(description = "Unique identifier for id", example = "1")
    private Integer id;
    @NotNull(message = "Received is mandatory")
    @Schema(description = "Date of received", example = "2025-01-15")
    private LocalDate doreceived;
    @Schema(description = "Additional remarks or notes", example = "Standard operational record")
    private String remarks;
    @NotNull(message = "GRN parts are mandatory")
    @Schema(description = "Grn part request items details")
    private List<GrnPartRequestItemDto> grnpartrequestitems;
}
