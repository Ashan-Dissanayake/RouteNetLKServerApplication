# ADR-0014: Container Security Hardening and Consolidation of SCA onto Trivy

* **Status:** Accepted
* **Date:** 2026-12-17
* **Context:** DevSecOps Pipeline Optimization & Container Hardening (RouteNetLK Backend)

## Context
Previously, Software Composition Analysis (SCA) was handled via `dependency-check-maven` (OWASP Dependency-Check) against the NVD API, while container base OS layers (`eclipse-temurin:17-jre-alpine`) were not scanned for OS-level CVEs prior to Docker Hub publication. Furthermore, `dependency-check-maven` introduced slow build times, external NVD API rate-limit failures, and duplicate suppression maintenance alongside container scanning.

## Decision
We consolidated Java library SCA and Docker container OS scanning onto **Trivy (`aquasec/trivy`)** as a unified blocking gate in Stage 3 of `.github/workflows/deploy.yml`, alongside `Dockerfile` hardening:

1. **Unified Trivy Security Gate (`--vuln-type os,library`):** Replaced `dependency-check-maven` and `owasp-suppressions.xml` with Trivy scanning the built local Docker image (`routenet-backend:${{ github.sha }}`) prior to pushing to Docker Hub, failing the build (`--exit-code 1`) on any unfixed `HIGH` or `CRITICAL` vulnerability.
2. **Base OS Package Patching (`Dockerfile`):** Added `RUN apk update && apk upgrade --no-cache` with a build-time `APK_CACHE_BUST` argument in the runtime stage to remediate Alpine OS CVEs (OpenSSL, BusyBox, SQLite) without invalidating cached Maven `.m2` dependency layers (`--mount=type=cache,target=/root/.m2`).
3. **Centralized VEX Triage (`.trivyignore`):** Migrated verified non-exploitable framework/container CVEs into `.trivyignore` with explicit architectural justifications, while upgrading vulnerable runtime libraries (`jackson-bom` to `2.21.7`).

## Consequences
* **Positive:**
    * Covers both **Java JAR dependencies** and **Alpine Linux OS packages** in a single fast scan (<15 seconds) without requiring an external NVD API key.
    * Eliminates duplicate suppression files (`owasp-suppressions.xml` removed).
    * Guarantees unpatched container images are never pushed to Docker Hub or deployed to AWS EC2.
* **Trade-offs:**
    * Trivy scans occur during the Docker build stage (Stage 3) rather than earlier in the Maven lifecycle; mitigated by providing `scripts/run-trivy-scan.ps1` for pre-push local verification.
