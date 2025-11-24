# 🌐 Configuration du API Gateway

## ✅ Gateway Service créé

Le module `gatewayservice` a été ajouté au projet pour servir de point d'entrée unique (API Gateway) pour tous les microservices.

## 📋 Structure

```
gatewayservice/
├── pom.xml
└── src/
    ├── main/
    │   ├── java/.../gatewayservice/
    │   │   └── GatewayServiceApplication.java
    │   └── resources/
    │       └── application.properties
    └── test/
```

## 🔧 Configuration

### Gateway Service (Port 8080)
- **Application name**: `gatewayservice`
- **Port**: 8080
- **Technologie**: Spring Cloud Gateway (WebFlux)
- **Routes configurées** : Vers les 3 services métiers via Eureka

### Routes configurées

Le Gateway route les requêtes vers les services suivants :

1. **Service Machines**
   - Route : `/api/machines/**`
   - Service : `lb://service-machines` (load balanced via Eureka)

2. **Service Production**
   - Route : `/api/production/**`
   - Service : `lb://service-production` (load balanced via Eureka)

3. **Service Maintenance**
   - Route : `/api/maintenance/**`
   - Service : `lb://service-maintenance` (load balanced via Eureka)

## 🔄 Flux de requêtes

```
Client
  ↓
API Gateway (Port 8080)
  ↓
Eureka Discovery
  ↓
Services métiers (8081, 8082, 8083)
```

## 📝 Exemples d'URLs

### Via Gateway (Port 8080)
- `http://localhost:8080/api/machines` → Service Machines
- `http://localhost:8080/api/production/orders` → Service Production
- `http://localhost:8080/api/maintenance/schedules` → Service Maintenance

### Directement (sans Gateway)
- `http://localhost:8081/api/machines` → Service Machines
- `http://localhost:8082/api/production/orders` → Service Production
- `http://localhost:8083/api/maintenance/schedules` → Service Maintenance

## 🚀 Ordre de démarrage

1. **Eureka Server** (`discoveryservice`) - Port 8761
2. **Config Server** (`configserver`) - Port 8888
3. **API Gateway** (`gatewayservice`) - Port 8080
4. **Services métiers** :
   - `service-machines` (Port 8081)
   - `service-production` (Port 8082)
   - `service-maintenance` (Port 8083)

## ✨ Avantages

- ✅ **Point d'entrée unique** : Un seul port (8080) pour tous les services
- ✅ **Load Balancing** : Distribution automatique via Eureka
- ✅ **Routing intelligent** : Routage basé sur les chemins
- ✅ **Cross-cutting concerns** : CORS, authentification, rate limiting (à ajouter)
- ✅ **Monitoring centralisé** : Toutes les requêtes passent par le Gateway

## 🔍 Vérification

- **Gateway Actuator** : http://localhost:8080/actuator/gateway/routes
- **Gateway Health** : http://localhost:8080/actuator/health
- **Eureka Dashboard** : http://localhost:8761

## 📝 Notes

- Le Gateway utilise **Spring Cloud Gateway** (basé sur WebFlux, non bloquant)
- Les routes utilisent `lb://` (load balancer) pour découvrir les services via Eureka
- La configuration des routes est dans Config Server : `configserver/src/main/resources/config/gatewayservice.properties`

