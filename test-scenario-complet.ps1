# Script de test du scénario complet
Write-Host "=== Test du Scenario Complet ===" -ForegroundColor Green
Write-Host "Ce script teste toute la logique metier du systeme MES" -ForegroundColor Cyan

$baseUrl = "http://localhost:8080"
$machineId1 = $null
$machineId2 = $null
$orderId = $null
$batchId = $null
$scheduleId = $null

# ============================================
# ETAPE 1: Creer les machines
# ============================================
Write-Host "`n=== ETAPE 1: Infrastructure (Machines) ===" -ForegroundColor Yellow

Write-Host "`n1.1 Creation machine 1..." -ForegroundColor Cyan
$machine1 = @{
    code = "MACH-001"
    name = "Presse hydraulique"
    status = "ACTIVE"
    location = "Atelier Production A"
} | ConvertTo-Json

try {
    $response = Invoke-RestMethod -Uri "$baseUrl/api/machines" -Method Post -Body $machine1 -ContentType "application/json"
    $machineId1 = $response.id
    Write-Host "OK: Machine 1 creee (ID: $machineId1)" -ForegroundColor Green
} catch {
    Write-Host "ERREUR: $($_.Exception.Message)" -ForegroundColor Red
    exit 1
}

Write-Host "`n1.2 Creation equipement pour machine 1..." -ForegroundColor Cyan
$equipment = @{
    code = "EQ-001"
    type = "Moteur"
    description = "Moteur electrique 15kW"
    machineId = $machineId1
} | ConvertTo-Json

try {
    $response = Invoke-RestMethod -Uri "$baseUrl/api/machines/$machineId1/equipments" -Method Post -Body $equipment -ContentType "application/json"
    Write-Host "OK: Equipement cree (ID: $($response.id))" -ForegroundColor Green
} catch {
    Write-Host "ERREUR: $($_.Exception.Message)" -ForegroundColor Red
}

Write-Host "`n1.3 Creation machine 2..." -ForegroundColor Cyan
$machine2 = @{
    code = "MACH-002"
    name = "Tour CNC"
    status = "ACTIVE"
    location = "Atelier Production B"
} | ConvertTo-Json

try {
    $response = Invoke-RestMethod -Uri "$baseUrl/api/machines" -Method Post -Body $machine2 -ContentType "application/json"
    $machineId2 = $response.id
    Write-Host "OK: Machine 2 creee (ID: $machineId2)" -ForegroundColor Green
} catch {
    Write-Host "ERREUR: $($_.Exception.Message)" -ForegroundColor Red
}

# ============================================
# ETAPE 2: Production
# ============================================
Write-Host "`n=== ETAPE 2: Production ===" -ForegroundColor Yellow

Write-Host "`n2.1 Creation commande de production..." -ForegroundColor Cyan
$order = @{
    orderNumber = "ORD-2025-001"
    productCode = "PROD-ABC-123"
    quantity = 500
    status = "PENDING"
    scheduledDate = "2025-12-01T08:00:00"
} | ConvertTo-Json

try {
    $response = Invoke-RestMethod -Uri "$baseUrl/api/production/orders" -Method Post -Body $order -ContentType "application/json"
    $orderId = $response.id
    Write-Host "OK: Commande creee (ID: $orderId)" -ForegroundColor Green
} catch {
    Write-Host "ERREUR: $($_.Exception.Message)" -ForegroundColor Red
    $orderId = $null
}

if ($orderId) {
    Write-Host "`n2.2 Creation lot de production..." -ForegroundColor Cyan
    $batch = @{
        batchNumber = "BATCH-001"
        startTime = "2025-12-01T08:00:00"
        endTime = $null
        orderId = $orderId
    } | ConvertTo-Json
    
    try {
        $response = Invoke-RestMethod -Uri "$baseUrl/api/production/orders/$orderId/batches" -Method Post -Body $batch -ContentType "application/json"
        $batchId = $response.id
        Write-Host "OK: Lot cree (ID: $batchId)" -ForegroundColor Green
    } catch {
        Write-Host "ERREUR: $($_.Exception.Message)" -ForegroundColor Red
    }
}

# ============================================
# ETAPE 3: Maintenance (avec validation Feign)
# ============================================
Write-Host "`n=== ETAPE 3: Maintenance (avec validation Feign) ===" -ForegroundColor Yellow

Write-Host "`n3.1 Creation pieces de rechange..." -ForegroundColor Cyan
$part1 = @{
    reference = "PART-001"
    designation = "Joint d'etancheite"
    quantityAvailable = 50
} | ConvertTo-Json

try {
    $response = Invoke-RestMethod -Uri "$baseUrl/api/maintenance/parts" -Method Post -Body $part1 -ContentType "application/json"
    Write-Host "OK: Piece 1 creee (ID: $($response.id))" -ForegroundColor Green
} catch {
    Write-Host "ERREUR: $($_.Exception.Message)" -ForegroundColor Red
}

Write-Host "`n3.2 Creation planning maintenance (VALIDATION FEIGN)..." -ForegroundColor Cyan
if ($machineId1) {
    $schedule = @{
        plannedAt = "2025-12-15T14:00:00"
        type = "PREVENTIVE"
        description = "Maintenance preventive mensuelle"
        machineId = $machineId1
    } | ConvertTo-Json
    
    try {
        $response = Invoke-RestMethod -Uri "$baseUrl/api/maintenance/schedules" -Method Post -Body $schedule -ContentType "application/json"
        $scheduleId = $response.id
        Write-Host "OK: Planning cree (ID: $scheduleId)" -ForegroundColor Green
        Write-Host "VALIDATION FEIGN: Machine validee avec succes!" -ForegroundColor Green
    } catch {
        Write-Host "ERREUR: $($_.Exception.Message)" -ForegroundColor Red
        if ($_.Exception.Response.StatusCode -eq 404) {
            Write-Host "C'est normal si la machine n'existe pas (validation Feign fonctionne)" -ForegroundColor Yellow
        }
    }
}

Write-Host "`n3.3 Test validation Feign (machine inexistante)..." -ForegroundColor Cyan
$scheduleInvalid = @{
    plannedAt = "2025-12-15T14:00:00"
    type = "PREVENTIVE"
    description = "Test validation"
    machineId = 99999
} | ConvertTo-Json

try {
    $response = Invoke-RestMethod -Uri "$baseUrl/api/maintenance/schedules" -Method Post -Body $scheduleInvalid -ContentType "application/json"
    Write-Host "ATTENTION: Devrait retourner 404" -ForegroundColor Yellow
} catch {
    if ($_.Exception.Response.StatusCode -eq 404) {
        Write-Host "OK: Validation Feign fonctionne! (404 retourne pour machine inexistante)" -ForegroundColor Green
    } else {
        Write-Host "ERREUR: $($_.Exception.Message)" -ForegroundColor Red
    }
}

# ============================================
# ETAPE 4: Verifications
# ============================================
Write-Host "`n=== ETAPE 4: Verifications ===" -ForegroundColor Yellow

Write-Host "`n4.1 Liste des machines..." -ForegroundColor Cyan
try {
    $response = Invoke-RestMethod -Uri "$baseUrl/api/machines" -Method Get
    Write-Host "OK: $($response.Count) machine(s) trouvee(s)" -ForegroundColor Green
} catch {
    Write-Host "ERREUR: $($_.Exception.Message)" -ForegroundColor Red
}

Write-Host "`n4.2 Liste des commandes..." -ForegroundColor Cyan
try {
    $response = Invoke-RestMethod -Uri "$baseUrl/api/production/orders" -Method Get
    Write-Host "OK: $($response.Count) commande(s) trouvee(s)" -ForegroundColor Green
} catch {
    Write-Host "ERREUR: $($_.Exception.Message)" -ForegroundColor Red
}

Write-Host "`n4.3 Liste des plannings..." -ForegroundColor Cyan
try {
    $response = Invoke-RestMethod -Uri "$baseUrl/api/maintenance/schedules" -Method Get
    Write-Host "OK: $($response.Count) planning(s) trouvee(s)" -ForegroundColor Green
} catch {
    Write-Host "ERREUR: $($_.Exception.Message)" -ForegroundColor Red
}

Write-Host "`n=== Test termine ===" -ForegroundColor Green
Write-Host "Verifiez Eureka: http://localhost:8761" -ForegroundColor Cyan
Write-Host "Verifiez Gateway routes: http://localhost:8080/actuator/gateway/routes" -ForegroundColor Cyan

