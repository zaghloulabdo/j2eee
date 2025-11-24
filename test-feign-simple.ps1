# Test simple de validation Feign
Write-Host "=== Test Validation Feign ===" -ForegroundColor Green

$baseUrl = "http://localhost:8080"
$machineId = $null

Write-Host "`nETAPE 1: Creation d'une machine..." -ForegroundColor Yellow
$machine = @{
    code = "MACH-TEST-001"
    name = "Machine de test Feign"
    status = "ACTIVE"
    location = "Atelier Test"
} | ConvertTo-Json

try {
    $response = Invoke-RestMethod -Uri "$baseUrl/api/machines" -Method Post -Body $machine -ContentType "application/json"
    $machineId = $response.id
    Write-Host "OK: Machine creee avec ID: $machineId" -ForegroundColor Green
} catch {
    Write-Host "ERREUR: Impossible de creer la machine" -ForegroundColor Red
    Write-Host $_.Exception.Message -ForegroundColor Red
    exit 1
}

Write-Host "`nETAPE 2: Creation planning avec machine existante (Validation Feign)..." -ForegroundColor Yellow
$schedule = @{
    plannedAt = "2025-12-15T14:00:00"
    type = "PREVENTIVE"
    description = "Test validation Feign - machine existe"
    machineId = $machineId
} | ConvertTo-Json

try {
    $response = Invoke-RestMethod -Uri "$baseUrl/api/maintenance/schedules" -Method Post -Body $schedule -ContentType "application/json"
    Write-Host "OK: Planning cree avec ID: $($response.id)" -ForegroundColor Green
    Write-Host "VALIDATION FEIGN: Machine validee avec succes!" -ForegroundColor Green
} catch {
    Write-Host "ERREUR: $($_.Exception.Message)" -ForegroundColor Red
}

Write-Host "`nETAPE 3: Test avec machine inexistante (Validation Feign doit echouer)..." -ForegroundColor Yellow
$scheduleInvalid = @{
    plannedAt = "2025-12-15T14:00:00"
    type = "PREVENTIVE"
    description = "Test validation Feign - machine n'existe pas"
    machineId = 99999
} | ConvertTo-Json

try {
    $response = Invoke-RestMethod -Uri "$baseUrl/api/maintenance/schedules" -Method Post -Body $scheduleInvalid -ContentType "application/json"
    Write-Host "ATTENTION: Devrait retourner 404" -ForegroundColor Yellow
} catch {
    if ($_.Exception.Response.StatusCode -eq 404) {
        Write-Host "OK: Validation Feign fonctionne! (404 retourne pour machine inexistante)" -ForegroundColor Green
        Write-Host "Le planning n'a pas ete cree - c'est correct!" -ForegroundColor Green
    } else {
        Write-Host "ERREUR: $($_.Exception.Message)" -ForegroundColor Red
    }
}

Write-Host "`n=== Test termine ===" -ForegroundColor Green
Write-Host "Verifiez les logs de service-maintenance pour voir les appels Feign" -ForegroundColor Cyan

