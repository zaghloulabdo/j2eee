# 🏗️ Architecture Microservices Complète

## 📦 Tous les services

### 1. **discoveryservice** (Port 8761)
- **Rôle** : Eureka Server - Service Registry
- **Fonction** : Découverte et enregistrement des services

### 2. **configserver** (Port 8888)
- **Rôle** : Spring Cloud Config Server
- **Fonction** : Configuration centralisée pour tous les microservices

### 3. **gatewayservice** (Port 8080)
- **Rôle** : API Gateway - Point d'entrée unique
- **Fonction** : Routage, load balancing, point d'entrée unique

### 4. **service-machines** (Port 8081)
- **Rôle** : Gestion des machines, équipements, capteurs, paramètres
- **Base de données** : `machines_db`

### 5. **service-production** (Port 8082)
- **Rôle** : Gestion de la production (commandes, lots, sorties, qualité)
- **Base de données** : `production_db`

### 6. **service-maintenance** (Port 8083)
- **Rôle** : Gestion de la maintenance (plannings, interventions, pièces, arrêts)
- **Base de données** : `maintenance_db`

## 🔄 Flux complet

```
Client
  ↓
API Gateway (8080) ← Point d'entrée unique
  ↓
Eureka Server (8761) ← Service Discovery
  ↓
Config Server (8888) ← Configuration centralisée
  ↓
Services métiers (8081, 8082, 8083) ← Logique métier
```

## 🚀 Ordre de démarrage recommandé

1. **Eureka Server** (`discoveryservice`) - Port 8761
2. **Config Server** (`configserver`) - Port 8888
3. **API Gateway** (`gatewayservice`) - Port 8080
4. **Services métiers** (dans n'importe quel ordre) :
   - `service-machines` (Port 8081)
   - `service-production` (Port 8082)
   - `service-maintenance` (Port 8083)

## 🌐 Accès aux services

### Via API Gateway (recommandé)
- **Machines** : http://localhost:8080/api/machines
- **Production** : http://localhost:8080/api/production/orders
- **Maintenance** : http://localhost:8080/api/maintenance/schedules

### Directement (pour tests)
- **Machines** : http://localhost:8081/api/machines
- **Production** : http://localhost:8082/api/production/orders
- **Maintenance** : http://localhost:8083/api/maintenance/schedules

## 📋 Configuration

### Config Server
Toutes les configurations sont dans `configserver/src/main/resources/config/` :
- `gatewayservice.properties`
- `service-machines.properties`
- `service-production.properties`
- `service-maintenance.properties`

### Services
Chaque service a un `application.properties` minimal qui :
- Définit le nom de l'application
- Pointe vers Config Server
- Pointe vers Eureka

## ✨ Avantages de cette architecture

1. **Service Discovery** : Eureka pour la découverte automatique
2. **Configuration centralisée** : Config Server pour toutes les configs
3. **Point d'entrée unique** : API Gateway pour unifier l'accès
4. **Load Balancing** : Distribution automatique via Eureka
5. **Séparation des responsabilités** : Chaque service gère son domaine
6. **Bases de données indépendantes** : Chaque service a sa propre DB
7. **Scalabilité** : Chaque service peut être mis à l'échelle indépendamment

## 🔍 Monitoring

- **Eureka Dashboard** : http://localhost:8761
- **Config Server** : http://localhost:8888
- **Gateway Routes** : http://localhost:8080/actuator/gateway/routes
- **Gateway Health** : http://localhost:8080/actuator/health

## 📝 Notes importantes

- Le Gateway utilise **Spring Cloud Gateway** (WebFlux, non bloquant)
- Tous les services sont configurés comme clients Eureka
- Les configurations sensibles sont dans Config Server
- Le Gateway route automatiquement vers les services via Eureka

