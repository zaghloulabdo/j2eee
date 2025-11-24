# Script de test des routes Gateway
Write-Host "=== Test des Routes Gateway ===" -ForegroundColor Green

$gatewayUrl = "http://localhost:8080"

Write-Host "`n1. Health Check Gateway..." -ForegroundColor Yellow
try {
    $health = Invoke-RestMethod -Uri "$gatewayUrl/actuator/health" -Method Get
    Write-Host "OK: Gateway est UP" -ForegroundColor Green
    Write-Host "Status: $($health.status)" -ForegroundColor Cyan
} catch {
    Write-Host "ERREUR: Gateway non accessible sur $gatewayUrl" -ForegroundColor Red
    Write-Host "Verifiez que le Gateway est demarre" -ForegroundColor Yellow
    exit 1
}

Write-Host "`n2. Routes configurees..." -ForegroundColor Yellow
try {
    $routes = Invoke-RestMethod -Uri "$gatewayUrl/actuator/gateway/routes" -Method Get
    Write-Host "OK: $($routes.Count) route(s) configuree(s)" -ForegroundColor Green
    foreach ($route in $routes) {
        Write-Host "  - $($route.route_id): $($route.predicates[0].args.pattern) -> $($route.uri)" -ForegroundColor Cyan
    }
} catch {
    Write-Host "ERREUR: Impossible de recuperer les routes" -ForegroundColor Red
    Write-Host $_.Exception.Message -ForegroundColor Red
}

Write-Host "`n3. Test route /api/machines..." -ForegroundColor Yellow
try {
    $machines = Invoke-RestMethod -Uri "$gatewayUrl/api/machines" -Method Get
    Write-Host "OK: Route fonctionne! $($machines.Count) machine(s) trouvee(s)" -ForegroundColor Green
} catch {
    if ($_.Exception.Response.StatusCode -eq 404) {
        Write-Host "ERREUR 404: Route non trouvee" -ForegroundColor Red
        Write-Host "Verifiez:" -ForegroundColor Yellow
        Write-Host "  1. L'URL dans Postman est correcte (pas de %0A)" -ForegroundColor Yellow
        Write-Host "  2. service-machines est demarre et dans Eureka" -ForegroundColor Yellow
        Write-Host "  3. Les routes sont configurees dans Config Server" -ForegroundColor Yellow
    } else {
        Write-Host "ERREUR: $($_.Exception.Message)" -ForegroundColor Red
    }
}

Write-Host "`n4. Test service-machines directement..." -ForegroundColor Yellow
try {
    $machines = Invoke-RestMethod -Uri "http://localhost:8081/api/machines" -Method Get
    Write-Host "OK: service-machines accessible directement" -ForegroundColor Green
    Write-Host "  $($machines.Count) machine(s) trouvee(s)" -ForegroundColor Cyan
} catch {
    Write-Host "ERREUR: service-machines non accessible" -ForegroundColor Red
    Write-Host "Verifiez que service-machines est demarre sur le port 8081" -ForegroundColor Yellow
}

Write-Host "`n5. Verification Eureka..." -ForegroundColor Yellow
Write-Host "Ouvrez: http://localhost:8761" -ForegroundColor Cyan
Write-Host "Verifiez que SERVICE-MACHINES est dans la liste avec statut UP" -ForegroundColor Cyan

Write-Host "`n=== Test termine ===" -ForegroundColor Green

