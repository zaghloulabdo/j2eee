# 🏗️ Architecture avec Communication Inter-Services

## 🔗 Communication Inter-Services

### OpenFeign implémenté

Le service-maintenance communique avec le service-machines via OpenFeign pour valider l'existence des machines.

## 📊 Diagramme de communication

```
┌─────────────────┐
│   Client        │
└────────┬────────┘
         │
         │ POST /api/maintenance/schedules
         │ { machineId: 1 }
         ↓
┌─────────────────────────────────────┐
│  API Gateway (8080)                 │
└────────┬────────────────────────────┘
         │
         │ Route: /api/maintenance/**
         ↓
┌─────────────────────────────────────┐
│  service-maintenance (8083)          │
│  ┌──────────────────────────────┐   │
│  │ MaintenanceController         │   │
│  └───────────┬──────────────────┘   │
│              │                       │
│              ↓                       │
│  ┌──────────────────────────────┐   │
│  │ MaintenanceService           │   │
│  │ scheduleMaintenance()         │   │
│  └───────────┬──────────────────┘   │
│              │                       │
│              ↓                       │
│  ┌──────────────────────────────┐   │
│  │ validateMachineExists()       │   │
│  └───────────┬──────────────────┘   │
│              │                       │
│              ↓                       │
│  ┌──────────────────────────────┐   │
│  │ MachineServiceClient          │   │
│  │ (OpenFeign)                   │   │
│  └───────────┬──────────────────┘   │
└──────────────┼──────────────────────┘
               │
               │ GET /api/machines/{id}
               │ (via Eureka Discovery)
               ↓
┌─────────────────────────────────────┐
│  Eureka Server (8761)                │
│  → Trouve service-machines            │
└───────────┬──────────────────────────┘
            │
            ↓
┌─────────────────────────────────────┐
│  service-machines (8081)             │
│  ┌──────────────────────────────┐   │
│  │ MachineController            │   │
│  │ GET /api/machines/{id}       │   │
│  └───────────┬──────────────────┘   │
│              │                       │
│              ↓                       │
│  ┌──────────────────────────────┐   │
│  │ MachineService               │   │
│  │ getMachine(id)               │   │
│  └───────────┬──────────────────┘   │
│              │                       │
│              ↓                       │
│  Retourne MachineInfoDto ou 404      │
└──────────────────────────────────────┘
```

## 🔄 Flux complet

1. **Client** envoie une requête pour créer un planning de maintenance
2. **API Gateway** route la requête vers service-maintenance
3. **Service-maintenance** reçoit la requête
4. **Validation** : Appel à service-machines via OpenFeign pour vérifier l'existence de la machine
5. **Eureka** découvre l'instance de service-machines
6. **Service-machines** répond avec les informations de la machine
7. **Service-maintenance** crée le planning si la machine existe
8. **Réponse** retournée au client

## ✨ Avantages de cette architecture

1. **Découplage** : Les services restent indépendants
2. **Validation** : Vérification automatique de l'existence des ressources
3. **Service Discovery** : Utilisation d'Eureka pour trouver les services
4. **Gestion d'erreurs** : Gestion appropriée des cas d'erreur
5. **Scalabilité** : Load balancing automatique via Eureka
6. **Observabilité** : Logs pour tracer les appels inter-services

## 📝 Cas d'usage

### Cas 1 : Machine existe
- ✅ Planning créé avec succès
- Log : "Machine 1 validated successfully: Machine-001"

### Cas 2 : Machine n'existe pas
- ❌ Erreur 404 : "Machine not found with ID: 999"
- Planning non créé

### Cas 3 : Service-machines indisponible
- ❌ Erreur 503 : "Unable to validate machine. Service-machines may be unavailable"
- Planning non créé

## 🔍 Monitoring

Pour surveiller les appels Feign :
- Logs dans service-maintenance
- Actuator endpoints (si configuré)
- Eureka Dashboard pour voir les services disponibles

