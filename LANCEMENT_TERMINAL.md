# 🚀 Lancement depuis le terminal

## Prérequis
- Maven installé et configuré dans le PATH
- MySQL en cours d'exécution
- Java 17+ installé

## Ordre de lancement

⚠️ **IMPORTANT** : Toujours démarrer Eureka Server **AVANT** le microservice

### 1️⃣ Lancer Eureka Server (DiscoveryService)

Ouvrir un **premier terminal** :

```bash
cd discoveryservice
mvn spring-boot:run
```

**OU** si vous êtes à la racine du projet :

```bash
cd discoveryservice
mvn spring-boot:run
```

**Attendre** le message : `Started DiscoveryserviceApplication`

**Vérifier** : http://localhost:8761

### 2️⃣ Lancer le microservice (ServiceGUser)

Ouvrir un **second terminal** (nouvelle fenêtre) :

```bash
cd serviceguser
mvn spring-boot:run
```

**OU** si vous êtes à la racine du projet :

```bash
cd serviceguser
mvn spring-boot:run
```

**Attendre** le message : `Started ServiceguserApplication`

**Vérifier** : 
- Dashboard Eureka : http://localhost:8761 (le service devrait apparaître)
- API : http://localhost:8081/api/machines

## Commandes complètes depuis la racine

### Terminal 1 - Eureka Server :
```bash
cd "C:\Users\zaghl\OneDrive\Bureau\Nouveau dossier (5)\discoveryservice"
mvn spring-boot:run
```

### Terminal 2 - Microservice :
```bash
cd "C:\Users\zaghl\OneDrive\Bureau\Nouveau dossier (5)\serviceguser"
mvn spring-boot:run
```

## Compiler d'abord (si nécessaire)

Si vous avez modifié le code, compilez d'abord :

```bash
# À la racine du projet
mvn clean install
```

Puis lancez les services comme indiqué ci-dessus.

## Arrêter les services

Dans chaque terminal, appuyer sur :
- `Ctrl + C` pour arrêter le service

## Vérification rapide

### Vérifier que les ports sont libres :
```powershell
netstat -ano | findstr :8761
netstat -ano | findstr :8081
```

### Tester les services :

**Eureka Dashboard :**
```bash
curl http://localhost:8761
```

**Microservice Health :**
```bash
curl http://localhost:8081/actuator/health
```

**API Machines :**
```bash
curl http://localhost:8081/api/machines
```

## Script PowerShell pour lancer les deux services

Créer un fichier `start-services.ps1` :

```powershell
# Terminal 1 - Eureka
Start-Process powershell -ArgumentList "-NoExit", "-Command", "cd 'C:\Users\zaghl\OneDrive\Bureau\Nouveau dossier (5)\discoveryservice'; mvn spring-boot:run"

# Attendre 10 secondes
Start-Sleep -Seconds 10

# Terminal 2 - Microservice
Start-Process powershell -ArgumentList "-NoExit", "-Command", "cd 'C:\Users\zaghl\OneDrive\Bureau\Nouveau dossier (5)\serviceguser'; mvn spring-boot:run"
```

Exécuter :
```powershell
.\start-services.ps1
```

