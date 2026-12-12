package lk.ashan.routenetlkserverapllication.module.employee.model.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lk.ashan.routenetlkserverapllication.module.branch.model.dto.BranchSummaryDto;
import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
@Schema(description = "Detailed response DTO representing an employee")
public class EmployeeDetailResponseDto {
    @Schema(description = "Unique employee ID", example = "1")
    private Integer id;

    @Schema(description = "Employee registration number", example = "EMP0001")
    private String number;

    @Schema(description = "Full name of the employee", example = "Kamal Perera")
    private String fullname;

    @Schema(description = "Calling/short name", example = "Kamal")
    private String callingname;

    @Schema(description = "National Identity Card number", example = "199012345678")
    private String nic;

    @Schema(description = "Mobile number", example = "0771234567")
    private String mobile;

    @Schema(description = "Email address", example = "kamal@routenetlk.lk")
    private String email;

    @Schema(description = "Residential address", example = "No. 45, Temple Road, Colombo")
    private String address;

    @Schema(description = "Emergency contact telephone", example = "0112765432")
    private String emergencycontact;

    @Schema(description = "Profile photo in binary format")
    private byte[] image;

    @Schema(description = "Date of joining", example = "2023-06-01")
    private LocalDate doj;

    @Schema(description = "Gender of the employee")
    private GenderDto gender;

    @Schema(description = "Assigned operational branch/depot")
    private BranchSummaryDto branch;

    @Schema(description = "Department information")
    private DepartmentDto department;

    @Schema(description = "Designation/job role")
    private DesignationDto designation;

    @Schema(description = "Employment type")
    private EmployeeTypeDto employeetype;

    @Schema(description = "Employment status")
    private EmployeeStatusDto employeestatus;
}
