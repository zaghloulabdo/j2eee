# 🧹 Nettoyage à faire

## ❌ À supprimer

### 1. Dossier `serviceguser/` (ancien service monolithique)
- **Raison** : Tout le code a été séparé en 3 microservices distincts
- **Contenu** : Contient les entités, DTOs, mappers, services et controllers de tous les domaines mélangés
- **Remplacement** : 
  - `service-machines/` pour le domaine Machines
  - `service-production/` pour le domaine Production
  - `service-maintenance/` pour le domaine Maintenance

### 2. Fichier `serviceguser.zip`
- **Raison** : Archive inutile de l'ancien service

## ✅ À conserver

### Fichiers de documentation
- `ARCHITECTURE_MICROSERVICES.md`
- `SEPARATION_COMPLETE.md`
- `GUIDE_MIGRATION_SERVICES.md`
- `RESUME_SEPARATION.md`
- Tous les autres fichiers `.md` (guides de lancement, etc.)

### Services actifs
- `discoveryservice/` - Eureka Server
- `service-machines/` - Service Machines
- `service-production/` - Service Production
- `service-maintenance/` - Service Maintenance

### Configuration
- `pom.xml` (parent) - Déjà mis à jour sans `serviceguser`

## ⚠️ Attention

Avant de supprimer `serviceguser/`, assurez-vous que :
1. ✅ Les 3 nouveaux services sont complets (c'est fait)
2. ✅ Le parent POM ne référence plus `serviceguser` (c'est fait)
3. ✅ Vous avez sauvegardé le code si nécessaire (optionnel, car tout est dans les nouveaux services)

## 🎯 Action recommandée

Supprimer :
- `serviceguser/` (dossier complet)
- `serviceguser.zip`

Ces éléments ne sont plus nécessaires car tout a été migré vers les 3 microservices séparés.

