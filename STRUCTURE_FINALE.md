# 📁 Structure finale du projet

## ✅ Architecture microservices propre

```
.
├── pom.xml                          # Parent POM (modules: discoveryservice, service-machines, service-production, service-maintenance)
│
├── discoveryservice/                 # Eureka Server (Port 8761)
│   ├── pom.xml
│   └── src/
│
├── service-machines/                 # Service Machines (Port 8081)
│   ├── pom.xml
│   └── src/
│       ├── main/
│       │   ├── java/.../servicemachines/
│       │   │   ├── domain/machine/      # Machine, Equipment, Sensor, Parameter
│       │   │   ├── dto/machine/
│       │   │   ├── mapper/machine/
│       │   │   ├── service/machine/
│       │   │   └── controller/
│       │   └── resources/
│       │       ├── application.properties
│       │       └── db/migration/V1__init_machines_schema.sql
│
├── service-production/               # Service Production (Port 8082)
│   ├── pom.xml
│   └── src/
│       ├── main/
│       │   ├── java/.../serviceproduction/
│       │   │   ├── domain/production/   # ProductionOrder, ProductionBatch, ProductionOutput, QualityCheck
│       │   │   ├── dto/production/
│       │   │   ├── mapper/production/
│       │   │   ├── service/production/
│       │   │   └── controller/
│       │   └── resources/
│       │       ├── application.properties
│       │       └── db/migration/V1__init_production_schema.sql
│
└── service-maintenance/              # Service Maintenance (Port 8083)
    ├── pom.xml
    └── src/
        ├── main/
        │   ├── java/.../servicemaintenance/
        │   │   ├── domain/maintenance/   # MaintenanceSchedule, Intervention, Part, DowntimeEvent
        │   │   ├── dto/maintenance/
        │   │   ├── mapper/maintenance/
        │   │   ├── service/maintenance/
        │   │   └── controller/
        │   └── resources/
        │       ├── application.properties
        │       └── db/migration/V1__init_maintenance_schema.sql
```

## ✅ Nettoyage effectué

- ❌ **Supprimé** : `serviceguser/` (ancien service monolithique)
- ❌ **Supprimé** : `serviceguser.zip` (archive inutile)

## 🎯 Services actifs

1. **discoveryservice** (Port 8761) - Eureka Server
2. **service-machines** (Port 8081) - Base: `machines_db`
3. **service-production** (Port 8082) - Base: `production_db`
4. **service-maintenance** (Port 8083) - Base: `maintenance_db`

## 📋 Prochaines étapes

1. **Compiler le projet** : `mvn clean install`
2. **Créer les bases de données MySQL** :
   - `machines_db`
   - `production_db`
   - `maintenance_db`
3. **Lancer les services** :
   - Démarrer `discoveryservice` (Eureka)
   - Démarrer les 3 microservices
4. **Vérifier Eureka** : http://localhost:8761

## ✨ Avantages de cette architecture

- ✅ **Séparation des responsabilités** : Chaque service gère son propre domaine
- ✅ **Bases de données indépendantes** : Chaque service a sa propre DB
- ✅ **Déploiement indépendant** : Chaque service peut être déployé séparément
- ✅ **Scalabilité** : Chaque service peut être mis à l'échelle indépendamment
- ✅ **Maintenance facilitée** : Code organisé et isolé par domaine métier

