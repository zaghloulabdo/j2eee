# 🧪 Guide de Test Complet

## 📋 Prérequis

1. **MySQL** doit être démarré
2. **Bases de données** créées :
   - `machines_db`
   - `production_db`
   - `maintenance_db`

## 🚀 Ordre de démarrage des services

### 1. Eureka Server (Port 8761)
```bash
# Depuis IntelliJ : Run DiscoveryserviceApplication
# Ou terminal : java -jar discoveryservice/target/discoveryservice-0.0.1-SNAPSHOT.jar
```

**Vérification** : http://localhost:8761
- ✅ Dashboard Eureka visible
- ✅ Aucun service enregistré pour l'instant

### 2. Config Server (Port 8888)
```bash
# Depuis IntelliJ : Run ConfigServerApplication
# Ou terminal : java -jar configserver/target/configserver-0.0.1-SNAPSHOT.jar
```

**Vérification** : 
- http://localhost:8888/service-machines/default
- http://localhost:8888/service-production/default
- http://localhost:8888/service-maintenance/default
- http://localhost:8888/gatewayservice/default

**Eureka** : http://localhost:8761
- ✅ `CONFIGSERVER` apparaît dans la liste

### 3. API Gateway (Port 8080)
```bash
# Depuis IntelliJ : Run GatewayServiceApplication
# Ou terminal : java -jar gatewayservice/target/gatewayservice-0.0.1-SNAPSHOT.jar
```

**Vérification** :
- http://localhost:8080/actuator/health
- http://localhost:8080/actuator/gateway/routes

**Eureka** : http://localhost:8761
- ✅ `GATEWAYSERVICE` apparaît dans la liste

### 4. Service Machines (Port 8081)
```bash
# Depuis IntelliJ : Run ServiceMachinesApplication
# Ou terminal : java -jar service-machines/target/service-machines-0.0.1-SNAPSHOT.jar
```

**Vérification** :
- http://localhost:8081/actuator/health
- http://localhost:8081/api/machines

**Eureka** : http://localhost:8761
- ✅ `SERVICE-MACHINES` apparaît dans la liste

### 5. Service Production (Port 8082)
```bash
# Depuis IntelliJ : Run ServiceProductionApplication
# Ou terminal : java -jar service-production/target/service-production-0.0.1-SNAPSHOT.jar
```

**Vérification** :
- http://localhost:8082/actuator/health
- http://localhost:8082/api/production/orders

**Eureka** : http://localhost:8761
- ✅ `SERVICE-PRODUCTION` apparaît dans la liste

### 6. Service Maintenance (Port 8083)
```bash
# Depuis IntelliJ : Run ServiceMaintenanceApplication
# Ou terminal : java -jar service-maintenance/target/service-maintenance-0.0.1-SNAPSHOT.jar
```

**Vérification** :
- http://localhost:8083/actuator/health
- http://localhost:8083/api/maintenance/schedules

**Eureka** : http://localhost:8761
- ✅ `SERVICE-MAINTENANCE` apparaît dans la liste

## ✅ Checklist de vérification

### Eureka Dashboard
- [ ] 6 services enregistrés : CONFIGSERVER, GATEWAYSERVICE, SERVICE-MACHINES, SERVICE-PRODUCTION, SERVICE-MAINTENANCE, DISCOVERYSERVICE
- [ ] Tous les services ont le statut "UP"

### Config Server
- [ ] Accessible sur http://localhost:8888
- [ ] Peut récupérer les configs de chaque service

### API Gateway
- [ ] Accessible sur http://localhost:8080
- [ ] Routes configurées visibles sur /actuator/gateway/routes

## 🧪 Tests des endpoints

### Test 1 : Créer une Machine (via Gateway)

```bash
POST http://localhost:8080/api/machines
Content-Type: application/json

{
  "code": "MACH-001",
  "name": "Machine de production 1",
  "status": "ACTIVE",
  "location": "Atelier A"
}
```

**Résultat attendu** : 201 Created avec les données de la machine créée

### Test 2 : Lister les machines (via Gateway)

```bash
GET http://localhost:8080/api/machines
```

**Résultat attendu** : Liste des machines (peut être vide au début)

### Test 3 : Créer un planning de maintenance (avec validation Feign)

```bash
POST http://localhost:8080/api/maintenance/schedules
Content-Type: application/json

{
  "plannedAt": "2025-12-01T10:00:00",
  "type": "PREVENTIVE",
  "description": "Maintenance préventive mensuelle",
  "machineId": 1
}
```

**Résultat attendu** :
- Si machine existe : 201 Created
- Si machine n'existe pas : 404 Not Found (validation Feign fonctionne)

### Test 4 : Créer une commande de production

```bash
POST http://localhost:8080/api/production/orders
Content-Type: application/json

{
  "orderNumber": "ORD-001",
  "productCode": "PROD-123",
  "quantity": 100,
  "status": "PENDING",
  "scheduledDate": "2025-12-01T08:00:00"
}
```

**Résultat attendu** : 201 Created

### Test 5 : Tester la communication inter-services (OpenFeign)

1. **Créer d'abord une machine** :
```bash
POST http://localhost:8080/api/machines
{
  "code": "MACH-TEST",
  "name": "Machine de test",
  "status": "ACTIVE",
  "location": "Test"
}
```
Notez l'ID retourné (ex: `id: 1`)

2. **Créer un planning pour cette machine** :
```bash
POST http://localhost:8080/api/maintenance/schedules
{
  "plannedAt": "2025-12-01T10:00:00",
  "type": "PREVENTIVE",
  "description": "Test Feign",
  "machineId": 1
}
```
✅ **Doit fonctionner** (machine existe)

3. **Essayer avec une machine inexistante** :
```bash
POST http://localhost:8080/api/maintenance/schedules
{
  "plannedAt": "2025-12-01T10:00:00",
  "type": "PREVENTIVE",
  "description": "Test Feign",
  "machineId": 999
}
```
❌ **Doit retourner 404** (validation Feign fonctionne)

## 🔍 Vérifications avancées

### Vérifier les logs

Dans les logs de `service-maintenance`, vous devriez voir :
```
Machine 1 validated successfully: Machine de test
Creating maintenance schedule for machine ID: 1
```

### Vérifier Eureka

http://localhost:8761
- Tous les services doivent être "UP"
- Les instances doivent être visibles avec leurs ports

### Vérifier le Gateway

http://localhost:8080/actuator/gateway/routes
- 3 routes configurées :
  - `/api/machines/**` → `lb://service-machines`
  - `/api/production/**` → `lb://service-production`
  - `/api/maintenance/**` → `lb://service-maintenance`

## 📝 Tests Postman/curl

### Collection de tests

1. **Health Checks** :
   - GET http://localhost:8080/actuator/health
   - GET http://localhost:8081/actuator/health
   - GET http://localhost:8082/actuator/health
   - GET http://localhost:8083/actuator/health

2. **CRUD Machines** :
   - POST /api/machines (créer)
   - GET /api/machines (lister)
   - GET /api/machines/{id} (détails)
   - PUT /api/machines/{id} (modifier)
   - DELETE /api/machines/{id} (supprimer)

3. **CRUD Production** :
   - POST /api/production/orders
   - GET /api/production/orders
   - POST /api/production/orders/{id}/batches

4. **CRUD Maintenance** :
   - POST /api/maintenance/schedules (avec validation Feign)
   - GET /api/maintenance/schedules
   - POST /api/maintenance/downtime (avec validation Feign)

## ✅ Critères de succès

- [ ] Tous les services démarrent sans erreur
- [ ] Tous les services sont enregistrés dans Eureka
- [ ] Le Gateway route correctement vers les services
- [ ] Les endpoints CRUD fonctionnent
- [ ] La validation Feign fonctionne (erreur 404 si machine n'existe pas)
- [ ] Les bases de données sont créées et les migrations Flyway s'exécutent

## 🐛 Dépannage

### Service ne démarre pas
- Vérifier que MySQL est démarré
- Vérifier que la base de données existe
- Vérifier les logs pour les erreurs

### Service non visible dans Eureka
- Vérifier que Eureka Server est démarré
- Vérifier la configuration `eureka.client.service-url.defaultZone`
- Attendre quelques secondes (enregistrement asynchrone)

### Erreur 404 sur les routes Gateway
- Vérifier que le service cible est démarré
- Vérifier que le service est enregistré dans Eureka
- Vérifier la configuration des routes dans Config Server

### Erreur Feign
- Vérifier que service-machines est démarré
- Vérifier les logs pour les détails de l'erreur
- Vérifier que le service est visible dans Eureka

