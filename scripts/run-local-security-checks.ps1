# ==============================================================================
# Local DevSecOps Pre-Push Verification Script (Tests + JaCoCo + SonarCloud SAST)
# Location: scripts/run-local-security-checks.ps1
# ==============================================================================

$ErrorActionPreference = "Stop"

Write-Host "==========================================================" -ForegroundColor Cyan
Write-Host "  RouteNetLK Local SAST & Coverage Verification" -ForegroundColor Cyan
Write-Host "==========================================================" -ForegroundColor Cyan

# 1. Verify Docker Desktop is running (for Testcontainers)
cmd /c "docker info >nul 2>&1"
if ($LASTEXITCODE -ne 0) {
    throw "Docker Desktop is not running! Please start Docker Desktop first."
}

# 2. Prompt cleanly for SonarCloud Token
$SonarToken = if ($env:SONAR_TOKEN) { $env:SONAR_TOKEN.Trim() } else {
    (Read-Host "Enter SonarCloud Token (for SAST)").Trim()
}

# 3. Run ALL Tests (Unit + Repository Integration) & Generate JaCoCo Coverage Report
Write-Host "`n[1/2] Running All Tests & Generating JaCoCo Coverage Report..." -ForegroundColor Yellow
$env:SPRING_PROFILES_ACTIVE = "test"
$env:TESTCONTAINERS_RYUK_DISABLED = "true"
./mvnw clean test
if ($LASTEXITCODE -ne 0) { throw "Tests or JaCoCo report generation failed!" }

# 4. Run SonarCloud SAST & Quality Gate Check
Write-Host "`n[2/2] Running SonarCloud SAST & Quality Gate..." -ForegroundColor Yellow
./mvnw org.sonarsource.scanner.maven:sonar-maven-plugin:sonar "-Dsonar.host.url=https://sonarcloud.io" "-Dsonar.token=$SonarToken" "-Dsonar.qualitygate.wait=true" "-Dsonar.coverage.jacoco.xmlReportPaths=target/site/jacoco/jacoco.xml"
if ($LASTEXITCODE -ne 0) { throw "SonarCloud SAST Quality Gate Failed!" }

Write-Host "`n==========================================================" -ForegroundColor Green
Write-Host "  ALL CHECKS PASSED! Ready to Push." -ForegroundColor Green
Write-Host "==========================================================" -ForegroundColor Green
