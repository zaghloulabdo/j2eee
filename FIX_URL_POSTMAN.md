# 🔧 Correction de l'URL dans Postman

## ❌ Problème

Vous obtenez une erreur 404 avec le path `/api/machines%0A`

Le `%0A` est un **caractère de nouvelle ligne encodé** dans l'URL.

## ✅ Solution

### Étape 1 : Supprimer l'URL actuelle

Dans Postman :
1. Sélectionnez le champ URL
2. Supprimez tout le contenu (Ctrl+A puis Delete)

### Étape 2 : Retaper l'URL manuellement

**URL correcte** :
```
http://localhost:8080/api/machines
```

**Important** :
- ✅ Pas d'espaces avant ou après
- ✅ Pas de retour à la ligne
- ✅ Commence par `http://`
- ✅ Port `8080` (Gateway)
- ✅ Chemin `/api/machines`

### Étape 3 : Vérifier la méthode HTTP

- **GET** pour lister les machines
- **POST** pour créer une machine

### Étape 4 : Tester

1. Cliquez sur **Send**
2. Vous devriez recevoir une réponse (même si la liste est vide)

## 📋 URLs correctes pour tous les endpoints

### Machines
- `GET http://localhost:8080/api/machines` - Lister
- `GET http://localhost:8080/api/machines/{id}` - Détails
- `POST http://localhost:8080/api/machines` - Créer
- `PUT http://localhost:8080/api/machines/{id}` - Modifier
- `DELETE http://localhost:8080/api/machines/{id}` - Supprimer

### Production
- `GET http://localhost:8080/api/production/orders` - Lister commandes
- `POST http://localhost:8080/api/production/orders` - Créer commande
- `GET http://localhost:8080/api/production/orders/{id}/batches` - Lister lots

### Maintenance
- `GET http://localhost:8080/api/maintenance/schedules` - Lister plannings
- `POST http://localhost:8080/api/maintenance/schedules` - Créer planning
- `GET http://localhost:8080/api/maintenance/parts` - Lister pièces
- `POST http://localhost:8080/api/maintenance/downtime` - Déclarer arrêt

## 🔍 Si ça ne fonctionne toujours pas

1. **Vérifier que le Gateway est démarré** :
   - http://localhost:8080/actuator/health

2. **Vérifier que service-machines est démarré** :
   - http://localhost:8081/actuator/health

3. **Vérifier Eureka** :
   - http://localhost:8761
   - SERVICE-MACHINES doit être dans la liste

4. **Tester directement** (sans Gateway) :
   - http://localhost:8081/api/machines
   - Si ça fonctionne, le problème est dans le Gateway

