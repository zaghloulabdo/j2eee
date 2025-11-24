# 🚀 Lancer depuis le terminal

## ⚡ Méthode rapide avec Maven Wrapper

Les projets Spring Boot incluent un wrapper Maven (`mvnw.cmd`) qui fonctionne sans installation de Maven.

### 1️⃣ Lancer Eureka Server

**Ouvrir un terminal PowerShell** et exécuter :

```powershell
cd discoveryservice
.\mvnw.cmd spring-boot:run
```

**OU** depuis la racine :

```powershell
cd "C:\Users\zaghl\OneDrive\Bureau\Nouveau dossier (5)\discoveryservice"
.\mvnw.cmd spring-boot:run
```

**Attendre** : `Started DiscoveryserviceApplication`  
**Vérifier** : http://localhost:8761

### 2️⃣ Lancer le microservice

**Ouvrir un NOUVEAU terminal PowerShell** et exécuter :

```powershell
cd serviceguser
.\mvnw.cmd spring-boot:run
```

**OU** depuis la racine :

```powershell
cd "C:\Users\zaghl\OneDrive\Bureau\Nouveau dossier (5)\serviceguser"
.\mvnw.cmd spring-boot:run
```

**Attendre** : `Started ServiceguserApplication`  
**Vérifier** : 
- Dashboard Eureka : http://localhost:8761
- API : http://localhost:8081/api/machines

## 📝 Commandes complètes

### Terminal 1 - Eureka :
```powershell
cd "C:\Users\zaghl\OneDrive\Bureau\Nouveau dossier (5)\discoveryservice"
.\mvnw.cmd spring-boot:run
```

### Terminal 2 - Microservice :
```powershell
cd "C:\Users\zaghl\OneDrive\Bureau\Nouveau dossier (5)\serviceguser"
.\mvnw.cmd spring-boot:run
```

## 🎯 Script PowerShell automatique

J'ai créé un script `start-services.ps1` que vous pouvez exécuter :

```powershell
.\start-services.ps1
```

Ce script lance automatiquement les deux services dans des terminaux séparés.

## ⚠️ Important

1. **Ordre** : Toujours démarrer Eureka **AVANT** le microservice
2. **Attendre** : Laisser Eureka démarrer (15-20 secondes) avant de lancer le microservice
3. **MySQL** : Vérifiez que MySQL est en cours d'exécution

## 🛑 Arrêter les services

Dans chaque terminal, appuyer sur : **`Ctrl + C`**

## 🔍 Vérification

### Vérifier que les services sont lancés :

```powershell
# Vérifier le port 8761 (Eureka)
netstat -ano | findstr :8761

# Vérifier le port 8081 (Microservice)
netstat -ano | findstr :8081
```

### Tester les services :

```powershell
# Eureka Dashboard
Invoke-WebRequest -Uri http://localhost:8761

# Microservice Health
Invoke-WebRequest -Uri http://localhost:8081/actuator/health

# API Machines
Invoke-WebRequest -Uri http://localhost:8081/api/machines
```

