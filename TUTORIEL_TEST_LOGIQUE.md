# 🎓 Tutoriel de Test - Logique Métier

## 📚 Objectif

Ce tutoriel vous guide pas à pas pour tester toute la logique métier de votre système MES (Manufacturing Execution System).

## 🎯 Scénario complet : Cycle de production avec maintenance

Nous allons simuler un scénario réel :
1. Créer des machines et équipements
2. Planifier une production
3. Créer un planning de maintenance
4. Vérifier la communication inter-services (OpenFeign)

---

## 📋 Étape 1 : Préparation

### 1.1 Vérifier que tous les services sont démarrés

**Vérification Eureka** : http://localhost:8761

Vous devez voir 6 services :
- ✅ DISCOVERYSERVICE (Eureka Server)
- ✅ CONFIGSERVER
- ✅ GATEWAYSERVICE
- ✅ SERVICE-MACHINES
- ✅ SERVICE-PRODUCTION
- ✅ SERVICE-MAINTENANCE

### 1.2 Vérifier les bases de données

Assurez-vous que MySQL contient :
- `machines_db`
- `production_db`
- `maintenance_db`

---

## 🏭 Étape 2 : Créer l'infrastructure (Machines)

### 2.1 Créer une machine

**Requête** :
```http
POST http://localhost:8080/api/machines
Content-Type: application/json

{
  "code": "MACH-001",
  "name": "Presse hydraulique",
  "status": "ACTIVE",
  "location": "Atelier Production A"
}
```

**Résultat attendu** :
```json
{
  "id": 1,
  "code": "MACH-001",
  "name": "Presse hydraulique",
  "status": "ACTIVE",
  "location": "Atelier Production A",
  "equipments": []
}
```

**✅ Vérification** : Notez l'`id` retourné (ex: `1`)

### 2.2 Créer un équipement pour cette machine

**Requête** :
```http
POST http://localhost:8080/api/machines/1/equipments
Content-Type: application/json

{
  "code": "EQ-001",
  "type": "Moteur",
  "description": "Moteur électrique 15kW",
  "machineId": 1
}
```

**Résultat attendu** :
```json
{
  "id": 1,
  "code": "EQ-001",
  "type": "Moteur",
  "description": "Moteur électrique 15kW",
  "machineId": 1,
  "sensors": []
}
```

### 2.3 Créer une deuxième machine

**Requête** :
```http
POST http://localhost:8080/api/machines
Content-Type: application/json

{
  "code": "MACH-002",
  "name": "Tour CNC",
  "status": "ACTIVE",
  "location": "Atelier Production B"
}
```

**✅ Vérification** : Notez l'`id` retourné (ex: `2`)

### 2.4 Lister toutes les machines

**Requête** :
```http
GET http://localhost:8080/api/machines
```

**Résultat attendu** : Liste avec 2 machines

---

## 🏭 Étape 3 : Gérer la production

### 3.1 Créer une commande de production

**Requête** :
```http
POST http://localhost:8080/api/production/orders
Content-Type: application/json

{
  "orderNumber": "ORD-2025-001",
  "productCode": "PROD-ABC-123",
  "quantity": 500,
  "status": "PENDING",
  "scheduledDate": "2025-12-01T08:00:00"
}
```

**Résultat attendu** :
```json
{
  "id": 1,
  "orderNumber": "ORD-2025-001",
  "productCode": "PROD-ABC-123",
  "quantity": 500,
  "status": "PENDING",
  "scheduledDate": "2025-12-01T08:00:00",
  "batches": []
}
```

**✅ Vérification** : Notez l'`id` de la commande (ex: `1`)

### 3.2 Créer un lot de production

**Requête** :
```http
POST http://localhost:8080/api/production/orders/1/batches
Content-Type: application/json

{
  "batchNumber": "BATCH-001",
  "startTime": "2025-12-01T08:00:00",
  "endTime": null,
  "orderId": 1
}
```

**Résultat attendu** :
```json
{
  "id": 1,
  "batchNumber": "BATCH-001",
  "startTime": "2025-12-01T08:00:00",
  "endTime": null,
  "orderId": 1,
  "outputs": [],
  "qualityChecks": []
}
```

**✅ Vérification** : Notez l'`id` du lot (ex: `1`)

### 3.3 Enregistrer une production

**Requête** :
```http
POST http://localhost:8080/api/production/batches/1/outputs
Content-Type: application/json

{
  "quantity": 150,
  "recordedAt": "2025-12-01T10:30:00",
  "unit": "PIECES",
  "batchId": 1
}
```

**Résultat attendu** :
```json
{
  "id": 1,
  "quantity": 150,
  "recordedAt": "2025-12-01T10:30:00",
  "unit": "PIECES",
  "batchId": 1
}
```

### 3.4 Enregistrer un contrôle qualité

**Requête** :
```http
POST http://localhost:8080/api/production/batches/1/quality
Content-Type: application/json

{
  "metric": "DIMENSION",
  "measuredValue": 10.5,
  "status": "PASS",
  "checkedAt": "2025-12-01T11:00:00",
  "batchId": 1
}
```

**Résultat attendu** :
```json
{
  "id": 1,
  "metric": "DIMENSION",
  "measuredValue": 10.5,
  "status": "PASS",
  "checkedAt": "2025-12-01T11:00:00",
  "batchId": 1
}
```

---

## 🔧 Étape 4 : Gérer la maintenance (avec validation Feign)

### 4.1 Créer des pièces de rechange

**Requête** :
```http
POST http://localhost:8080/api/maintenance/parts
Content-Type: application/json

{
  "reference": "PART-001",
  "designation": "Joint d'étanchéité",
  "quantityAvailable": 50
}
```

**Résultat attendu** :
```json
{
  "id": 1,
  "reference": "PART-001",
  "designation": "Joint d'étanchéité",
  "quantityAvailable": 50
}
```

**Requête** :
```http
POST http://localhost:8080/api/maintenance/parts
Content-Type: application/json

{
  "reference": "PART-002",
  "designation": "Filtre à huile",
  "quantityAvailable": 30
}
```

### 4.2 Créer un planning de maintenance (✅ Validation Feign)

**Requête** :
```http
POST http://localhost:8080/api/maintenance/schedules
Content-Type: application/json

{
  "plannedAt": "2025-12-15T14:00:00",
  "type": "PREVENTIVE",
  "description": "Maintenance préventive mensuelle",
  "machineId": 1
}
```

**✅ Vérification** :
- Le service-maintenance appelle service-machines via OpenFeign
- Si la machine existe → Planning créé avec succès (201)
- Si la machine n'existe pas → Erreur 404

**Résultat attendu** (si machine existe) :
```json
{
  "id": 1,
  "plannedAt": "2025-12-15T14:00:00",
  "type": "PREVENTIVE",
  "description": "Maintenance préventive mensuelle",
  "machineId": 1,
  "interventions": []
}
```

**✅ Vérification dans les logs** :
```
Machine 1 validated successfully: Presse hydraulique
Creating maintenance schedule for machine ID: 1
```

### 4.3 Tester la validation Feign (machine inexistante)

**Requête** :
```http
POST http://localhost:8080/api/maintenance/schedules
Content-Type: application/json

{
  "plannedAt": "2025-12-15T14:00:00",
  "type": "PREVENTIVE",
  "description": "Test validation",
  "machineId": 999
}
```

**Résultat attendu** :
```json
{
  "timestamp": "2025-11-24T...",
  "status": 404,
  "error": "Not Found",
  "message": "Machine not found with ID: 999",
  "path": "/api/maintenance/schedules"
}
```

**✅ Vérification** : La validation Feign fonctionne !

### 4.4 Créer une intervention

**Requête** :
```http
POST http://localhost:8080/api/maintenance/schedules/1/interventions
Content-Type: application/json

{
  "startedAt": "2025-12-15T14:00:00",
  "finishedAt": "2025-12-15T16:30:00",
  "status": "COMPLETED",
  "description": "Remplacement du joint et du filtre",
  "scheduleId": 1,
  "partIds": [1, 2]
}
```

**Résultat attendu** :
```json
{
  "id": 1,
  "startedAt": "2025-12-15T14:00:00",
  "finishedAt": "2025-12-15T16:30:00",
  "status": "COMPLETED",
  "description": "Remplacement du joint et du filtre",
  "scheduleId": 1,
  "usedParts": [
    {
      "id": 1,
      "reference": "PART-001",
      "designation": "Joint d'étanchéité",
      "quantityAvailable": 50
    },
    {
      "id": 2,
      "reference": "PART-002",
      "designation": "Filtre à huile",
      "quantityAvailable": 30
    }
  ]
}
```

### 4.5 Déclarer un arrêt machine (✅ Validation Feign)

**Requête** :
```http
POST http://localhost:8080/api/maintenance/downtime
Content-Type: application/json

{
  "startedAt": "2025-12-10T09:00:00",
  "endedAt": "2025-12-10T11:30:00",
  "reason": "Panne mécanique - réparation urgente",
  "machineId": 1
}
```

**✅ Vérification** :
- Le service-maintenance valide que la machine existe via Feign
- Si OK → Arrêt déclaré (201)

**Résultat attendu** :
```json
{
  "id": 1,
  "startedAt": "2025-12-10T09:00:00",
  "endedAt": "2025-12-10T11:30:00",
  "reason": "Panne mécanique - réparation urgente",
  "machineId": 1
}
```

---

## 🔍 Étape 5 : Vérifications et requêtes de lecture

### 5.1 Lister les machines avec leurs équipements

**Requête** :
```http
GET http://localhost:8080/api/machines
```

**Vérification** : Voir les machines avec leurs équipements

### 5.2 Obtenir les plannings pour une machine

**Requête** :
```http
GET http://localhost:8080/api/maintenance/schedules/machine/1
```

**Résultat attendu** : Liste des plannings pour la machine 1

### 5.3 Obtenir les arrêts pour une machine

**Requête** :
```http
GET http://localhost:8080/api/maintenance/downtime/machine/1
```

**Résultat attendu** : Liste des arrêts pour la machine 1

### 5.4 Obtenir les lots d'une commande

**Requête** :
```http
GET http://localhost:8080/api/production/orders/1/batches
```

**Résultat attendu** : Liste des lots de la commande 1

---

## ✅ Checklist de validation

### Fonctionnalités Machines
- [ ] Créer une machine
- [ ] Créer un équipement
- [ ] Lister les machines
- [ ] Modifier une machine
- [ ] Supprimer une machine

### Fonctionnalités Production
- [ ] Créer une commande
- [ ] Créer un lot
- [ ] Enregistrer une production
- [ ] Enregistrer un contrôle qualité
- [ ] Lister les commandes

### Fonctionnalités Maintenance
- [ ] Créer des pièces
- [ ] Créer un planning (avec validation Feign)
- [ ] Créer une intervention avec pièces
- [ ] Déclarer un arrêt (avec validation Feign)
- [ ] Lister les plannings par machine

### Communication Inter-Services
- [ ] Validation Feign fonctionne (machine existe → OK)
- [ ] Validation Feign fonctionne (machine n'existe pas → 404)
- [ ] Logs montrent les appels Feign

### API Gateway
- [ ] Toutes les requêtes passent par le Gateway (port 8080)
- [ ] Le Gateway route correctement vers les services
- [ ] Les routes sont visibles dans /actuator/gateway/routes

---

## 🎯 Scénario de test complet (résumé)

1. ✅ Créer 2 machines
2. ✅ Créer des équipements
3. ✅ Créer une commande de production
4. ✅ Créer un lot et enregistrer la production
5. ✅ Créer des pièces de rechange
6. ✅ Créer un planning de maintenance (validation Feign ✅)
7. ✅ Créer une intervention avec pièces
8. ✅ Déclarer un arrêt (validation Feign ✅)
9. ✅ Tester la validation Feign avec machine inexistante (404 ✅)

---

## 📊 Résultat attendu

À la fin de ce tutoriel, vous devriez avoir :

- **2 machines** créées
- **1 équipement** créé
- **1 commande de production** avec 1 lot
- **1 production** enregistrée
- **1 contrôle qualité** enregistré
- **2 pièces** créées
- **1 planning de maintenance** créé (avec validation Feign)
- **1 intervention** créée avec 2 pièces
- **1 arrêt** déclaré (avec validation Feign)

Tous ces éléments sont liés et forment un scénario complet de fonctionnement du système MES.

