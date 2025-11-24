# Script PowerShell pour lancer les services MES
# Usage: .\start-services.ps1

Write-Host "========================================" -ForegroundColor Cyan
Write-Host "  Démarrage des services MES" -ForegroundColor Cyan
Write-Host "========================================" -ForegroundColor Cyan
Write-Host ""

# Obtenir le répertoire du script
$scriptPath = Split-Path -Parent $MyInvocation.MyCommand.Path

# Terminal 1 - Eureka Server
Write-Host "[1/2] Démarrage d'Eureka Server sur le port 8761..." -ForegroundColor Yellow
Start-Process powershell -ArgumentList "-NoExit", "-Command", "cd '$scriptPath\discoveryservice'; Write-Host 'Eureka Server - Port 8761' -ForegroundColor Green; Write-Host 'Dashboard: http://localhost:8761' -ForegroundColor Cyan; mvn spring-boot:run"

# Attendre que Eureka démarre
Write-Host "Attente de 15 secondes pour le démarrage d'Eureka..." -ForegroundColor Yellow
Start-Sleep -Seconds 15

# Terminal 2 - Microservice
Write-Host "[2/2] Démarrage du microservice MES sur le port 8081..." -ForegroundColor Yellow
Start-Process powershell -ArgumentList "-NoExit", "-Command", "cd '$scriptPath\serviceguser'; Write-Host 'Microservice MES - Port 8081' -ForegroundColor Green; Write-Host 'API: http://localhost:8081/api/machines' -ForegroundColor Cyan; mvn spring-boot:run"

Write-Host ""
Write-Host "========================================" -ForegroundColor Green
Write-Host "  Services lancés !" -ForegroundColor Green
Write-Host "========================================" -ForegroundColor Green
Write-Host ""
Write-Host "Eureka Dashboard: http://localhost:8761" -ForegroundColor Cyan
Write-Host "API Microservice: http://localhost:8081/api/machines" -ForegroundColor Cyan
Write-Host ""
Write-Host "Appuyez sur Ctrl+C dans chaque terminal pour arrêter les services" -ForegroundColor Yellow

