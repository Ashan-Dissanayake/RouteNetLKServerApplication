# ==============================================================================
# Local DevSecOps Pre-Push Verification Script (Tests + JaCoCo + SCA + SAST)
# Location: scripts/run-local-security-checks.ps1
# ==============================================================================

$ErrorActionPreference = "Stop"

Write-Host "==========================================================" -ForegroundColor Cyan
Write-Host "  RouteNetLK Local DevSecOps Verification Suite" -ForegroundColor Cyan
Write-Host "==========================================================" -ForegroundColor Cyan

# 1. Prompt cleanly for Secrets
$NvdApiKey = if ($env:NVD_API_KEY) { $env:NVD_API_KEY.Trim() } else {
    (Read-Host "Enter NVD API Key (Press Enter to skip & use local cache)").Trim()
}

$SonarToken = if ($env:SONAR_TOKEN) { $env:SONAR_TOKEN.Trim() } else {
    (Read-Host "Enter SonarCloud Token (for SAST)").Trim()
}

# 2. Run ALL Tests (Unit + Repository Integration) & Generate JaCoCo Coverage Report
Write-Host "`n[1/3] Running All Tests & Generating JaCoCo Coverage Report..." -ForegroundColor Yellow
$env:SPRING_PROFILES_ACTIVE = "test"
$env:TESTCONTAINERS_RYUK_DISABLED = "true"
./mvnw clean test
if ($LASTEXITCODE -ne 0) { throw "Tests or JaCoCo report generation failed!" }

# 3. Run OWASP Dependency-Check (SCA)
Write-Host "`n[2/3] Running OWASP Dependency-Check (SCA)..." -ForegroundColor Yellow
if ([string]::IsNullOrWhiteSpace($NvdApiKey)) {
    ./mvnw dependency-check:check "-DautoUpdate=false"
} else {
    ./mvnw dependency-check:check "-DnvdApiKey=$NvdApiKey"
}
if ($LASTEXITCODE -ne 0) { throw "OWASP SCA Security Gate Failed (CVSS >= 7 found)!" }

# 4. Run SonarCloud SAST & Quality Gate Check
Write-Host "`n[3/3] Running SonarCloud SAST & Quality Gate..." -ForegroundColor Yellow
./mvnw org.sonarsource.scanner.maven:sonar-maven-plugin:sonar "-Dsonar.host.url=https://sonarcloud.io" "-Dsonar.token=$SonarToken" "-Dsonar.qualitygate.wait=true" "-Dsonar.coverage.jacoco.xmlReportPaths=target/site/jacoco/jacoco.xml"
if ($LASTEXITCODE -ne 0) { throw "SonarCloud SAST Quality Gate Failed!" }

Write-Host "`n==========================================================" -ForegroundColor Green
Write-Host "  ALL SECURITY GATES PASSED! Ready to Push." -ForegroundColor Green
Write-Host "==========================================================" -ForegroundColor Green
