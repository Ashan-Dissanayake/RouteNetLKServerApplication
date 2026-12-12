package lk.ashan.routenetlkserverapllication.module.branch.model.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
@Schema(description = "Response object containing detailed branch information")
public class BranchDetailResponseDto {
    @Schema(description = "Unique ID of the branch", example = "1")
    private Integer id;

    @Schema(description = "Name of the branch", example = "Colombo Central Depot")
    private String name;

    @Schema(description = "Unique branch code", example = "COL0001")
    private String code;

    @Schema(description = "Physical address of the branch", example = "No. 12, Olcott Mawatha, Colombo 11")
    private String address;

    @Schema(description = "Contact telephone number", example = "0112345678")
    private String telephone;

    @Schema(description = "Official email address", example = "colombo.depot@routenetlk.lk")
    private String email;

    @Schema(description = "Date the branch was created", example = "2024-01-15")
    private LocalDate docreated;

    @Schema(description = "Additional remarks or notes", example = "Main operational depot")
    private String remarks;

    @Schema(description = "Branch type classification")
    private BranchTypeDto branchtype;

    @Schema(description = "Operational status of the branch")
    private BranchStatusDto branchstatus;

    @Schema(description = "Governing regional office")
    private RegionalOfficeDto regionaloffice;
}
