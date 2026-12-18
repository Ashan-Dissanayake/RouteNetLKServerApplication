# ==============================================================================
# Local Container Security Scan Script (Docker Build + Trivy Vulnerability Scan)
# Location: scripts/run-trivy-scan.ps1
# ==============================================================================

$ErrorActionPreference = "Stop"
$ImageName = "routenet-backend:local"

Write-Host "==========================================================" -ForegroundColor Cyan
Write-Host "  RouteNetLK Container Security Scan (Trivy)" -ForegroundColor Cyan
Write-Host "==========================================================" -ForegroundColor Cyan

# 1. Verify Docker Desktop is running (Ignore harmless Linux kernel blkio warnings)
Write-Host "`n[1/3] Checking Docker Engine status..." -ForegroundColor Yellow
cmd /c "docker info >nul 2>&1"
if ($LASTEXITCODE -ne 0) {
    throw "Docker Desktop is not running! Please start Docker Desktop and try again."
}

# 2. Build Local Docker Image (Uses cached Maven .m2; refreshes Alpine OS patches hourly)
Write-Host "`n[2/3] Building local Docker image ($ImageName)..." -ForegroundColor Yellow
$env:DOCKER_BUILDKIT = "1"
$CacheBust = Get-Date -Format "yyyyMMddHH"
docker build --build-arg "APK_CACHE_BUST=$CacheBust" -t $ImageName .
if ($LASTEXITCODE -ne 0) {
    throw "Docker image build failed!"
}

# 3. Run Trivy Vulnerability Scan via Official Container (No local install needed)
Write-Host "`n[3/3] Running Trivy Scan (Severity: HIGH, CRITICAL | Ignore Unfixed)..." -ForegroundColor Yellow
$CacheDir = Join-Path $env:USERPROFILE ".cache\trivy"
if (-not (Test-Path $CacheDir)) { New-Item -ItemType Directory -Path $CacheDir | Out-Null }

$TrivyIgnorePath = Join-Path (Get-Location) ".trivyignore"

docker run --rm `
  -v //var/run/docker.sock:/var/run/docker.sock `
  -v "${CacheDir}:/root/.cache/" `
  -v "${TrivyIgnorePath}:/root/.trivyignore:ro" `
  aquasec/trivy:latest image `
  --timeout 15m `
  --vuln-type os,library `
  --severity HIGH,CRITICAL `
  --ignore-unfixed `
  --ignorefile /root/.trivyignore `
  --exit-code 1 `
  $ImageName

if ($LASTEXITCODE -ne 0) {
    Write-Host "`n[FAILED] High or Critical vulnerabilities found in Docker image!" -ForegroundColor Red
    exit 1
}

Write-Host "`n==========================================================" -ForegroundColor Green
Write-Host "  TRIVY SCAN PASSED! 0 High/Critical Container CVEs." -ForegroundColor Green
Write-Host "==========================================================" -ForegroundColor Green
