# ⚡ Tests Rapides

## 🚀 Démarrage rapide

### 1. Lancer tous les services (dans l'ordre)

**IntelliJ IDEA** :
1. Run `DiscoveryserviceApplication` (Port 8761)
2. Run `ConfigServerApplication` (Port 8888)
3. Run `GatewayServiceApplication` (Port 8080)
4. Run `ServiceMachinesApplication` (Port 8081)
5. Run `ServiceProductionApplication` (Port 8082)
6. Run `ServiceMaintenanceApplication` (Port 8083)

**Terminal** :
```powershell
# Terminal 1
java -jar discoveryservice/target/discoveryservice-0.0.1-SNAPSHOT.jar

# Terminal 2
java -jar configserver/target/configserver-0.0.1-SNAPSHOT.jar

# Terminal 3
java -jar gatewayservice/target/gatewayservice-0.0.1-SNAPSHOT.jar

# Terminal 4
java -jar service-machines/target/service-machines-0.0.1-SNAPSHOT.jar

# Terminal 5
java -jar service-production/target/service-production-0.0.1-SNAPSHOT.jar

# Terminal 6
java -jar service-maintenance/target/service-maintenance-0.0.1-SNAPSHOT.jar
```

## ✅ Vérifications rapides

### 1. Eureka Dashboard
**URL** : http://localhost:8761

**Vérifier** :
- ✅ 6 services enregistrés
- ✅ Tous avec statut "UP"

### 2. Test simple via Gateway

**Créer une machine** :
```bash
curl -X POST http://localhost:8080/api/machines \
  -H "Content-Type: application/json" \
  -d '{
    "code": "MACH-001",
    "name": "Machine Test",
    "status": "ACTIVE",
    "location": "Atelier A"
  }'
```

**Lister les machines** :
```bash
curl http://localhost:8080/api/machines
```

### 3. Test OpenFeign (communication inter-services)

**Créer un planning avec machine existante** :
```bash
curl -X POST http://localhost:8080/api/maintenance/schedules \
  -H "Content-Type: application/json" \
  -d '{
    "plannedAt": "2025-12-01T10:00:00",
    "type": "PREVENTIVE",
    "description": "Test Feign",
    "machineId": 1
  }'
```

**Résultat attendu** : 201 Created ✅

**Créer un planning avec machine inexistante** :
```bash
curl -X POST http://localhost:8080/api/maintenance/schedules \
  -H "Content-Type: application/json" \
  -d '{
    "plannedAt": "2025-12-01T10:00:00",
    "type": "PREVENTIVE",
    "description": "Test Feign",
    "machineId": 999
  }'
```

**Résultat attendu** : 404 Not Found ✅ (validation Feign fonctionne)

## 🧪 Script de test automatique

Exécuter le script PowerShell :
```powershell
powershell -ExecutionPolicy Bypass -File .\test-api.ps1
```

Ce script teste :
- ✅ Health check du Gateway
- ✅ Création d'une machine
- ✅ Liste des machines
- ✅ Création d'un planning (validation Feign)
- ✅ Test avec machine inexistante (validation Feign)

## 📊 Checklist finale

- [ ] Eureka : 6 services enregistrés
- [ ] Config Server : Accessible sur port 8888
- [ ] Gateway : Routes configurées
- [ ] Service Machines : CRUD fonctionne
- [ ] Service Production : CRUD fonctionne
- [ ] Service Maintenance : CRUD fonctionne
- [ ] OpenFeign : Validation inter-services fonctionne

## 🎯 Tests à effectuer

1. **Test basique** : Créer, lire, modifier, supprimer dans chaque service
2. **Test Gateway** : Tous les appels passent par le Gateway (port 8080)
3. **Test Feign** : Validation de machine avant création de planning
4. **Test Eureka** : Vérifier que tous les services sont découverts
5. **Test Config Server** : Vérifier que les configs sont récupérées

