# 🔗 Test Feign - Validation Inter-Services

## 🎯 Objectif

Tester que le service-maintenance valide l'existence d'une machine dans service-machines via OpenFeign avant de créer un planning de maintenance.

---

## 📋 Prérequis

1. ✅ Eureka Server démarré (port 8761)
2. ✅ Config Server démarré (port 8888)
3. ✅ Gateway démarré (port 8080)
4. ✅ service-machines démarré (port 8081)
5. ✅ service-maintenance démarré (port 8083)

**Vérification Eureka** : http://localhost:8761
- Les deux services doivent être "UP"

---

## 🧪 Test : Créer un Planning de Maintenance

### Étape 1 : Créer d'abord une machine

**Requête** :
```
POST http://localhost:8080/api/machines
Content-Type: application/json

{
  "code": "MACH-TEST-001",
  "name": "Machine de test Feign",
  "status": "ACTIVE",
  "location": "Atelier Test"
}
```

**Résultat attendu** : 201 Created
```json
{
  "id": 1,
  "code": "MACH-TEST-001",
  "name": "Machine de test Feign",
  "status": "ACTIVE",
  "location": "Atelier Test",
  "equipments": []
}
```

**✅ Important** : Notez l'`id` retourné (ex: `1`)

---

### Étape 2 : Créer un planning avec machine existante (✅ Validation Feign réussie)

**Requête** :
```
POST http://localhost:8080/api/maintenance/schedules
Content-Type: application/json

{
  "plannedAt": "2025-12-15T14:00:00",
  "type": "PREVENTIVE",
  "description": "Test validation Feign - machine existe",
  "machineId": 1
}
```

**Résultat attendu** : 201 Created
```json
{
  "id": 1,
  "plannedAt": "2025-12-15T14:00:00",
  "type": "PREVENTIVE",
  "description": "Test validation Feign - machine existe",
  "machineId": 1,
  "interventions": []
}
```

**✅ Vérification dans les logs de service-maintenance** :
```
Machine 1 validated successfully: Machine de test Feign
Creating maintenance schedule for machine ID: 1
```

**✅ Ce qui se passe** :
1. service-maintenance reçoit la requête
2. Appelle service-machines via OpenFeign : `GET /api/machines/1`
3. service-machines répond avec les données de la machine
4. Validation réussie → Planning créé

---

### Étape 3 : Tester avec machine inexistante (✅ Validation Feign échoue)

**Requête** :
```
POST http://localhost:8080/api/maintenance/schedules
Content-Type: application/json

{
  "plannedAt": "2025-12-15T14:00:00",
  "type": "PREVENTIVE",
  "description": "Test validation Feign - machine n'existe pas",
  "machineId": 99999
}
```

**Résultat attendu** : 404 Not Found
```json
{
  "timestamp": "2025-11-24T...",
  "status": 404,
  "error": "Not Found",
  "message": "Machine not found with ID: 99999",
  "path": "/api/maintenance/schedules"
}
```

**✅ Vérification dans les logs de service-maintenance** :
```
Error validating machine 99999: ...
```

**✅ Ce qui se passe** :
1. service-maintenance reçoit la requête
2. Appelle service-machines via OpenFeign : `GET /api/machines/99999`
3. service-machines répond 404 (machine n'existe pas)
4. Validation échoue → Erreur 404 retournée au client
5. Planning **NON créé**

---

## ✅ Critères de succès

- [ ] Étape 2 : Planning créé avec succès (201) quand machine existe
- [ ] Étape 3 : Erreur 404 retournée quand machine n'existe pas
- [ ] Les logs montrent les appels Feign
- [ ] La communication inter-services fonctionne via Eureka

---

## 🔍 Vérifications supplémentaires

### Vérifier les logs

Dans les logs de **service-maintenance**, vous devriez voir :
```
Machine 1 validated successfully: Machine de test Feign
```

Dans les logs de **service-machines**, vous devriez voir :
```
GET /api/machines/1
```

### Vérifier Eureka

http://localhost:8761
- `SERVICE-MACHINES` doit être visible
- `SERVICE-MAINTENANCE` doit être visible
- Les deux doivent être "UP"

---

## 📝 Résumé

Ce test prouve que :
1. ✅ **OpenFeign fonctionne** : service-maintenance appelle service-machines
2. ✅ **Service Discovery fonctionne** : Eureka trouve service-machines
3. ✅ **Validation fonctionne** : Les plannings ne sont créés que si la machine existe
4. ✅ **Gestion d'erreurs** : Erreur 404 appropriée si machine n'existe pas

