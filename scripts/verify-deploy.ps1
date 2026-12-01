# ============================================================
# Deploy verification script (Lab 7 hardening)
# Checks: WAR exists, port 8080 listening, /health returns app and db status.
# Usage: powershell -ExecutionPolicy Bypass -File scripts\verify-deploy.ps1
# ============================================================
param(
    [string]$Context = "campus-lost-found",
    [string]$BaseUrl = "http://localhost:8080"
)

$war = Join-Path $PSScriptRoot "..\target\campus-lost-found.war"
if (Test-Path $war) {
    Write-Output "[OK] WAR found: $war"
} else {
    Write-Output "[FAIL] WAR missing: $war"
    exit 1
}

$port = Get-NetTCPConnection -LocalPort 8080 -State Listen -ErrorAction SilentlyContinue
if ($port) {
    Write-Output "[OK] Port 8080 is listening"
} else {
    Write-Output "[FAIL] Port 8080 is not listening. Start Tomcat9 first."
    exit 1
}

try {
    $resp = Invoke-WebRequest -Uri "$BaseUrl/$Context/health" -UseBasicParsing -TimeoutSec 8
    Write-Output "[OK] Health check HTTP $($resp.StatusCode): $($resp.Content)"
} catch {
    Write-Output "[FAIL] Health check failed: $($_.Exception.Message)"
    exit 1
}

Write-Output "Deploy verification finished."
