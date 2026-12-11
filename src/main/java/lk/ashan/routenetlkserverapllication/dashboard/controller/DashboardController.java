package lk.ashan.routenetlkserverapllication.dashboard.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import lk.ashan.routenetlkserverapllication.dashboard.dto.DashboardOverviewDto;
import lk.ashan.routenetlkserverapllication.dashboard.service.DashboardService;
import lk.ashan.routenetlkserverapllication.module.user.model.entity.User;
import lk.ashan.routenetlkserverapllication.security.CustomUserPrincipal;
import lk.ashan.routenetlkserverapllication.shared.api.APIResponseBuilder;
import lk.ashan.routenetlkserverapllication.shared.api.dto.APISuccessResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/dashboard")
@RequiredArgsConstructor
@Tag(name = "Dashboard", description = "Endpoints for retrieving dashboard overview and metrics.")
public class DashboardController {

    private final DashboardService dashboardService;

    @Operation(
            summary = "Get depot dashboard overview",
            description = "Retrieves aggregated metrics, KPIs, revenue, active incidents, and shift coverage for the authenticated user's branch depot.",
            security = @SecurityRequirement(name = "bearerAuth")
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Successfully retrieved dashboard overview"),
            @ApiResponse(responseCode = "400", description = "Bad Request - User branch not found"),
            @ApiResponse(responseCode = "401", description = "Unauthorized")
    })
    @GetMapping("/overview")
    public ResponseEntity<APISuccessResponse<DashboardOverviewDto>> getDepotDashboardOverview(
            @Parameter(hidden = true) @AuthenticationPrincipal CustomUserPrincipal principal) {

        if (principal == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }

        User loggedInUser = principal.getUserEntity();
        if (loggedInUser.getEmployee() == null || loggedInUser.getEmployee().getBranch() == null) {
            return ResponseEntity.badRequest().build();
        }

        Integer branchId = loggedInUser.getEmployee().getBranch().getId();

        // Fetch dummy/aggregated overview data
        DashboardOverviewDto overviewData = dashboardService.getDepotDashboardOverviewDummy(branchId);

        // Wrap inside unified API response envelope
        return APIResponseBuilder.ok(overviewData);
    }
}
