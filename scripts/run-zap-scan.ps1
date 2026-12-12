# ==============================================================================
# OWASP ZAP Authenticated DAST API Scan Script
# Location: scripts/run-zap-scan.ps1
# ==============================================================================

$ErrorActionPreference = "Stop"

# 1. Prompt user securely for credentials
$Username = Read-Host "Enter API Username"
$SecurePass = Read-Host "Enter API Password" -AsSecureString
$Password = [System.Runtime.InteropServices.Marshal]::PtrToStringAuto(
    [System.Runtime.InteropServices.Marshal]::SecureStringToBSTR($SecurePass)
)

Write-Host "`n1. Authenticating against local Spring Boot API..." -ForegroundColor Cyan
$body = @{
    username = $Username
    password = $Password
} | ConvertTo-Json

try {
    $response = Invoke-RestMethod -Uri "http://localhost:8080/login" `
                                  -Method Post `
                                  -ContentType "application/json" `
                                  -Body $body
    $jwt = $response.data.token

    if ([string]::IsNullOrWhiteSpace($jwt)) {
        throw "JWT token was empty in the login response!"
    }
    Write-Host "   -> JWT Token successfully retrieved!" -ForegroundColor Green
}
catch {
    Write-Error "Login failed! Make sure Spring Boot is running on port 8080 and credentials are valid. Error: $_"
    exit 1
}
finally {
    # Clear plain-text password from memory
    $Password = $null
}

# 2. Run OWASP ZAP API Scan via Docker
Write-Host "`n2. Starting OWASP ZAP Authenticated API Scan..." -ForegroundColor Cyan

$targetHost = "host.docker.internal:8080"
$apiDocsUrl = "http://$targetHost/v3/api-docs"
$overrideUrl = "http://$targetHost"

# Create a temporary reports directory if it doesn't exist
$reportDir = Join-Path (Get-Location) "target\zap-reports"
if (-not (Test-Path $reportDir)) {
    New-Item -ItemType Directory -Path $reportDir | Out-Null
}

docker run --rm --add-host=host.docker.internal:host-gateway `
  -v "${reportDir}:/zap/wrk:rw" `
  -e ZAP_AUTH_HEADER="Authorization" `
  -e ZAP_AUTH_HEADER_VALUE="Bearer $jwt" `
  -e ZAP_AUTH_HEADER_SITE="$targetHost" `
  ghcr.io/zaproxy/zaproxy:stable zap-api-scan.py `
  -t "$apiDocsUrl" `
  -f openapi `
  -O "$overrideUrl" `
  -r zap-dast-report.html

Write-Host "`n3. Scan Complete! Report saved to: ${reportDir}\zap-dast-report.html" -ForegroundColor Green
