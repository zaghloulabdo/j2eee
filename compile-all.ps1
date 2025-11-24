# Script de compilation pour tous les modules
$ErrorActionPreference = "Stop"

Write-Host "=== Compilation du projet microservices ===" -ForegroundColor Green

# Aller à la racine du projet
$rootPath = Split-Path -Parent $MyInvocation.MyCommand.Path
Set-Location $rootPath

# Utiliser le wrapper Maven
$mvnw = Join-Path $rootPath "discoveryservice\mvnw.cmd"

if (-not (Test-Path $mvnw)) {
    Write-Host "Maven wrapper introuvable!" -ForegroundColor Red
    exit 1
}

Write-Host "`n1. Installation du parent POM..." -ForegroundColor Yellow
& $mvnw -f pom.xml clean install -N -DskipTests
if ($LASTEXITCODE -ne 0) {
    Write-Host "Erreur lors de l'installation du parent POM" -ForegroundColor Red
    exit $LASTEXITCODE
}

Write-Host "`n2. Compilation de tous les modules..." -ForegroundColor Yellow
& $mvnw clean install -DskipTests
if ($LASTEXITCODE -eq 0) {
    Write-Host "`n=== Compilation réussie ===" -ForegroundColor Green
} else {
    Write-Host "`n=== Erreur lors de la compilation ===" -ForegroundColor Red
    exit $LASTEXITCODE
}

