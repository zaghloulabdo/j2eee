# 🔧 Dépannage - Erreur 404

## ❌ Problème identifié

Vous obtenez une erreur 404 avec le path `/api/machines%0A` (le `%0A` est un caractère de nouvelle ligne encodé).

## ✅ Solutions

### Solution 1 : Vérifier l'URL dans Postman

**❌ Mauvaise URL** :
```
http://localhost:8080/api/machines
%0A
```

**✅ Bonne URL** :
```
http://localhost:8080/api/machines
```

**Action** :
1. Dans Postman, supprimez l'URL actuelle
2. Retapez-la manuellement : `http://localhost:8080/api/machines`
3. Vérifiez qu'il n'y a pas d'espaces ou de retours à la ligne

### Solution 2 : Vérifier que les services sont démarrés

**Checklist** :
- [ ] Eureka Server (port 8761) est démarré
- [ ] Config Server (port 8888) est démarré
- [ ] Gateway (port 8080) est démarré
- [ ] service-machines (port 8081) est démarré

**Vérification Eureka** : http://localhost:8761
- Vous devez voir `SERVICE-MACHINES` dans la liste avec statut "UP"

### Solution 3 : Vérifier les routes du Gateway

**URL** : http://localhost:8080/actuator/gateway/routes

Vous devez voir une route pour `/api/machines/**` qui pointe vers `lb://service-machines`

### Solution 4 : Tester directement le service (sans Gateway)

**URL** : http://localhost:8081/api/machines

Si ça fonctionne directement mais pas via Gateway, le problème est dans la configuration du Gateway.

### Solution 5 : Vérifier les logs

Dans les logs du Gateway, vous devriez voir :
- Les routes chargées
- Les requêtes reçues
- Les erreurs de routage

## 🧪 Tests de diagnostic

### Test 1 : Health Check Gateway
```
GET http://localhost:8080/actuator/health
```
**Résultat attendu** : `{"status":"UP"}`

### Test 2 : Routes du Gateway
```
GET http://localhost:8080/actuator/gateway/routes
```
**Résultat attendu** : Liste des routes configurées

### Test 3 : Service-machines directement
```
GET http://localhost:8081/api/machines
```
**Résultat attendu** : Liste des machines (peut être vide)

### Test 4 : Via Gateway (URL correcte)
```
GET http://localhost:8080/api/machines
```
**Résultat attendu** : Liste des machines

## 🔍 Vérifications supplémentaires

1. **Vérifier que service-machines est dans Eureka** :
   - http://localhost:8761
   - Chercher "SERVICE-MACHINES"

2. **Vérifier les logs du Gateway** :
   - Chercher les erreurs de routage
   - Vérifier que les routes sont chargées

3. **Vérifier la configuration** :
   - Le Gateway doit avoir accès à Config Server
   - Les routes doivent être configurées dans Config Server

## 📝 Exemple d'URL correcte dans Postman

```
Method: GET
URL: http://localhost:8080/api/machines
Headers: (aucun nécessaire pour GET)
Body: (aucun pour GET)
```

**Important** : Pas d'espaces, pas de retours à la ligne dans l'URL !

