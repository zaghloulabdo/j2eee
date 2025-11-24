# Script de compilation module par module
$ErrorActionPreference = "Continue"

Write-Host "=== Compilation module par module ===" -ForegroundColor Green

$rootPath = Split-Path -Parent $MyInvocation.MyCommand.Path
Set-Location $rootPath

$mvnw = Join-Path $rootPath "discoveryservice\mvnw.cmd"

$modules = @(
    "discoveryservice",
    "configserver", 
    "gatewayservice",
    "service-machines",
    "service-production",
    "service-maintenance"
)

foreach ($module in $modules) {
    Write-Host ""
    Write-Host "========================================" -ForegroundColor Cyan
    Write-Host "Compilation de: $module" -ForegroundColor Yellow
    Write-Host "========================================" -ForegroundColor Cyan
    
    $modulePath = Join-Path $rootPath $module
    $pomFile = Join-Path $modulePath "pom.xml"
    
    if (-not (Test-Path $pomFile)) {
        Write-Host "POM introuvable: $pomFile" -ForegroundColor Red
        continue
    }
    
    & $mvnw -f $pomFile clean compile -DskipTests
    
    if ($LASTEXITCODE -eq 0) {
        Write-Host "OK: $module compile avec succes" -ForegroundColor Green
    } else {
        Write-Host "ERREUR: $module" -ForegroundColor Red
        Write-Host "Code de sortie: $LASTEXITCODE" -ForegroundColor Red
    }
}

Write-Host ""
Write-Host "=== Compilation terminee ===" -ForegroundColor Green
