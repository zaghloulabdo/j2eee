# 📝 Résumé des Tests

## 🎯 Tests à effectuer

### 1. Tests de base (CRUD)
- ✅ Créer, lire, modifier, supprimer pour chaque entité
- ✅ Vérifier les validations (champs obligatoires, formats)

### 2. Tests de relations
- ✅ Machines → Equipements → Capteurs → Paramètres
- ✅ Commandes → Lots → Productions → Contrôles qualité
- ✅ Plannings → Interventions → Pièces

### 3. Tests de communication inter-services (OpenFeign)
- ✅ Créer un planning avec machine existante → Succès
- ✅ Créer un planning avec machine inexistante → Erreur 404
- ✅ Vérifier les logs pour les appels Feign

### 4. Tests via API Gateway
- ✅ Toutes les requêtes passent par le port 8080
- ✅ Le Gateway route correctement vers les services
- ✅ Load balancing fonctionne (si plusieurs instances)

## 🚀 Commandes rapides

### Lancer le script de test
```powershell
powershell -ExecutionPolicy Bypass -File .\test-scenario-complet.ps1
```

### Tests manuels avec curl
Voir `GUIDE_TEST_COMPLET.md` pour les exemples de requêtes curl/Postman

## ✅ Critères de succès

- [ ] Tous les services démarrent
- [ ] Tous les services sont dans Eureka
- [ ] Le Gateway route correctement
- [ ] Les CRUD fonctionnent
- [ ] La validation Feign fonctionne (404 si machine n'existe pas)
- [ ] Les relations entre entités fonctionnent
- [ ] Les bases de données sont créées et peuplées

