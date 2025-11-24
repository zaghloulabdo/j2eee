# 🏗️ Architecture Microservices Finale

## 📦 Services créés

### 1. **discoveryservice** (Port 8761)
- **Rôle** : Eureka Server - Service Registry
- **Fonction** : Découverte et enregistrement des services

### 2. **configserver** (Port 8888)
- **Rôle** : Spring Cloud Config Server
- **Fonction** : Configuration centralisée pour tous les microservices
- **Mode** : Native (fichiers locaux dans `classpath:/config`)

### 3. **service-machines** (Port 8081)
- **Rôle** : Gestion des machines, équipements, capteurs, paramètres
- **Base de données** : `machines_db`
- **Config** : Récupérée depuis Config Server

### 4. **service-production** (Port 8082)
- **Rôle** : Gestion de la production (commandes, lots, sorties, qualité)
- **Base de données** : `production_db`
- **Config** : Récupérée depuis Config Server

### 5. **service-maintenance** (Port 8083)
- **Rôle** : Gestion de la maintenance (plannings, interventions, pièces, arrêts)
- **Base de données** : `maintenance_db`
- **Config** : Récupérée depuis Config Server

## 🔄 Flux de démarrage

```
1. Eureka Server (discoveryservice) → Port 8761
   ↓
2. Config Server (configserver) → Port 8888
   ↓ (s'enregistre dans Eureka)
3. Services métiers (service-machines, service-production, service-maintenance)
   ↓ (récupèrent leur config depuis Config Server)
   ↓ (s'enregistrent dans Eureka)
```

## 📋 Configuration

### Config Server
- **Fichiers de config** : `configserver/src/main/resources/config/`
  - `service-machines.properties`
  - `service-production.properties`
  - `service-maintenance.properties`

### Services
- **application.properties** : Configuration minimale
  - Nom de l'application
  - Référence au Config Server
  - Référence à Eureka

## ✨ Avantages de cette architecture

1. **Configuration centralisée** : Toutes les configs dans Config Server
2. **Service Discovery** : Eureka pour la découverte automatique
3. **Séparation des responsabilités** : Chaque service gère son domaine
4. **Bases de données indépendantes** : Chaque service a sa propre DB
5. **Scalabilité** : Chaque service peut être mis à l'échelle indépendamment
6. **Maintenance facilitée** : Code organisé et isolé

## 🚀 Ordre de lancement

1. **Eureka Server** : `discoveryservice` (Port 8761)
2. **Config Server** : `configserver` (Port 8888)
3. **Services métiers** :
   - `service-machines` (Port 8081)
   - `service-production` (Port 8082)
   - `service-maintenance` (Port 8083)

## 🔍 Vérification

- **Eureka Dashboard** : http://localhost:8761
- **Config Server** : http://localhost:8888
- **Service Machines** : http://localhost:8081
- **Service Production** : http://localhost:8082
- **Service Maintenance** : http://localhost:8083

## 📝 Notes importantes

- Le Config Server utilise le mode **native** (fichiers locaux)
- Les services utilisent `optional:configserver` pour pouvoir démarrer même si Config Server n'est pas disponible
- Tous les services sont configurés comme clients Eureka
- Les configurations sensibles (mots de passe DB) sont dans Config Server

