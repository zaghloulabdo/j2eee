# Plan de séparation en 3 microservices

## Services à créer

### 1. service-machines (Port 8081)
- **Entités** : Machine, Equipment, Sensor, Parameter
- **Base de données** : machines_db
- **Tables** : machines, equipments, sensors, parameters

### 2. service-production (Port 8082)
- **Entités** : ProductionOrder, ProductionBatch, ProductionOutput, QualityCheck
- **Base de données** : production_db
- **Tables** : production_orders, production_batches, production_outputs, quality_checks

### 3. service-maintenance (Port 8083)
- **Entités** : MaintenanceSchedule, Intervention, Part, DowntimeEvent
- **Base de données** : maintenance_db
- **Tables** : maintenance_schedules, interventions, parts, downtime_events, intervention_parts

## Étapes

1. Créer la structure de base pour chaque service
2. Copier les entités, repositories, services, controllers, DTOs, mappers
3. Créer les migrations Flyway pour chaque base de données
4. Configurer application.properties pour chaque service
5. Mettre à jour le parent POM
6. Tester chaque service indépendamment

## Note importante

Les relations entre Machine et Maintenance (MaintenanceSchedule, DowntimeEvent) devront être gérées via des appels inter-services ou une base de données partagée pour les IDs.

