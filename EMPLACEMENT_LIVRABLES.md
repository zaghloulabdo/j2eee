# 📍 Emplacement de Chaque Livrable dans le Projet

## 📦 PHASE V0 - CONCEPTION

### ✅ Livrable 1 : Architecture de l'application

**Fichier principal** :
```
pom.xml
```
**Modules** :
```
discoveryservice/
├── pom.xml
└── src/main/java/com/example/discoveryservice/DiscoveryserviceApplication.java

configserver/
├── pom.xml
└── src/main/java/com/example/configserver/ConfigServerApplication.java

gatewayservice/
├── pom.xml
└── src/main/java/com/example/gatewayservice/GatewayserviceApplication.java

service-machines/
├── pom.xml
└── src/main/java/com/example/servicemachines/ServiceMachinesApplication.java

service-production/
├── pom.xml
└── src/main/java/com/example/serviceproduction/ServiceProductionApplication.java

service-maintenance/
├── pom.xml
└── src/main/java/com/example/servicemaintenance/ServiceMaintenanceApplication.java
```

---

### ✅ Livrable 2 : Diagramme de classes (Entités)

#### Domaine Machines
```
service-machines/src/main/java/com/example/servicemachines/domain/machine/
├── Machine.java
├── Equipment.java
├── Sensor.java
└── Parameter.java
```

#### Domaine Production
```
service-production/src/main/java/com/example/serviceproduction/domain/production/
├── ProductionOrder.java
├── ProductionBatch.java
├── ProductionOutput.java
└── QualityCheck.java
```

#### Domaine Maintenance
```
service-maintenance/src/main/java/com/example/servicemaintenance/domain/maintenance/
├── MaintenanceSchedule.java
├── Intervention.java
├── Part.java
└── DowntimeEvent.java
```

---

## 📦 PHASE V1 - MODÈLE DE DONNÉES

### ✅ Livrable 1 : Repositories

#### Domaine Machines
```
service-machines/src/main/java/com/example/servicemachines/domain/machine/
├── MachineRepository.java
├── EquipmentRepository.java
├── SensorRepository.java
└── ParameterRepository.java
```

#### Domaine Production
```
service-production/src/main/java/com/example/serviceproduction/domain/production/
├── ProductionOrderRepository.java
├── ProductionBatchRepository.java
├── ProductionOutputRepository.java
└── QualityCheckRepository.java
```

#### Domaine Maintenance
```
service-maintenance/src/main/java/com/example/servicemaintenance/domain/maintenance/
├── MaintenanceScheduleRepository.java
├── InterventionRepository.java
├── PartRepository.java
└── DowntimeEventRepository.java
```

---

### ✅ Livrable 2 : Services métiers

#### Domaine Machines
```
service-machines/src/main/java/com/example/servicemachines/service/machine/
├── MachineService.java (interface)
└── MachineServiceImpl.java (implémentation)
```

#### Domaine Production
```
service-production/src/main/java/com/example/serviceproduction/service/production/
├── ProductionService.java (interface)
└── ProductionServiceImpl.java (implémentation)
```

#### Domaine Maintenance
```
service-maintenance/src/main/java/com/example/servicemaintenance/service/maintenance/
├── MaintenanceService.java (interface)
└── MaintenanceServiceImpl.java (implémentation avec Feign)
```

---

### ✅ Livrable 3 : Scripts Flyway

```
service-machines/src/main/resources/db/migration/
└── V1__init_machines_schema.sql

service-production/src/main/resources/db/migration/
└── V1__init_production_schema.sql

service-maintenance/src/main/resources/db/migration/
└── V1__init_maintenance_schema.sql
```

---

## 📦 PHASE V2 - EXPOSITION API

### ✅ Livrable 1 : Controllers

```
service-machines/src/main/java/com/example/servicemachines/controller/
└── MachineController.java

service-production/src/main/java/com/example/serviceproduction/controller/
└── ProductionController.java

service-maintenance/src/main/java/com/example/servicemaintenance/controller/
└── MaintenanceController.java
```

---

### ✅ Livrable 2 : DTOs

#### Domaine Machines
```
service-machines/src/main/java/com/example/servicemachines/dto/machine/
├── MachineReadDto.java
├── MachineCreateUpdateDto.java
├── EquipmentReadDto.java
├── EquipmentCreateUpdateDto.java
├── SensorReadDto.java
├── SensorCreateUpdateDto.java
├── ParameterReadDto.java
└── ParameterCreateUpdateDto.java
```

#### Domaine Production
```
service-production/src/main/java/com/example/serviceproduction/dto/production/
├── ProductionOrderReadDto.java
├── ProductionOrderCreateUpdateDto.java
├── ProductionBatchReadDto.java
├── ProductionBatchCreateUpdateDto.java
├── ProductionOutputReadDto.java
├── ProductionOutputCreateUpdateDto.java
├── QualityCheckReadDto.java
└── QualityCheckCreateUpdateDto.java
```

#### Domaine Maintenance
```
service-maintenance/src/main/java/com/example/servicemaintenance/dto/maintenance/
├── MaintenanceScheduleReadDto.java
├── MaintenanceScheduleCreateUpdateDto.java
├── InterventionReadDto.java
├── InterventionCreateUpdateDto.java
├── PartReadDto.java
├── PartCreateUpdateDto.java
├── DowntimeEventReadDto.java
└── DowntimeEventCreateUpdateDto.java
```

---

### ✅ Livrable 3 : Mappers (MapStruct)

#### Domaine Machines
```
service-machines/src/main/java/com/example/servicemachines/mapper/machine/
├── MachineMapper.java
├── EquipmentMapper.java
├── SensorMapper.java
└── ParameterMapper.java
```

#### Domaine Production
```
service-production/src/main/java/com/example/serviceproduction/mapper/production/
├── ProductionOrderMapper.java
├── ProductionBatchMapper.java
├── ProductionOutputMapper.java
└── QualityCheckMapper.java
```

#### Domaine Maintenance
```
service-maintenance/src/main/java/com/example/servicemaintenance/mapper/maintenance/
├── MaintenanceScheduleMapper.java
├── InterventionMapper.java
├── PartMapper.java
└── DowntimeEventMapper.java
```

**Note** : Les implémentations générées sont dans `target/generated-sources/annotations/`

---

## 📦 PHASE V3 - COMPOSANTS MICROSERVICES

### ✅ Livrable 1 : Service Discovery (Eureka)

**Eureka Server** :
```
discoveryservice/src/main/java/com/example/discoveryservice/
└── DiscoveryserviceApplication.java (@EnableEurekaServer)

discoveryservice/src/main/resources/
└── application.properties (port 8761)
```

**Eureka Clients** :
```
service-machines/src/main/resources/
└── application.properties (eureka.client.service-url.defaultZone)

service-production/src/main/resources/
└── application.properties (eureka.client.service-url.defaultZone)

service-maintenance/src/main/resources/
└── application.properties (eureka.client.service-url.defaultZone)

gatewayservice/src/main/resources/
└── application.properties (eureka.client.service-url.defaultZone)

configserver/src/main/resources/
└── application.properties (eureka.client.service-url.defaultZone)
```

---

### ✅ Livrable 2 : Gateway & Routage

```
gatewayservice/src/main/java/com/example/gatewayservice/
└── GatewayserviceApplication.java

gatewayservice/src/main/resources/
└── application.properties (routes configurées)

configserver/src/main/resources/config/
└── gatewayservice.properties (routes détaillées)
```

---

### ✅ Livrable 3 : Config Server

**Config Server** :
```
configserver/src/main/java/com/example/configserver/
└── ConfigServerApplication.java (@EnableConfigServer)

configserver/src/main/resources/
└── application.properties (port 8888)
```

**Fichiers de configuration** :
```
configserver/src/main/resources/config/
├── service-machines.properties
├── service-production.properties
├── service-maintenance.properties
└── gatewayservice.properties
```

**Configuration clients** :
```
service-machines/src/main/resources/application.properties
└── spring.config.import=optional:configserver:http://localhost:8888

service-production/src/main/resources/application.properties
└── spring.config.import=optional:configserver:http://localhost:8888

service-maintenance/src/main/resources/application.properties
└── spring.config.import=optional:configserver:http://localhost:8888

gatewayservice/src/main/resources/application.properties
└── spring.config.import=optional:configserver:http://localhost:8888
```

---

## 📦 PHASE V4 - COMMUNICATION INTERSERVICES

### ✅ Livrable 1 : Interfaces OpenFeign

```
service-maintenance/src/main/java/com/example/servicemaintenance/feign/
├── MachineServiceClient.java (@FeignClient)
└── MachineInfoDto.java
```

**Activation** :
```
service-maintenance/src/main/java/com/example/servicemaintenance/
└── ServiceMaintenanceApplication.java (@EnableFeignClients)
```

---

### ✅ Livrable 2 : Intégration dans service

```
service-maintenance/src/main/java/com/example/servicemaintenance/service/maintenance/
└── MaintenanceServiceImpl.java
    └── validateMachineExists() (utilise MachineServiceClient)
```

---

### ⚠️ Livrable 3 : Resilience4J

**Status** : Non implémenté

---

## 📊 RÉCAPITULATIF PAR MODULE

### service-machines
```
service-machines/
├── pom.xml
├── src/main/java/com/example/servicemachines/
│   ├── ServiceMachinesApplication.java
│   ├── domain/machine/ (4 entités + 4 repositories)
│   ├── service/machine/ (1 interface + 1 implémentation)
│   ├── controller/ (1 controller)
│   ├── dto/machine/ (8 DTOs)
│   └── mapper/machine/ (4 mappers)
└── src/main/resources/
    ├── application.properties
    └── db/migration/V1__init_machines_schema.sql
```

### service-production
```
service-production/
├── pom.xml
├── src/main/java/com/example/serviceproduction/
│   ├── ServiceProductionApplication.java
│   ├── domain/production/ (4 entités + 4 repositories)
│   ├── service/production/ (1 interface + 1 implémentation)
│   ├── controller/ (1 controller)
│   ├── dto/production/ (8 DTOs)
│   └── mapper/production/ (4 mappers)
└── src/main/resources/
    ├── application.properties
    └── db/migration/V1__init_production_schema.sql
```

### service-maintenance
```
service-maintenance/
├── pom.xml
├── src/main/java/com/example/servicemaintenance/
│   ├── ServiceMaintenanceApplication.java (@EnableFeignClients)
│   ├── domain/maintenance/ (4 entités + 4 repositories)
│   ├── service/maintenance/ (1 interface + 1 implémentation avec Feign)
│   ├── controller/ (1 controller)
│   ├── dto/maintenance/ (8 DTOs)
│   ├── mapper/maintenance/ (4 mappers)
│   └── feign/ (MachineServiceClient + MachineInfoDto)
└── src/main/resources/
    ├── application.properties
    └── db/migration/V1__init_maintenance_schema.sql
```

### discoveryservice
```
discoveryservice/
├── pom.xml
└── src/main/java/com/example/discoveryservice/
    └── DiscoveryserviceApplication.java (@EnableEurekaServer)
```

### configserver
```
configserver/
├── pom.xml
├── src/main/java/com/example/configserver/
│   └── ConfigServerApplication.java (@EnableConfigServer)
└── src/main/resources/
    ├── application.properties
    └── config/
        ├── service-machines.properties
        ├── service-production.properties
        ├── service-maintenance.properties
        └── gatewayservice.properties
```

### gatewayservice
```
gatewayservice/
├── pom.xml
└── src/main/java/com/example/gatewayservice/
    └── GatewayserviceApplication.java
```

---

## 🔍 COMMENT TROUVER UN FICHIER RAPIDEMENT

### Dans IntelliJ IDEA :
1. **Ctrl + Shift + N** (Go to File) → Tapez le nom du fichier
2. **Ctrl + N** (Go to Class) → Tapez le nom de la classe
3. **Double Shift** (Search Everywhere) → Recherche globale

### Exemples de recherche :
- Entité Machine : `Machine.java`
- Repository Machine : `MachineRepository.java`
- Service Machine : `MachineService.java`
- Controller Machine : `MachineController.java`
- DTO Machine : `MachineReadDto.java` ou `MachineCreateUpdateDto.java`
- Mapper Machine : `MachineMapper.java`
- Migration Machines : `V1__init_machines_schema.sql`

---

## 📝 NOTES IMPORTANTES

1. **Tous les fichiers sources** sont dans `src/main/java/`
2. **Tous les fichiers de configuration** sont dans `src/main/resources/`
3. **Les migrations Flyway** sont dans `src/main/resources/db/migration/`
4. **Les classes générées MapStruct** sont dans `target/generated-sources/annotations/`
5. **Les fichiers de config centralisés** sont dans `configserver/src/main/resources/config/`

---

**✅ Utilisez ce document pour localiser rapidement n'importe quel livrable !**

