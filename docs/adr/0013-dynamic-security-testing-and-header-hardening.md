# ADR 0013: Dynamic Application Security Testing (DAST) and HTTP Header Hardening

* **Status:** Accepted
* **Date:** 2026-12-11
* **Deciders:** Ashan (Lead Developer)
* **Related ADRs:** [ADR 0005](0005-security-and-identity.md), [ADR 0006](0006-integration-and-communication.md), [ADR 0012](0012-vulnerability-management-and-security-hardening.md)

---

## 1. Context and Problem Statement
While Static Analysis (SAST) and Software Composition Analysis (SCA) verify source code and third-party libraries at build time, they cannot validate runtime HTTP response headers, authentication enforcement, or live API endpoint behavior. To ensure production readiness, we needed automated black-box Dynamic Application Security Testing (DAST) across all 560+ REST API endpoints.

---

## 2. Decision
We implemented an automated **Authenticated DAST & Vulnerability Assessment (VA)** workflow using **OWASP ZAP**:

1. **Automated Authenticated API Scanning (`scripts/run-zap-scan.ps1`):**
    * Created a PowerShell automation script that securely prompts for credentials (`Read-Host -AsSecureString`), retrieves a live JWT Bearer token from `/login`, and executes the containerized **OWASP ZAP OpenAPI Scanner** (`ghcr.io/zaproxy/zaproxy:stable`) against `/v3/api-docs` using `ZAP_AUTH_HEADER`.
    * Excluded `@RestControllerAdvice` (`GlobalExceptionHandler`) from OpenAPI schema generation via `@Hidden` to prevent recursive schema stack overflows during dynamic spec ingestion.
2. **HTTP Security Header Hardening (`SecurityConfig.java`):**
    * Added **`Cross-Origin-Resource-Policy: same-origin`** (`CrossOriginResourcePolicy.SAME_ORIGIN`) to mitigate cross-origin side-channel attacks (Spectre) and remediate ZAP's Low-risk CORP finding.
    * Maintained strict `Content-Security-Policy` (CSP), `X-Frame-Options: SAMEORIGIN`, `X-Content-Type-Options: nosniff`, and `Cache-Control: no-store` headers.
3. **Standardized Authentication Error Semantics:**
    * Updated Spring Security's `AuthenticationEntryPoint` from `409 Conflict` to **`401 Unauthorized`** (`HttpServletResponse.SC_UNAUTHORIZED`) to align with RFC 9110 HTTP authentication standards.

---

## 3. Architectural Consequences

### Positive
* **Zero Actionable Runtime Findings:** Achieved **0 High, 0 Medium, and 0 Low** alerts across 563 scanned API endpoints in OWASP ZAP.
* **Repeatable Security Verification:** Developers can execute authenticated DAST scans locally before deployment using a single command without hardcoding credentials.
* **Standards Compliance:** Aligned unauthenticated API error responses (`401`) and browser isolation headers (`CORP`, `CSP`) with OWASP ASVS guidelines.

### Negative / Trade-offs
* **Scan Execution Time:** Full OpenAPI active/passive scanning across 560+ endpoints takes ~1–2 minutes locally, making it better suited for pre-release verification and scheduled CI runs rather than every minor commit.
