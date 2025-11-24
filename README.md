# Architecture Microservices - MES Project

Ce projet contient une architecture microservices pour un système MES (Manufacturing Execution System).

## Structure du projet

```
.
├── pom.xml                          # Parent POM (Maven multi-modules)
├── discoveryservice/                 # Service Registry (Eureka Server)
│   ├── pom.xml
│   └── src/
└── serviceguser/                     # Microservice MES (Machines, Production, Maintenance)
    ├── pom.xml
    └── src/
```

## Modules

### 1. discoveryservice (Port 8761)
Service Registry utilisant Netflix Eureka Server pour la découverte de services.

**Configuration :**
- Port : 8761
- URL Dashboard : http://localhost:8761

### 2. serviceguser (Port 8081)
Microservice principal pour la gestion MES :
- **Domaine Machine** : Machines, Equipment, Sensors, Parameters
- **Domaine Production** : Orders, Batches, Outputs, Quality Checks
- **Domaine Maintenance** : Schedules, Interventions, Parts, Downtime Events

**Configuration :**
- Port : 8081
- Base de données : MySQL (rdv_appdb)
- Eureka Client : Enregistré sur http://localhost:8761/eureka/

## Démarrage

### Prérequis
- Java 17
- Maven 3.6+
- MySQL 8.0+

### Étapes

1. **Démarrer le serveur Eureka :**
   ```bash
   cd discoveryservice
   mvn spring-boot:run
   ```
   Accéder à http://localhost:8761 pour voir le dashboard Eureka

2. **Démarrer le microservice MES :**
   ```bash
   cd serviceguser
   mvn spring-boot:run
   ```

3. **Vérifier l'enregistrement :**
   - Le service `serviceguser` devrait apparaître dans le dashboard Eureka
   - URL : http://localhost:8761

## Compilation globale

Pour compiler tous les modules :
```bash
mvn clean install
```

## Technologies utilisées

- Spring Boot 3.4.0
- Spring Cloud 2023.0.0
- Netflix Eureka (Service Discovery)
- Spring Data JPA
- MySQL
- Flyway (Migrations)
- MapStruct (Mapping DTOs)
- Lombok

