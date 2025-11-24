# 📋 Guide de Migration - Séparation en 3 Microservices

## ✅ Ce qui a été créé

### Structure de base créée pour les 3 services :
- ✅ `service-machines/pom.xml` - Port 8081, DB: machines_db
- ✅ `service-production/pom.xml` - Port 8082, DB: production_db  
- ✅ `service-maintenance/pom.xml` - Port 8083, DB: maintenance_db
- ✅ Classes principales (`*Application.java`)
- ✅ `application.properties` configurés avec Eureka Client
- ✅ Parent POM mis à jour avec les 3 nouveaux modules

## 📝 Ce qui reste à faire

### Pour service-machines :

1. **Entités** (à copier depuis serviceguser) :
   - ✅ Machine.java (créé, sans relations maintenance)
   - ⏳ Equipment.java
   - ⏳ Sensor.java
   - ⏳ Parameter.java

2. **Repositories** :
   - ⏳ MachineRepository.java
   - ⏳ EquipmentRepository.java
   - ⏳ SensorRepository.java
   - ⏳ ParameterRepository.java

3. **DTOs** :
   - ⏳ Tous les DTOs du package `dto/machine/`

4. **Mappers** :
   - ⏳ Tous les mappers du package `mapper/machine/`

5. **Services** :
   - ⏳ MachineService.java et MachineServiceImpl.java
   - ⏳ EquipmentService.java et EquipmentServiceImpl.java
   - ⏳ SensorService.java et SensorServiceImpl.java
   - ⏳ ParameterService.java et ParameterServiceImpl.java

6. **Controllers** :
   - ⏳ MachineController.java (adapter pour ne gérer que machines)

7. **Migrations Flyway** :
   - ⏳ Créer V1__init_machines_schema.sql (tables: machines, equipments, sensors, parameters)

### Pour service-production :

1. **Entités** :
   - ⏳ ProductionOrder.java
   - ⏳ ProductionBatch.java
   - ⏳ ProductionOutput.java
   - ⏳ QualityCheck.java

2. **Repositories, DTOs, Mappers, Services, Controllers** pour production

3. **Migrations** : V1__init_production_schema.sql

### Pour service-maintenance :

1. **Entités** :
   - ⏳ MaintenanceSchedule.java (sans relation Machine, utiliser machineId)
   - ⏳ Intervention.java
   - ⏳ Part.java
   - ⏳ DowntimeEvent.java (sans relation Machine, utiliser machineId)

2. **Repositories, DTOs, Mappers, Services, Controllers** pour maintenance

3. **Migrations** : V1__init_maintenance_schema.sql

## 🔧 Modifications importantes

### Relations inter-services :

Les relations JPA entre services doivent être supprimées et remplacées par des IDs :

- **Machine** → Supprimer `maintenanceSchedules` et `downtimeEvents`
- **MaintenanceSchedule** → Remplacer `Machine machine` par `Long machineId`
- **DowntimeEvent** → Remplacer `Machine machine` par `Long machineId`

Les appels entre services se feront via :
- Feign Client (à ajouter plus tard)
- Ou appels REST directs via le nom de service Eureka

## 🚀 Prochaines étapes

1. Copier les fichiers restants pour chaque service
2. Adapter les entités pour supprimer les relations inter-services
3. Créer les migrations Flyway pour chaque base de données
4. Tester chaque service indépendamment

