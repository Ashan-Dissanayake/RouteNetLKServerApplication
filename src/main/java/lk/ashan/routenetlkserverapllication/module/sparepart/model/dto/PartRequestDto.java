package lk.ashan.routenetlkserverapllication.module.sparepart.model.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import jakarta.validation.constraints.*;
import lk.ashan.routenetlkserverapllication.module.branch.model.dto.BranchSummaryDto;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@SuperBuilder
@Schema(description = "Data transfer object for part request")
public class PartRequestDto {
    @NotNull(message = "Branch is required")
    @Schema(description = "Branch details")
    private BranchSummaryDto branch;
    @Pattern( regexp = "^[A-Za-z0-9 ,./()%-]{0,255}$",message = "Remarks contains invalid characters")
    @Schema(description = "Additional remarks or notes", example = "Standard operational record")
    private String remarks;
    @NotNull(message = "QOH is required")
    @DecimalMin(value = "0", message = "QOH cannot be negative")
    @Schema(description = "Qoh of the part", example = "1500.00")
    private BigDecimal qoh;
    @NotNull(message = "Max level is required")
    @DecimalMin(value = "1", message = "Max level must be greater than 0")
    @Schema(description = "Maxlevel of the part", example = "1500.00")
    private BigDecimal maxlevel;
    @NotNull(message = "ROP is required")
    @DecimalMin(value = "1", message = "ROP must be greater than 0")
    @Schema(description = "Rop of the part", example = "1500.00")
    private BigDecimal rop;
   // @NotNull(message = "DO last ordered is required")
    @PastOrPresent(message = "Date cannot be in the future")
    @Schema(description = "Date of dolastordered", example = "2025-01-15")
    private LocalDate dolastordered;
    @NotNull(message = "Part status is required")
    @Schema(description = "Partstatus details")
    private PartStatusDto partstatus;
    @NotNull(message = "Part Master is required")
    @Schema(description = "Partmaster details")
    private PartMasterDto partmaster;
}
