package lk.ashan.routenetlkserverapllication.module.sparepart.model.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import lk.ashan.routenetlkserverapllication.module.branch.model.dto.BranchSummaryDto;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "Response payload containing part detail details")
public class PartDetailResponseDto {
    @Schema(description = "Unique identifier for id", example = "1")
    private Integer id;
    @Schema(description = "Branch details")
    private BranchSummaryDto branch;
    @Schema(description = "Additional remarks or notes", example = "Standard operational record")
    private String remarks;
    @Schema(description = "Qoh of the part detail", example = "1500.00")
    private BigDecimal qoh;
    @Schema(description = "Maxlevel of the part detail", example = "1500.00")
    private BigDecimal maxlevel;
    @Schema(description = "Rop of the part detail", example = "1500.00")
    private BigDecimal rop;
    @Schema(description = "Date of dolastordered", example = "2025-01-15")
    private LocalDate dolastordered;
    @Schema(description = "Partstatus details")
    private PartStatusDto partstatus;
    @Schema(description = "Partmaster details")
    private PartMasterDto partmaster;
}
