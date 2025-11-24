# Script de compilation pour tous les modules
Write-Host "=== Compilation du projet microservices ===" -ForegroundColor Green

# Aller à la racine du projet
$rootPath = Split-Path -Parent $MyInvocation.MyCommand.Path
Set-Location $rootPath

# Utiliser le wrapper Maven du module discoveryservice
$mvnw = Join-Path $rootPath "discoveryservice\mvnw.cmd"

if (Test-Path $mvnw) {
    Write-Host "Compilation en cours..." -ForegroundColor Yellow
    & $mvnw clean install -DskipTests
    if ($LASTEXITCODE -eq 0) {
        Write-Host "=== Compilation réussie ===" -ForegroundColor Green
    } else {
        Write-Host "=== Erreur lors de la compilation ===" -ForegroundColor Red
        exit $LASTEXITCODE
    }
} else {
    Write-Host "Maven wrapper introuvable!" -ForegroundColor Red
    exit 1
}

