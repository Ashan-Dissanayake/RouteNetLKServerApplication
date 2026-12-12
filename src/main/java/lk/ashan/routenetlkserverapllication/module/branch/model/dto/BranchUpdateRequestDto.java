package lk.ashan.routenetlkserverapllication.module.branch.model.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Request payload for updating an existing branch")
public class BranchUpdateRequestDto {
    @NotNull
    @Schema(description = "Unique ID of the branch", example = "1")
    private Integer id;

    @NotBlank(message = "Name is mandatory")
    @Pattern(regexp = "^[A-Za-z0-9 .&'-]{1,30}$", message = "Invalid branch name format")
    @Schema(description = "Name of the branch", example = "Colombo Central Depot")
    private String name;

    @NotBlank(message = "Code is mandatory")
    @Pattern(regexp = "^[A-Z]{3}\\d{4}(-\\d+)?$", message = "Invalid code format")
    @Schema(description = "Unique code of the branch", example = "COL0001")
    private String code;

    @NotBlank(message = "Address is mandatory")
    @Pattern(regexp = "^[A-Za-z0-9 ,.\\-'/]{0,50}$", message = "Invalid address format")
    @Schema(description = "Physical address of the branch", example = "No. 12, Olcott Mawatha, Colombo 11")
    private String address;

    @NotBlank(message = "Telephone number is mandatory")
    @Pattern(
            regexp = "^0(7\\d{8}|(11|21|23|24|25|26|27|31|32|33|34|35|36|37|38|41|45|51|52|54|55|57|63|65|66|67|81|91)\\d{7})$",
            message = "Invalid telephone number"
    )
    @Schema(description = "Contact telephone number", example = "0112345678")
    private String telephone;

    @NotBlank(message = "Email is mandatory")
    @Email(message = "Invalid email format")
    @Schema(description = "Official email address", example = "colombo.depot@routenetlk.lk")
    private String email;

    @NotNull(message = "Created date is mandatory")
    @PastOrPresent(message = "Creation date cannot be in the future")
    @Schema(description = "Date the branch was created/established", example = "2024-01-15")
    private LocalDate docreated;

    @Size(max = 500, message = "Remarks must not exceed 500 characters")
    @Schema(description = "Additional remarks or notes", example = "Updated contact details")
    private String remarks;

    @NotNull(message = "Branch type is mandatory")
    @Schema(description = "Type classification of the branch")
    private BranchTypeDto branchtype;

    @NotNull(message = "Branch status is mandatory")
    @Schema(description = "Operational status of the branch")
    private BranchStatusDto branchstatus;

    @NotNull(message = "Regional office is mandatory")
    @Schema(description = "Governing regional office")
    private RegionalOfficeDto regionaloffice;
}
