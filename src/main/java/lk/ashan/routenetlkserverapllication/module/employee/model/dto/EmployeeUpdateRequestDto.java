package lk.ashan.routenetlkserverapllication.module.employee.model.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Pattern;
import lk.ashan.routenetlkserverapllication.module.branch.model.dto.BranchSummaryDto;
import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@ToString
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Request payload for updating employee information")
public class EmployeeUpdateRequestDto {
    @NotNull
    @Schema(description = "Unique employee ID", example = "1")
    private Integer id;

    @Pattern(regexp = "^([A-Z][a-z]*[.]?[\\s]?)*([A-Z][a-z]*)$", message = "Invalid full name")
    @NotBlank(message = "Full name is mandatory")
    @Schema(description = "Full name of the employee", example = "Kamal Perera")
    private String fullname;

    @NotBlank(message = "Calling name is mandatory")
    @Pattern(regexp = "^([A-Z][a-z]+)$", message = "Invalid calling name")
    @Schema(description = "Calling/short name of the employee", example = "Kamal")
    private String callingname;

    @NotBlank(message = "NIC is mandatory")
    @Pattern(regexp = "^(\\d{9}[V]|\\d{12})$", message = "Invalid NIC")
    @Schema(description = "National Identity Card number", example = "199012345678")
    private String nic;

    @NotNull(message = "Gender is mandatory")
    @Schema(description = "Gender of the employee")
    private GenderDto gender;

    @NotBlank(message = "Mobile number is mandatory")
    @Pattern(regexp = "^(070|071|072|074|075|076|077|078)\\d{7}$", message = "Invalid mobile number")
    @Schema(description = "Primary mobile contact number", example = "0771234567")
    private String mobile;

    @NotBlank(message = "Address is mandatory")
    @Pattern(regexp = "^([\\w/\\-,\\s]{2,})$", message = "Invalid address")
    @Schema(description = "Residential address", example = "No. 45, Temple Road, Colombo")
    private String address;

    @NotBlank(message = "Emergency contact is mandatory")
    @Pattern(regexp = "^0(?:(7[0|1|2|4-8])|(1[1]|2[1-7]|3[1-8]|4[1|5|7]|5[1|2|4|5|7]|6[3|5|6|7]|8[1]|9[1]))\\d{7}$",
            message = "Invalid emergency contact")
    @Schema(description = "Emergency contact telephone number", example = "0112765432")
    private String emergencycontact;

    @Schema(description = "Profile photo in binary format")
    private byte[] image;

    @NotNull(message = "Date of joining is mandatory")
    @PastOrPresent(message = "Date of joining cannot be in the future")
    @Schema(description = "Date of joining the organization", example = "2023-06-01")
    private LocalDate doj;

    @NotNull(message = "Branch is mandatory")
    @Schema(description = "Assigned operational branch/depot")
    private BranchSummaryDto branch;

    @NotNull(message = "Department is mandatory")
    @Schema(description = "Assigned department")
    private DepartmentDto department;

    @NotNull(message = "Designation is mandatory")
    @Schema(description = "Employee designation/job role")
    private DesignationDto designation;

    @NotNull(message = "Employee type is mandatory")
    @Schema(description = "Employment type (Permanent/Contract)")
    private EmployeeTypeDto employeetype;

    @NotNull(message = "Employee status is mandatory")
    @Schema(description = "Current employment status")
    private EmployeeStatusDto employeestatus;
}
