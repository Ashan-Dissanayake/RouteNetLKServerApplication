package lk.ashan.routenetlkserverapllication.module.sparepart.model.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Pattern;
import lk.ashan.routenetlkserverapllication.module.branch.model.dto.BranchSummaryDto;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
@ToString
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Request payload for updating an existing part")
public class PartUpdateRequestDto{
    @NotNull(message = "ID is required")
    @Schema(description = "Unique identifier for id", example = "1")
    private Integer id;
    @NotNull(message = "Branch is required")
    @Schema(description = "Branch details")
    private BranchSummaryDto branch;
    @Pattern( regexp = "^[A-Za-z0-9 ,./()%-]{0,255}$",message = "Remarks contains invalid characters")
    @Schema(description = "Additional remarks or notes", example = "Standard operational record")
    private String remarks;
    @NotNull(message = "QOH is required")
    @DecimalMin(value = "0", message = "QOH cannot be negative")
    @Schema(description = "Qoh of the part update", example = "1500.00")
    private BigDecimal qoh;
    @NotNull(message = "Max level is required")
    @DecimalMin(value = "1", message = "Max level must be greater than 0")
    @Schema(description = "Maxlevel of the part update", example = "1500.00")
    private BigDecimal maxlevel;
    @NotNull(message = "ROP is required")
    @DecimalMin(value = "1", message = "ROP must be greater than 0")
    @Schema(description = "Rop of the part update", example = "1500.00")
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
