# Architecture Microservices - Séparation des services

## Structure cible

```
.
├── pom.xml (parent)
├── discoveryservice/          # Eureka Server (port 8761)
├── service-machines/          # Service Machines (port 8081)
│   └── Entities: Machine, Equipment, Sensor, Parameter
├── service-production/        # Service Production (port 8082)
│   └── Entities: Order, Batch, Output, Quality
└── service-maintenance/       # Service Maintenance (port 8083)
    └── Entities: Schedule, Intervention, Part, Downtime
```

## Ports assignés

- **discoveryservice** : 8761
- **service-machines** : 8081
- **service-production** : 8082
- **service-maintenance** : 8083

## Prochaines étapes

1. Créer service-machines
2. Créer service-production
3. Créer service-maintenance
4. Configurer Eureka Client pour chaque service
5. Mettre à jour le parent POM

