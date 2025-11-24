# 🔧 Correction : Erreurs MapStruct avec Lombok

## Problème

MapStruct ne peut pas voir les propriétés générées par Lombok, ce qui cause des erreurs de compilation :
- `Unknown property "id" in result type Machine`
- `Unknown property "equipments" in result type Machine`
- etc.

## Solution appliquée

J'ai ajouté le **lombok-mapstruct-binding** dans la configuration du compilateur Maven. Ce binding permet à MapStruct de comprendre les annotations Lombok et de voir les getters/setters générés.

## Actions à faire

### 1. Recharger Maven dans IntelliJ

1. **Ouvrir la fenêtre Maven** : `View → Tool Windows → Maven`
2. **Cliquer sur l'icône 🔄 Reload All Maven Projects**
3. Attendre la synchronisation

### 2. Nettoyer et recompiler

Dans le terminal IntelliJ (`Alt+F12`) :

```powershell
cd serviceguser
..\serviceguser\mvnw.cmd clean compile
```

**OU** via Maven dans IntelliJ :
- Expander `serviceguser` → `Lifecycle`
- Double-cliquer sur `clean` puis `compile`

### 3. Invalider les caches (si nécessaire)

1. **File → Invalidate Caches...**
2. Cocher toutes les options
3. **Invalidate and Restart**

### 4. Rebuild le projet

1. **Build → Rebuild Project**

## Vérification

Après ces étapes, les erreurs MapStruct devraient disparaître. Les mappers seront générés correctement dans le dossier `target/generated-sources/annotations`.

## Explication technique

L'ordre des processeurs d'annotations est crucial :
1. **Lombok** génère d'abord les getters/setters
2. **lombok-mapstruct-binding** fait le lien entre Lombok et MapStruct
3. **MapStruct** peut alors voir les propriétés générées et créer les mappers

