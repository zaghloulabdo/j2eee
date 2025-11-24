# 📋 Livrables Attendus - Évaluation Projet MES

> **📌 Version Résumée** - Pour une version détaillée, voir les sections ci-dessous

## 🎯 Vue d'ensemble du projet

**Projet** : Système MES (Manufacturing Execution System)  
**Architecture** : Microservices avec Spring Boot  
**Modules** : Machines, Production, Maintenance

---

## 📦 Phase V0 - Conception (Design)

### ✅ Livrable 1 : Architecture de l'application

**Fichiers clés** :
- `pom.xml` (parent) - Structure multi-module Maven
- Architecture en microservices :
  - `discoveryservice` (Eureka Server)
  - `configserver` (Config Server)
  - `gatewayservice` (API Gateway)
  - `service-machines` (Microservice Machines)
  - `service-production` (Microservice Production)
  - `service-maintenance` (Microservice Maintenance)

**Points à présenter** :
- ✅ Structure multi-module Maven
- ✅ Séparation des responsabilités par domaine métier
- ✅ Communication inter-services via Eureka
- ✅ Point d'entrée unique via Gateway

---

### ✅ Livrable 2 : Diagramme de classes

**Entités principales** :

#### Domaine Machines (`service-machines`)
- `Machine` (1) ──< (N) `Equipment`
- `Equipment` (1) ──< (N) `Sensor`
- `Sensor` (1) ──< (N) `Parameter`

#### Domaine Production (`service-production`)
- `ProductionOrder` (1) ──< (N) `ProductionBatch`
- `ProductionBatch` (1) ──< (N) `ProductionOutput`
- `ProductionBatch` (1) ──< (N) `QualityCheck`

#### Domaine Maintenance (`service-maintenance`)
- `MaintenanceSchedule` (1) ──< (N) `Intervention`
- `Intervention` (N) ──< (N) `Part` (Many-to-Many)
- `DowntimeEvent` (référence `machineId`)

**Points à présenter** :
- ✅ Relations JPA (@OneToMany, @ManyToMany)
- ✅ Séparation des domaines par microservice
- ✅ Références inter-services (machineId au lieu de @ManyToOne)

---

## 📦 Phase V1 - Modèle de données et Logique métier

### ✅ Livrable 1 : Entités & Repositories

#### Exemples d'entités

**Fichier** : `service-machines/src/main/java/.../domain/machine/Machine.java`
```java
@Entity
@Table(name = "machines")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Machine {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false, unique = true, length = 50)
    private String code;
    
    @Column(nullable = false, length = 120)
    private String name;
    
    @OneToMany(mappedBy = "machine", cascade = CascadeType.ALL)
    private List<Equipment> equipments = new ArrayList<>();
}
```

**Fichiers similaires** :
- `Equipment.java`, `Sensor.java`, `Parameter.java`
- `ProductionOrder.java`, `ProductionBatch.java`, `ProductionOutput.java`, `QualityCheck.java`
- `MaintenanceSchedule.java`, `Intervention.java`, `Part.java`, `DowntimeEvent.java`

#### Exemples de Repositories

**Fichier** : `service-machines/src/main/java/.../domain/machine/MachineRepository.java`
```java
@Repository
public interface MachineRepository extends JpaRepository<Machine, Long> {
    Optional<Machine> findByCode(String code);
    List<Machine> findByStatus(String status);
}
```

**Fichiers similaires** :
- `EquipmentRepository.java`, `SensorRepository.java`, `ParameterRepository.java`
- `ProductionOrderRepository.java`, `ProductionBatchRepository.java`, etc.
- `MaintenanceScheduleRepository.java`, `InterventionRepository.java`, etc.

**Points à présenter** :
- ✅ 13 entités JPA avec annotations
- ✅ 13 repositories héritant de JpaRepository
- ✅ Méthodes de recherche personnalisées (findBy...)

---

### ✅ Livrable 2 : Services métiers

#### Exemples de Services

**Fichier** : `service-machines/src/main/java/.../service/machine/MachineService.java`
```java
public interface MachineService {
    Machine createMachine(Machine machine);
    Machine getMachineById(Long id);
    List<Machine> getAllMachines();
    Machine updateMachine(Machine machine);
    void deleteMachine(Long id);
}
```

**Fichier** : `service-machines/src/main/java/.../service/machine/MachineServiceImpl.java`
```java
@Service
@Transactional
@RequiredArgsConstructor
public class MachineServiceImpl implements MachineService {
    private final MachineRepository machineRepository;
    
    @Override
    public Machine createMachine(Machine machine) {
        return machineRepository.save(machine);
    }
    
    @Override
    @Transactional(readOnly = true)
    public Machine getMachineById(Long id) {
        return machineRepository.findById(id)
            .orElseThrow(() -> new EntityNotFoundException("Machine not found: " + id));
    }
    // ... autres méthodes
}
```

**Fichiers similaires** :
- `EquipmentService`, `SensorService`, `ParameterService`
- `ProductionOrderService`, `ProductionBatchService`, etc.
- `MaintenanceService` (avec validation Feign)

**Points à présenter** :
- ✅ Interfaces de service pour chaque entité
- ✅ Implémentations avec @Service et @Transactional
- ✅ Gestion des exceptions (EntityNotFoundException)
- ✅ Validation inter-services dans MaintenanceService

---

### ✅ Livrable 3 : Scripts Flyway (schémas)

#### Exemples de migrations

**Fichier** : `service-machines/src/main/resources/db/migration/V1__init_machines_schema.sql`
```sql
CREATE TABLE machines (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    code VARCHAR(50) NOT NULL UNIQUE,
    name VARCHAR(120) NOT NULL,
    status VARCHAR(50),
    location VARCHAR(120)
);

CREATE TABLE equipments (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    code VARCHAR(50) NOT NULL UNIQUE,
    type VARCHAR(80),
    description VARCHAR(120),
    machine_id BIGINT NOT NULL,
    CONSTRAINT fk_equipment_machine FOREIGN KEY (machine_id) REFERENCES machines (id)
);
-- ... autres tables
```

**Fichiers similaires** :
- `service-production/src/main/resources/db/migration/V1__init_production_schema.sql`
- `service-maintenance/src/main/resources/db/migration/V1__init_maintenance_schema.sql`

**Points à présenter** :
- ✅ 3 scripts Flyway (un par microservice)
- ✅ Création de toutes les tables avec contraintes
- ✅ Foreign keys pour relations intra-service
- ✅ Pas de foreign keys inter-services (machineId comme Long)

---

## 📦 Phase V2 - Exposition des API

### ✅ Livrable 1 : Controllers

#### Exemples de Controllers

**Fichier** : `service-machines/src/main/java/.../controller/MachineController.java`
```java
@RestController
@RequestMapping("/api/machines")
@RequiredArgsConstructor
public class MachineController {
    private final MachineService machineService;
    private final MachineMapper machineMapper;
    
    @GetMapping
    public ResponseEntity<List<MachineReadDto>> getAllMachines() {
        List<Machine> machines = machineService.getAllMachines();
        return ResponseEntity.ok(machineMapper.toReadDtoList(machines));
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<MachineReadDto> getMachineById(@PathVariable Long id) {
        Machine machine = machineService.getMachineById(id);
        return ResponseEntity.ok(machineMapper.toReadDto(machine));
    }
    
    @PostMapping
    public ResponseEntity<MachineReadDto> createMachine(
            @Valid @RequestBody MachineCreateUpdateDto dto) {
        Machine machine = machineMapper.toEntity(dto);
        Machine created = machineService.createMachine(machine);
        return new ResponseEntity<>(machineMapper.toReadDto(created), HttpStatus.CREATED);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<MachineReadDto> updateMachine(
            @PathVariable Long id,
            @Valid @RequestBody MachineCreateUpdateDto dto) {
        Machine existing = machineService.getMachineById(id);
        machineMapper.partialUpdate(dto, existing);
        Machine updated = machineService.updateMachine(existing);
        return ResponseEntity.ok(machineMapper.toReadDto(updated));
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMachine(@PathVariable Long id) {
        machineService.deleteMachine(id);
        return ResponseEntity.noContent().build();
    }
}
```

**Fichiers similaires** :
- `EquipmentController.java`, `SensorController.java`, `ParameterController.java`
- `ProductionOrderController.java`, `ProductionBatchController.java`, etc.
- `MaintenanceScheduleController.java`, `InterventionController.java`, etc.

**Points à présenter** :
- ✅ 13 controllers REST avec CRUD complet
- ✅ Utilisation de DTOs (ReadDto et CreateUpdateDto)
- ✅ Validation avec @Valid
- ✅ Codes HTTP appropriés (201, 200, 204, 404)

---

### ✅ Livrable 2 : DTO

#### Exemples de DTOs

**Fichier** : `service-machines/src/main/java/.../dto/machine/MachineReadDto.java`
```java
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class MachineReadDto implements Serializable {
    private Long id;
    private String code;
    private String name;
    private String status;
    private String location;
    private List<EquipmentReadDto> equipments;
}
```

**Fichier** : `service-machines/src/main/java/.../dto/machine/MachineCreateUpdateDto.java`
```java
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class MachineCreateUpdateDto implements Serializable {
    @NotBlank(message = "Le code est obligatoire")
    @Size(max = 50)
    private String code;
    
    @NotBlank(message = "Le nom est obligatoire")
    @Size(max = 120)
    private String name;
    
    @Size(max = 50)
    private String status;
    
    @Size(max = 120)
    private String location;
}
```

**Fichiers similaires** :
- Pour chaque entité : `XxxReadDto.java` et `XxxCreateUpdateDto.java`
- Total : **26 DTOs** (13 ReadDto + 13 CreateUpdateDto)

**Points à présenter** :
- ✅ Séparation ReadDto (sans ID pour création) et CreateUpdateDto
- ✅ Validation avec @NotBlank, @Size, @Email, @Pattern
- ✅ Gestion des relations (List<EquipmentReadDto>, Long machineId)
- ✅ Implémentation de Serializable

---

### ✅ Livrable 3 : Mappers (MapStruct)

#### Exemples de Mappers

**Fichier** : `service-machines/src/main/java/.../mapper/machine/MachineMapper.java`
```java
@Mapper(
    unmappedTargetPolicy = ReportingPolicy.IGNORE,
    componentModel = MappingConstants.ComponentModel.SPRING,
    uses = {EquipmentMapper.class}
)
public interface MachineMapper {
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "equipments", ignore = true)
    Machine toEntity(MachineCreateUpdateDto dto);
    
    MachineReadDto toReadDto(Machine machine);
    
    List<MachineReadDto> toReadDtoList(List<Machine> machines);
    
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "equipments", ignore = true)
    Machine partialUpdate(MachineCreateUpdateDto dto, @MappingTarget Machine machine);
}
```

**Fichiers similaires** :
- `EquipmentMapper.java`, `SensorMapper.java`, `ParameterMapper.java`
- `ProductionOrderMapper.java`, `ProductionBatchMapper.java`, etc.
- `MaintenanceScheduleMapper.java`, `InterventionMapper.java`, etc.

**Points à présenter** :
- ✅ 13 interfaces MapStruct
- ✅ Configuration Spring (@Mapper avec componentModel = SPRING)
- ✅ Méthodes de mapping (toEntity, toReadDto, partialUpdate)
- ✅ Gestion des relations (uses = {EquipmentMapper.class})
- ✅ Classes générées automatiquement à la compilation

---

## 📦 Phase V3 - Mise en place des composants micro-services

### ✅ Livrable 1 : Service Discovery

#### Eureka Server

**Fichier** : `discoveryservice/src/main/java/.../DiscoveryserviceApplication.java`
```java
@SpringBootApplication
@EnableEurekaServer
public class DiscoveryserviceApplication {
    public static void main(String[] args) {
        SpringApplication.run(DiscoveryserviceApplication.class, args);
    }
}
```

**Fichier** : `discoveryservice/src/main/resources/application.properties`
```properties
spring.application.name=discoveryservice
server.port=8761
eureka.client.register-with-eureka=false
eureka.client.fetch-registry=false
eureka.server.enable-self-preservation=false
```

#### Eureka Clients

**Fichier** : `service-machines/src/main/resources/application.properties`
```properties
spring.application.name=service-machines
server.port=8081
eureka.client.service-url.defaultZone=http://localhost:8761/eureka/
```

**Points à présenter** :
- ✅ Eureka Server sur port 8761
- ✅ Tous les microservices enregistrés comme clients
- ✅ Dashboard Eureka accessible : http://localhost:8761
- ✅ Service Discovery automatique

---

### ✅ Livrable 2 : Gateway & routage

#### API Gateway

**Fichier** : `gatewayservice/src/main/resources/application.properties`
```properties
spring.application.name=gatewayservice
server.port=8080

spring.cloud.gateway.routes[0].id=service-machines
spring.cloud.gateway.routes[0].uri=lb://service-machines
spring.cloud.gateway.routes[0].predicates[0]=Path=/api/machines/**

spring.cloud.gateway.routes[1].id=service-production
spring.cloud.gateway.routes[1].uri=lb://service-production
spring.cloud.gateway.routes[1].predicates[0]=Path=/api/production/**

spring.cloud.gateway.routes[2].id=service-maintenance
spring.cloud.gateway.routes[2].uri=lb://service-maintenance
spring.cloud.gateway.routes[2].predicates[0]=Path=/api/maintenance/**
```

**Points à présenter** :
- ✅ Point d'entrée unique sur port 8080
- ✅ Routage dynamique via Eureka (lb://)
- ✅ 3 routes configurées (machines, production, maintenance)
- ✅ Load balancing automatique

---

### ✅ Livrable 3 : Config Server

#### Config Server

**Fichier** : `configserver/src/main/java/.../ConfigServerApplication.java`
```java
@SpringBootApplication
@EnableConfigServer
public class ConfigServerApplication {
    public static void main(String[] args) {
        SpringApplication.run(ConfigServerApplication.class, args);
    }
}
```

**Fichier** : `configserver/src/main/resources/application.properties`
```properties
spring.application.name=configserver
server.port=8888
spring.cloud.config.server.native.search-locations=classpath:/config
spring.profiles.active=native
```

#### Fichiers de configuration

**Fichiers** :
- `configserver/src/main/resources/config/service-machines.properties`
- `configserver/src/main/resources/config/service-production.properties`
- `configserver/src/main/resources/config/service-maintenance.properties`
- `configserver/src/main/resources/config/gatewayservice.properties`

**Exemple** : `service-machines.properties`
```properties
spring.application.name=service-machines
server.port=8081

spring.datasource.url=jdbc:mysql://localhost:3306/machines_db?...
spring.datasource.username=root
spring.datasource.password=Fatiha100

spring.jpa.hibernate.ddl-auto=validate
spring.flyway.enabled=true
```

**Points à présenter** :
- ✅ Config Server sur port 8888
- ✅ Configuration centralisée pour tous les services
- ✅ 4 fichiers de configuration (machines, production, maintenance, gateway)
- ✅ Clients configurés avec `spring.config.import=optional:configserver:http://localhost:8888`

---

## 📦 Phase V4 - Communication interservices et résilience

### ✅ Livrable 1 : Interfaces Open Feign

#### Feign Client

**Fichier** : `service-maintenance/src/main/java/.../feign/MachineServiceClient.java`
```java
@FeignClient(name = "service-machines", path = "/api/machines")
public interface MachineServiceClient {
    @GetMapping("/{id}")
    MachineInfoDto getMachineById(@PathVariable("id") Long id);
}
```

**Fichier** : `service-maintenance/src/main/java/.../feign/MachineInfoDto.java`
```java
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class MachineInfoDto {
    private Long id;
    private String code;
    private String name;
    private String status;
    private String location;
}
```

**Points à présenter** :
- ✅ Interface Feign Client déclarative
- ✅ Utilisation du nom de service Eureka (service-machines)
- ✅ DTO dédié pour la communication inter-services
- ✅ Activation avec @EnableFeignClients

---

### ✅ Livrable 2 : Intégration dans service

#### Utilisation dans MaintenanceService

**Fichier** : `service-maintenance/src/main/java/.../service/maintenance/MaintenanceServiceImpl.java`
```java
@Service
@Transactional
@RequiredArgsConstructor
public class MaintenanceServiceImpl implements MaintenanceService {
    private final MachineServiceClient machineServiceClient;
    
    private void validateMachineExists(Long machineId) {
        try {
            machineServiceClient.getMachineById(machineId);
        } catch (FeignException.NotFound e) {
            throw new EntityNotFoundException("Machine not found: " + machineId);
        } catch (FeignException e) {
            throw new IllegalStateException("Error communicating with service-machines", e);
        }
    }
    
    @Override
    public MaintenanceSchedule createSchedule(MaintenanceSchedule schedule) {
        validateMachineExists(schedule.getMachineId());
        return scheduleRepository.save(schedule);
    }
}
```

**Points à présenter** :
- ✅ Validation de machine avant création de planning
- ✅ Gestion des exceptions Feign
- ✅ Communication transparente via Eureka
- ✅ Test fonctionnel : création planning avec machine existante/inexistante

---

### ⚠️ Livrable 3 : Intégration de Resilience4J

**Status** : ⚠️ Non implémenté (à faire si demandé)

**Ce qui devrait être fait** :
- Ajouter dépendance `spring-cloud-starter-circuitbreaker-resilience4j`
- Configurer Circuit Breaker dans `application.properties`
- Annoter les appels Feign avec `@CircuitBreaker`
- Gérer les fallbacks

**Exemple à implémenter** :
```java
@CircuitBreaker(name = "machine-service", fallbackMethod = "fallbackGetMachine")
public MachineInfoDto getMachineById(Long id) {
    return machineServiceClient.getMachineById(id);
}

private MachineInfoDto fallbackGetMachine(Long id, Exception e) {
    // Retourner une valeur par défaut ou lever une exception
}
```

---

## 📊 Récapitulatif des livrables

| Phase | Livrable | Status | Fichiers clés |
|-------|----------|--------|---------------|
| **V0** | Architecture | ✅ | `pom.xml` (parent), structure modules |
| **V0** | Diagramme classes | ✅ | 13 entités JPA |
| **V1** | Entités & Repositories | ✅ | 13 entités, 13 repositories |
| **V1** | Services métiers | ✅ | 13 interfaces, 13 implémentations |
| **V1** | Scripts Flyway | ✅ | 3 migrations SQL |
| **V2** | Controllers | ✅ | 13 controllers REST |
| **V2** | DTO | ✅ | 26 DTOs (13 Read + 13 CreateUpdate) |
| **V2** | Mappers | ✅ | 13 interfaces MapStruct |
| **V3** | Service Discovery | ✅ | Eureka Server + Clients |
| **V3** | Gateway & routage | ✅ | Spring Cloud Gateway |
| **V3** | Config Server | ✅ | Config Server + 4 fichiers config |
| **V4** | Interfaces OpenFeign | ✅ | MachineServiceClient |
| **V4** | Intégration service | ✅ | Validation dans MaintenanceService |
| **V4** | Resilience4J | ⚠️ | Non implémenté |

---

## 🎯 Points clés pour la présentation

1. **Architecture** : Multi-module Maven, 6 modules (Discovery, Config, Gateway, 3 Services)
2. **Séparation** : 3 domaines métier indépendants avec leurs propres bases de données
3. **Communication** : Eureka pour discovery, Feign pour inter-services, Gateway pour routage
4. **Configuration** : Centralisée via Config Server
5. **Validation** : DTOs avec validation, validation inter-services via Feign
6. **Migration** : Flyway pour versioning du schéma

---

## 📝 Commandes utiles pour la démo

```bash
# Compiler le projet
mvn clean install -DskipTests

# Démarrer les services (dans l'ordre)
1. Eureka Server (port 8761)
2. Config Server (port 8888)
3. Gateway (port 8080)
4. service-machines (port 8081)
5. service-production (port 8082)
6. service-maintenance (port 8083)

# Vérifier Eureka
http://localhost:8761

# Tester via Gateway
POST http://localhost:8080/api/machines
GET http://localhost:8080/api/machines
```

---

**Bonne chance pour votre évaluation ! 🚀**

