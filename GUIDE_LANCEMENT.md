# 🚀 Guide de lancement rapide depuis IntelliJ IDEA

## 📋 Étapes simples

### 1️⃣ Ouvrir le projet dans IntelliJ

1. **Ouvrir IntelliJ IDEA**
2. **File → Open**
3. Sélectionner le dossier racine (celui qui contient `pom.xml` parent)
4. IntelliJ détectera automatiquement la structure Maven multi-modules

### 2️⃣ Synchroniser Maven (si nécessaire)

1. Ouvrir la fenêtre Maven : **View → Tool Windows → Maven**
2. Cliquer sur l'icône **🔄 Reload All Maven Projects**
3. Attendre la synchronisation complète

### 3️⃣ Lancer les services

#### ⚡ Méthode rapide : Clic droit sur les classes main

**Pour Eureka Server :**
1. Ouvrir : `discoveryservice/src/main/java/com/example/discoveryservice/DiscoveryserviceApplication.java`
2. **Clic droit** sur la classe → **Run 'DiscoveryserviceApplication'**
3. ✅ Le serveur démarre sur **http://localhost:8761**

**Pour le microservice :**
1. Ouvrir : `serviceguser/src/main/java/com/example/serviceguser/ServiceguserApplication.java`
2. **Clic droit** sur la classe → **Run 'ServiceguserApplication'**
3. ✅ Le service démarre sur **http://localhost:8081**

#### 🎯 Méthode avec configurations préconfigurées

1. En haut à droite, dans la barre d'outils, sélectionner :
   - **"DiscoveryService"** pour Eureka
   - **"ServiceGUser"** pour le microservice
   - **"All Services"** pour lancer les deux en même temps
2. Cliquer sur **▶️ Run**

### 4️⃣ Ordre de démarrage ⚠️ IMPORTANT

**Toujours démarrer dans cet ordre :**

1. **D'abord** : Eureka Server (DiscoveryService)
   - Attendre le message : `Started DiscoveryserviceApplication`
   - Vérifier : http://localhost:8761

2. **Ensuite** : Microservice (ServiceGUser)
   - Le service s'enregistre automatiquement sur Eureka
   - Vérifier dans Eureka : le service apparaît dans la liste

## ✅ Vérifications

### Dashboard Eureka
- URL : **http://localhost:8761**
- Vous devriez voir le dashboard Eureka
- Après le démarrage du microservice, "SERVICEGUSER" apparaît dans la liste

### Test du microservice
- **Health check** : http://localhost:8081/actuator/health
- **API Machines** : http://localhost:8081/api/machines

## 🔧 Dépannage rapide

### Port déjà utilisé
```powershell
# Vérifier les ports
netstat -ano | findstr :8761
netstat -ano | findstr :8081
```

### Le microservice ne s'enregistre pas
- Vérifier que Eureka est bien démarré
- Vérifier les logs dans la console IntelliJ
- Vérifier `application.properties` du microservice

### Erreurs de compilation
1. **File → Invalidate Caches / Restart**
2. **Build → Rebuild Project**
3. **Maven → Reload Project**

## 💡 Astuces IntelliJ

- **Vue Services** : View → Tool Windows → Services
  - Affiche tous les services Spring Boot en cours d'exécution
  - Permet de les arrêter/démarrer facilement

- **Logs** : Les logs apparaissent dans la console en bas
  - Filtrer par service si plusieurs sont lancés

- **Breakpoints** : Poser des breakpoints pour déboguer
  - F9 pour continuer, F8 pour step over

## 📝 Notes

- Les configurations de run sont sauvegardées dans `.idea/runConfigurations/`
- Vous pouvez modifier les configurations via **Run → Edit Configurations**
- Pour lancer en mode debug, utiliser **🐛 Debug** au lieu de **▶️ Run**

