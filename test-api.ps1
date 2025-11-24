# Script de test des APIs
Write-Host "=== Tests des APIs ===" -ForegroundColor Green

$baseUrl = "http://localhost:8080"

# Test 1: Health Check Gateway
Write-Host "`n1. Test Health Check Gateway..." -ForegroundColor Yellow
try {
    $response = Invoke-RestMethod -Uri "$baseUrl/actuator/health" -Method Get
    Write-Host "OK: Gateway health check" -ForegroundColor Green
    Write-Host "Status: $($response.status)" -ForegroundColor Cyan
} catch {
    Write-Host "ERREUR: Gateway non accessible" -ForegroundColor Red
    Write-Host $_.Exception.Message -ForegroundColor Red
}

# Test 2: Créer une machine
Write-Host "`n2. Test création machine..." -ForegroundColor Yellow
$machineData = @{
    code = "MACH-001"
    name = "Machine de test"
    status = "ACTIVE"
    location = "Atelier A"
} | ConvertTo-Json

try {
    $response = Invoke-RestMethod -Uri "$baseUrl/api/machines" -Method Post -Body $machineData -ContentType "application/json"
    $machineId = $response.id
    Write-Host "OK: Machine creee avec ID: $machineId" -ForegroundColor Green
    Write-Host "Code: $($response.code), Name: $($response.name)" -ForegroundColor Cyan
} catch {
    Write-Host "ERREUR: Impossible de creer la machine" -ForegroundColor Red
    Write-Host $_.Exception.Message -ForegroundColor Red
    $machineId = $null
}

# Test 3: Lister les machines
Write-Host "`n3. Test liste des machines..." -ForegroundColor Yellow
try {
    $response = Invoke-RestMethod -Uri "$baseUrl/api/machines" -Method Get
    Write-Host "OK: $($response.Count) machine(s) trouvee(s)" -ForegroundColor Green
} catch {
    Write-Host "ERREUR: Impossible de lister les machines" -ForegroundColor Red
}

# Test 4: Créer un planning (validation Feign)
if ($machineId) {
    Write-Host "`n4. Test creation planning (validation Feign)..." -ForegroundColor Yellow
    $scheduleData = @{
        plannedAt = "2025-12-01T10:00:00"
        type = "PREVENTIVE"
        description = "Maintenance preventive"
        machineId = $machineId
    } | ConvertTo-Json
    
    try {
        $response = Invoke-RestMethod -Uri "$baseUrl/api/maintenance/schedules" -Method Post -Body $scheduleData -ContentType "application/json"
        Write-Host "OK: Planning cree avec ID: $($response.id)" -ForegroundColor Green
        Write-Host "Validation Feign fonctionne!" -ForegroundColor Green
    } catch {
        Write-Host "ERREUR: Impossible de creer le planning" -ForegroundColor Red
        Write-Host $_.Exception.Message -ForegroundColor Red
    }
    
    # Test 5: Test avec machine inexistante
    Write-Host "`n5. Test validation Feign (machine inexistante)..." -ForegroundColor Yellow
    $scheduleDataInvalid = @{
        plannedAt = "2025-12-01T10:00:00"
        type = "PREVENTIVE"
        description = "Test validation"
        machineId = 99999
    } | ConvertTo-Json
    
    try {
        $response = Invoke-RestMethod -Uri "$baseUrl/api/maintenance/schedules" -Method Post -Body $scheduleDataInvalid -ContentType "application/json"
        Write-Host "ATTENTION: Devrait retourner une erreur 404" -ForegroundColor Yellow
    } catch {
        if ($_.Exception.Response.StatusCode -eq 404) {
            Write-Host "OK: Validation Feign fonctionne (404 retourne)" -ForegroundColor Green
        } else {
            Write-Host "ERREUR: $($_.Exception.Message)" -ForegroundColor Red
        }
    }
}

# Test 6: Vérifier Eureka
Write-Host "`n6. Test Eureka Dashboard..." -ForegroundColor Yellow
Write-Host "Ouvrez: http://localhost:8761" -ForegroundColor Cyan
Write-Host "Verifiez que tous les services sont enregistres" -ForegroundColor Cyan

Write-Host "`n=== Tests termines ===" -ForegroundColor Green

