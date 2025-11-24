# 📮 Exemples de Requêtes POST

## 🌐 Via API Gateway (Port 8080) - Recommandé

### 1. Créer une Machine

**URL** : `http://localhost:8080/api/machines`  
**Method** : `POST`  
**Headers** :
```
Content-Type: application/json
```

**Body (JSON)** :
```json
{
  "code": "MACH-001",
  "name": "Presse hydraulique",
  "status": "ACTIVE",
  "location": "Atelier Production A"
}
```

**Résultat attendu** : 201 Created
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

---

### 2. Créer un Équipement

**URL** : `http://localhost:8080/api/machines/1/equipments`  
**Method** : `POST`  
**Headers** :
```
Content-Type: application/json
```

**Body (JSON)** :
```json
{
  "code": "EQ-001",
  "type": "Moteur",
  "description": "Moteur électrique 15kW",
  "machineId": 1
}
```

**Note** : Remplacez `1` par l'ID de la machine créée précédemment.

---

### 3. Créer une Commande de Production

**URL** : `http://localhost:8080/api/production/orders`  
**Method** : `POST`  
**Headers** :
```
Content-Type: application/json
```

**Body (JSON)** :
```json
{
  "orderNumber": "ORD-2025-001",
  "productCode": "PROD-ABC-123",
  "quantity": 500,
  "status": "PENDING",
  "scheduledDate": "2025-12-01T08:00:00"
}
```

**Résultat attendu** : 201 Created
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

---

### 4. Créer un Lot de Production

**URL** : `http://localhost:8080/api/production/orders/1/batches`  
**Method** : `POST`  
**Headers** :
```
Content-Type: application/json
```

**Body (JSON)** :
```json
{
  "batchNumber": "BATCH-001",
  "startTime": "2025-12-01T08:00:00",
  "endTime": null,
  "orderId": 1
}
```

**Note** : Remplacez `1` par l'ID de la commande créée précédemment.

---

### 5. Enregistrer une Production

**URL** : `http://localhost:8080/api/production/batches/1/outputs`  
**Method** : `POST`  
**Headers** :
```
Content-Type: application/json
```

**Body (JSON)** :
```json
{
  "quantity": 150,
  "recordedAt": "2025-12-01T10:30:00",
  "unit": "PIECES",
  "batchId": 1
}
```

**Note** : Remplacez `1` par l'ID du lot créé précédemment.

---

### 6. Enregistrer un Contrôle Qualité

**URL** : `http://localhost:8080/api/production/batches/1/quality`  
**Method** : `POST`  
**Headers** :
```
Content-Type: application/json
```

**Body (JSON)** :
```json
{
  "metric": "DIMENSION",
  "measuredValue": 10.5,
  "status": "PASS",
  "checkedAt": "2025-12-01T11:00:00",
  "batchId": 1
}
```

---

### 7. Créer une Pièce de Rechange

**URL** : `http://localhost:8080/api/maintenance/parts`  
**Method** : `POST`  
**Headers** :
```
Content-Type: application/json
```

**Body (JSON)** :
```json
{
  "reference": "PART-001",
  "designation": "Joint d'étanchéité",
  "quantityAvailable": 50
}
```

---

### 8. Créer un Planning de Maintenance (✅ avec validation Feign)

**URL** : `http://localhost:8080/api/maintenance/schedules`  
**Method** : `POST`  
**Headers** :
```
Content-Type: application/json
```

**Body (JSON)** :
```json
{
  "plannedAt": "2025-12-15T14:00:00",
  "type": "PREVENTIVE",
  "description": "Maintenance préventive mensuelle",
  "machineId": 1
}
```

**✅ Important** : Cette requête valide que la machine existe via OpenFeign !
- Si machine existe → 201 Created
- Si machine n'existe pas → 404 Not Found

**Note** : Remplacez `1` par l'ID d'une machine existante.

---

### 9. Créer une Intervention

**URL** : `http://localhost:8080/api/maintenance/schedules/1/interventions`  
**Method** : `POST`  
**Headers** :
```
Content-Type: application/json
```

**Body (JSON)** :
```json
{
  "startedAt": "2025-12-15T14:00:00",
  "finishedAt": "2025-12-15T16:30:00",
  "status": "COMPLETED",
  "description": "Remplacement du joint et du filtre",
  "scheduleId": 1,
  "partIds": [1, 2]
}
```

**Note** : 
- Remplacez `1` par l'ID du planning créé précédemment
- Remplacez `[1, 2]` par les IDs des pièces créées précédemment

---

### 10. Déclarer un Arrêt Machine (✅ avec validation Feign)

**URL** : `http://localhost:8080/api/maintenance/downtime`  
**Method** : `POST`  
**Headers** :
```
Content-Type: application/json
```

**Body (JSON)** :
```json
{
  "startedAt": "2025-12-10T09:00:00",
  "endedAt": "2025-12-10T11:30:00",
  "reason": "Panne mécanique - réparation urgente",
  "machineId": 1
}
```

**✅ Important** : Cette requête valide que la machine existe via OpenFeign !

---

## 📋 Configuration Postman

### Collection recommandée

Créez une collection Postman avec ces requêtes dans l'ordre :

1. **Machines**
   - POST /api/machines (créer machine)
   - POST /api/machines/{id}/equipments (créer équipement)

2. **Production**
   - POST /api/production/orders (créer commande)
   - POST /api/production/orders/{id}/batches (créer lot)
   - POST /api/production/batches/{id}/outputs (enregistrer production)
   - POST /api/production/batches/{id}/quality (contrôle qualité)

3. **Maintenance**
   - POST /api/maintenance/parts (créer pièce)
   - POST /api/maintenance/schedules (créer planning - validation Feign)
   - POST /api/maintenance/schedules/{id}/interventions (créer intervention)
   - POST /api/maintenance/downtime (déclarer arrêt - validation Feign)

---

## 🔍 Vérifications

Après chaque POST, vérifiez :
- ✅ Code de réponse : 201 Created (ou 200 OK)
- ✅ Body de réponse contient l'entité créée avec un ID
- ✅ Pas d'erreurs de validation

## ⚠️ Erreurs courantes

### 400 Bad Request
- Vérifiez que tous les champs obligatoires sont présents
- Vérifiez les formats (dates, nombres)

### 404 Not Found
- Vérifiez que l'URL est correcte (pas de `%0A`)
- Vérifiez que le service est démarré
- Pour maintenance : vérifiez que la machine existe (validation Feign)

### 500 Internal Server Error
- Vérifiez les logs du service
- Vérifiez que la base de données est accessible
- Vérifiez que les migrations Flyway sont exécutées

