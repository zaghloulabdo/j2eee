# 🔗 Communication Inter-Services avec OpenFeign

## ✅ OpenFeign configuré

Le service-maintenance utilise maintenant OpenFeign pour communiquer avec le service-machines.

## 📋 Fonctionnalité implémentée

### Validation de l'existence des machines

Avant de créer ou mettre à jour un planning de maintenance ou un événement d'arrêt, le service-maintenance vérifie que la machine existe dans le service-machines.

**Endpoints concernés :**
- `POST /api/maintenance/schedules` - Création d'un planning
- `PUT /api/maintenance/schedules/{id}` - Mise à jour d'un planning
- `POST /api/maintenance/downtime` - Déclaration d'un arrêt
- `PUT /api/maintenance/downtime/{id}` - Mise à jour d'un arrêt

## 🔧 Configuration

### 1. Dépendance ajoutée

Dans `service-maintenance/pom.xml` :
```xml
<dependency>
    <groupId>org.springframework.cloud</groupId>
    <artifactId>spring-cloud-starter-openfeign</artifactId>
</dependency>
```

### 2. Activation de Feign

Dans `ServiceMaintenanceApplication.java` :
```java
@EnableFeignClients
```

### 3. Feign Client créé

**Fichier** : `service-maintenance/src/main/java/.../feign/MachineServiceClient.java`

```java
@FeignClient(name = "service-machines", path = "/api/machines")
public interface MachineServiceClient {
    @GetMapping("/{id}")
    ResponseEntity<MachineInfoDto> getMachineById(@PathVariable Long id);
}
```

### 4. DTO pour la réponse

**Fichier** : `service-maintenance/src/main/java/.../feign/MachineInfoDto.java`

DTO pour recevoir les informations de machine depuis service-machines.

### 5. Validation dans le service

La méthode `validateMachineExists()` dans `MaintenanceServiceImpl` :
- Appelle le service-machines via OpenFeign
- Vérifie que la machine existe
- Lance une exception si la machine n'existe pas ou si le service est indisponible

## 🔄 Flux de communication

```
Client
  ↓
POST /api/maintenance/schedules
  ↓
MaintenanceController
  ↓
MaintenanceService.scheduleMaintenance()
  ↓
validateMachineExists() → MachineServiceClient (OpenFeign)
  ↓
Eureka Discovery → service-machines
  ↓
GET /api/machines/{id}
  ↓
Réponse (MachineInfoDto ou erreur)
  ↓
Si OK → Création du planning
Si KO → Exception (404 ou 503)
```

## ✨ Avantages

1. **Validation automatique** : Vérifie l'existence des machines avant création
2. **Découverte de service** : Utilise Eureka pour trouver service-machines
3. **Gestion d'erreurs** : Gère les cas où le service est indisponible
4. **Découplage** : Les services restent indépendants
5. **Logging** : Logs pour le débogage

## 🧪 Test

### Créer un planning avec une machine existante

```bash
POST http://localhost:8080/api/maintenance/schedules
{
  "plannedAt": "2025-12-01T10:00:00",
  "type": "PREVENTIVE",
  "description": "Maintenance préventive",
  "machineId": 1
}
```

**Résultat attendu** : Planning créé si la machine existe

### Créer un planning avec une machine inexistante

```bash
POST http://localhost:8080/api/maintenance/schedules
{
  "plannedAt": "2025-12-01T10:00:00",
  "type": "PREVENTIVE",
  "description": "Maintenance préventive",
  "machineId": 999
}
```

**Résultat attendu** : Erreur 404 "Machine not found with ID: 999"

## 📝 Notes

- Le Feign Client utilise le nom de service Eureka (`service-machines`)
- La découverte se fait automatiquement via Eureka
- Les erreurs sont gérées avec des exceptions appropriées
- Le logging permet de tracer les appels inter-services

## 🔍 Vérification

Pour vérifier que Feign fonctionne :
1. Démarrer Eureka Server
2. Démarrer service-machines
3. Démarrer service-maintenance
4. Vérifier dans les logs de service-maintenance les appels à service-machines
5. Tester la création d'un planning

