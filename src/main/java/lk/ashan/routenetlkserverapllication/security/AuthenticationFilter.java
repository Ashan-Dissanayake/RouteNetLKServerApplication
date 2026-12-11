package lk.ashan.routenetlkserverapllication.security;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lk.ashan.routenetlkserverapllication.shared.api.APIResponseBuilder;
import lk.ashan.routenetlkserverapllication.shared.api.ErrorCode;
import lk.ashan.routenetlkserverapllication.shared.api.dto.APIErrorResponse;
import lk.ashan.routenetlkserverapllication.shared.api.dto.APISuccessResponse;
import lk.ashan.routenetlkserverapllication.shared.logging.AuditAction;
import lk.ashan.routenetlkserverapllication.shared.logging.AuditLogService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.DisabledException;
import org.springframework.security.authentication.LockedException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@RequiredArgsConstructor
@Slf4j
public class AuthenticationFilter extends UsernamePasswordAuthenticationFilter {

    private final AuthenticationManager authenticationManager;
    private final JwtTokenUtil jwtTokenUtil;
    private final AuditLogService auditLogService;
    private final ObjectMapper objectMapper;

    @Override
    public Authentication attemptAuthentication(
            HttpServletRequest request,
            HttpServletResponse response
    ) throws AuthenticationException {

        // Set the login URL
        setFilterProcessesUrl("/login");

        try {
            // Read login request
            LoginRequest loginRequest = new ObjectMapper()
                    .readValue(request.getInputStream(), LoginRequest.class);

            // Log the attempt
            log.info("Login attempt for username: {}", loginRequest.getUsername());

            // Create authentication token
            UsernamePasswordAuthenticationToken authRequest =
                    new UsernamePasswordAuthenticationToken(
                            loginRequest.getUsername(),
                            loginRequest.getPassword()
                    );

            // Authenticate
            return authenticationManager.authenticate(authRequest);

        } catch (IOException e) {
            throw new RuntimeException("Failed to parse login request", e);
        }
    }

    @Override
    protected void successfulAuthentication(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain chain,
            Authentication authResult
    ) throws IOException, ServletException {

        // Get authenticated user
        UserDetails userDetails = (UserDetails) authResult.getPrincipal();

        // Generate JWT token
        String token = jwtTokenUtil.generateToken(userDetails);

        // Log success
        log.info("Login successful for: {}", userDetails.getUsername());

        // Record audit event (async — does not block the response)
        auditLogService.logSecurityEvent(
                userDetails.getUsername(),
                AuditAction.LOGIN_SUCCESS,
                "User logged in successfully",
                request,
                true
        );

        // Prepare response data
        Map<String, Object> responseData = Map.of(
                "username", userDetails.getUsername(),
                "token", token,
                "authorities", userDetails.getAuthorities()
        );

        // Build success response using APIResponseBuilder
        ResponseEntity<APISuccessResponse<Map<String, Object>>> successResponse =
                APIResponseBuilder.ok(
                        responseData,
                        Map.of("status", "authenticated")
                );

        // Add token to header
        response.addHeader("Authorization", "Bearer " + token);
        response.setHeader("Access-Control-Expose-Headers", "Authorization");

        // Set response status and content type
        response.setStatus(successResponse.getStatusCode().value());
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        // Write response body
        ObjectMapper mapper = new ObjectMapper();
        mapper.registerModule(new JavaTimeModule());
        mapper.writeValue(response.getOutputStream(), successResponse.getBody());
    }

    @Override
    protected void unsuccessfulAuthentication(
            HttpServletRequest request,
            HttpServletResponse response,
            AuthenticationException failed
    ) throws IOException, ServletException {

        // Log the failure
        log.warn("Authentication failed: {}", failed.getMessage());

        // Determine the appropriate ErrorCode based on exception type
        ErrorCode errorCode;
        List<String> details = new ArrayList<>();
        String auditAction = AuditAction.LOGIN_FAILURE;

        if (failed instanceof LockedException) {

            errorCode = ErrorCode.LOGIN_RATE_LIMITED;
            details.add("Too many authentication attempts. Please try again later.");

            auditAction = AuditAction.ACCOUNT_LOCKED;

        } else if (failed instanceof BadCredentialsException ||
                failed instanceof UsernameNotFoundException) {

            errorCode = ErrorCode.AUTHENTICATION_FAILED;
            details.add("Invalid username or password.");

        } else if (failed instanceof DisabledException) {

            errorCode = ErrorCode.BUSINESS_RULE_VIOLATION;
            details.add("Account is disabled.");

            auditAction = AuditAction.ACCOUNT_DISABLED;

        } else {

            errorCode = ErrorCode.AUTHENTICATION_FAILED;
            details.add("Authentication failed.");
        }

        // Record audit event (async — does not block the response)
        auditLogService.logSecurityEvent(
                "anonymous",
                auditAction,
                "Authentication failed: " + failed.getMessage(),
                request,
                false
        );

        ResponseEntity<APIErrorResponse> errorResponse =
                APIResponseBuilder.error(errorCode, details, request);

        response.setStatus(errorCode.getStatus().value());
        response.setContentType(MediaType.APPLICATION_JSON_VALUE);
        response.setCharacterEncoding("UTF-8");

        objectMapper.writeValue(
                response.getOutputStream(),
                errorResponse.getBody()
        );
    }
}
