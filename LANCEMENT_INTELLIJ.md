# Guide de lancement depuis IntelliJ IDEA

Ce guide explique comment lancer les services depuis IntelliJ IDEA.

## Méthode 1 : Utiliser les configurations de run préconfigurées

### Étape 1 : Importer le projet
1. Ouvrez IntelliJ IDEA
2. File → Open → Sélectionnez le dossier racine du projet (celui qui contient `pom.xml`)
3. IntelliJ détectera automatiquement la structure Maven multi-modules

### Étape 2 : Lancer les services

#### Option A : Lancer individuellement

1. **Lancer Eureka Server (DiscoveryService) :**
   - Dans la barre d'outils en haut, sélectionnez la configuration "DiscoveryService"
   - Cliquez sur le bouton Run (▶️) ou appuyez sur `Shift + F10`
   - Le serveur Eureka démarre sur le port **8761**
   - Vérifiez : http://localhost:8761

2. **Lancer le microservice (ServiceGUser) :**
   - Sélectionnez la configuration "ServiceGUser"
   - Cliquez sur Run (▶️) ou appuyez sur `Shift + F10`
   - Le service démarre sur le port **8081**
   - Vérifiez : http://localhost:8081/api/machines

#### Option B : Lancer tous les services en une fois

1. Sélectionnez la configuration "All Services"
2. Cliquez sur Run (▶️)
3. Les deux services démarrent automatiquement

## Méthode 2 : Créer manuellement les configurations

Si les configurations ne sont pas disponibles :

### Pour Eureka Server :

1. Clic droit sur `DiscoveryserviceApplication.java`
2. Run 'DiscoveryserviceApplication'
3. IntelliJ créera automatiquement la configuration

### Pour le microservice :

1. Clic droit sur `ServiceguserApplication.java`
2. Run 'ServiceguserApplication'
3. IntelliJ créera automatiquement la configuration

## Ordre de démarrage recommandé

⚠️ **Important** : Toujours démarrer Eureka Server **AVANT** le microservice

1. **D'abord** : Lancer "DiscoveryService" (Eureka Server)
   - Attendre que le message "Started DiscoveryserviceApplication" apparaisse
   - Vérifier http://localhost:8761

2. **Ensuite** : Lancer "ServiceGUser" (Microservice)
   - Le service s'enregistrera automatiquement sur Eureka
   - Vérifier dans le dashboard Eureka que le service apparaît

## Vérification

### Vérifier Eureka Server :
- URL : http://localhost:8761
- Vous devriez voir le dashboard Eureka avec le message "No instances available" (avant le démarrage du microservice)

### Vérifier l'enregistrement du microservice :
- Après le démarrage de ServiceGUser, rafraîchir http://localhost:8761
- Le service "SERVICEGUSER" devrait apparaître dans la liste "Instances currently registered with Eureka"

### Tester le microservice :
- GET http://localhost:8081/api/machines
- GET http://localhost:8081/actuator/health

## Dépannage

### Problème : "Port already in use"
- Vérifiez qu'aucun autre processus n'utilise les ports 8761 ou 8081
- Windows : `netstat -ano | findstr :8761` ou `netstat -ano | findstr :8081`

### Problème : Le microservice ne s'enregistre pas sur Eureka
- Vérifiez que Eureka Server est bien démarré
- Vérifiez la configuration dans `serviceguser/src/main/resources/application.properties`
- Vérifiez les logs du microservice pour les erreurs de connexion

### Problème : Erreurs de compilation
- File → Invalidate Caches / Restart
- Build → Rebuild Project
- Maven → Reload Project

## Configuration Maven

Si IntelliJ ne détecte pas les modules Maven :
1. View → Tool Windows → Maven
2. Cliquez sur l'icône "Reload All Maven Projects" (🔄)
3. Attendez la synchronisation

## Conseils

- Utilisez la vue "Services" dans IntelliJ (View → Tool Windows → Services) pour voir tous les services Spring Boot en cours d'exécution
- Activez les logs dans la console pour voir les messages de démarrage
- Utilisez les breakpoints pour déboguer si nécessaire

