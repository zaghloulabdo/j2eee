# 🖥️ Commandes Terminal - Lancement des Services

## 📋 Commandes rapides

### Option 1 : Script PowerShell (Recommandé)

```powershell
.\start-services.ps1
```

Ce script lance automatiquement les deux services dans des terminaux séparés.

### Option 2 : Commandes manuelles

#### Terminal 1 - Eureka Server :

```powershell
cd discoveryservice
mvn spring-boot:run
```

**Attendre** : `Started DiscoveryserviceApplication`  
**Vérifier** : http://localhost:8761

#### Terminal 2 - Microservice :

```powershell
cd serviceguser
mvn spring-boot:run
```

**Attendre** : `Started ServiceguserApplication`  
**Vérifier** : http://localhost:8081/api/machines

## 🔧 Commandes utiles

### Compiler le projet complet

```powershell
# À la racine du projet
mvn clean install
```

### Compiler un module spécifique

```powershell
# Pour discoveryservice
cd discoveryservice
mvn clean install

# Pour serviceguser
cd serviceguser
mvn clean install
```

### Vérifier les ports

```powershell
# Vérifier le port 8761 (Eureka)
netstat -ano | findstr :8761

# Vérifier le port 8081 (Microservice)
netstat -ano | findstr :8081
```

### Arrêter un processus sur un port

```powershell
# Trouver le PID
netstat -ano | findstr :8761

# Arrêter (remplacer PID par le numéro trouvé)
taskkill /PID <PID> /F
```

## 🧪 Tests rapides

### Tester Eureka

```powershell
# Avec curl (si installé)
curl http://localhost:8761

# Ou avec Invoke-WebRequest (PowerShell)
Invoke-WebRequest -Uri http://localhost:8761
```

### Tester le microservice

```powershell
# Health check
Invoke-WebRequest -Uri http://localhost:8081/actuator/health

# API Machines
Invoke-WebRequest -Uri http://localhost:8081/api/machines
```

## 📝 Notes importantes

1. **Ordre de démarrage** : Toujours démarrer Eureka **AVANT** le microservice
2. **Attendre** : Laisser Eureka démarrer complètement (15-20 secondes) avant de lancer le microservice
3. **Ports** : Assurez-vous que les ports 8761 et 8081 sont libres
4. **MySQL** : Vérifiez que MySQL est en cours d'exécution pour le microservice

## 🐛 Dépannage

### Erreur "Port already in use"

```powershell
# Trouver et arrêter le processus
netstat -ano | findstr :8761
taskkill /PID <PID> /F
```

### Erreur "Maven not found"

Vérifiez que Maven est dans le PATH :
```powershell
mvn --version
```

Si erreur, ajoutez Maven au PATH ou utilisez le wrapper Maven :
```powershell
# Pour discoveryservice
cd discoveryservice
.\mvnw.cmd spring-boot:run
```

### Erreur de dépendances

```powershell
# Télécharger toutes les dépendances
mvn clean install -U
```

