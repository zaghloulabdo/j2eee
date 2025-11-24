# 🔧 Configuration du Config Server

## ✅ Config Server créé

Le module `configserver` a été ajouté au projet pour centraliser la configuration de tous les microservices.

## 📋 Structure

```
configserver/
├── pom.xml
└── src/
    ├── main/
    │   ├── java/.../configserver/
    │   │   └── ConfigServerApplication.java (@EnableConfigServer)
    │   └── resources/
    │       ├── application.properties
    │       └── config/
    │           ├── service-machines.properties
    │           ├── service-production.properties
    │           └── service-maintenance.properties
    └── test/
```

## 🔧 Configuration

### Config Server (Port 8888)
- **Application name**: `configserver`
- **Port**: 8888
- **Mode**: Native (fichiers locaux dans `classpath:/config`)
- **Eureka Client**: Configuré pour s'enregistrer dans Eureka

### Fichiers de configuration
Les configurations pour chaque service sont stockées dans `configserver/src/main/resources/config/` :
- `service-machines.properties`
- `service-production.properties`
- `service-maintenance.properties`

## 🔄 Prochaines étapes

### 1. Mettre à jour les services pour utiliser Config Server

Pour chaque service (`service-machines`, `service-production`, `service-maintenance`), ajouter dans leur `pom.xml` :

```xml
<dependency>
    <groupId>org.springframework.cloud</groupId>
    <artifactId>spring-cloud-starter-config</artifactId>
</dependency>
```

### 2. Modifier les `application.properties` des services

Remplacer le contenu par :

```properties
spring.application.name=service-machines
spring.config.import=optional:configserver:http://localhost:8888
spring.cloud.config.discovery.enabled=true
spring.cloud.config.discovery.service-id=configserver
eureka.client.service-url.defaultZone=http://localhost:8761/eureka/
```

### 3. Ordre de démarrage

1. **Eureka Server** (discoveryservice) - Port 8761
2. **Config Server** (configserver) - Port 8888
3. **Services métiers** (service-machines, service-production, service-maintenance)

## ✨ Avantages

- ✅ **Configuration centralisée** : Toutes les configs au même endroit
- ✅ **Gestion des environnements** : Dev, Test, Prod
- ✅ **Mise à jour dynamique** : Refresh des configs sans redémarrer
- ✅ **Sécurité** : Configurations sensibles centralisées
- ✅ **Versioning** : Possibilité d'utiliser Git pour versionner les configs

## 📝 Notes

- Le Config Server utilise le mode **native** (fichiers locaux)
- Pour la production, vous pouvez utiliser Git comme backend
- Les services peuvent récupérer leur config via Eureka (service discovery)

