# 🔧 Solution : Erreurs de dépendances Spring Boot

## Problème
Les packages Spring Boot ne sont pas trouvés car Maven n'a pas téléchargé les dépendances.

## Solution étape par étape

### 1. Recharger les projets Maven dans IntelliJ

1. **Ouvrir la fenêtre Maven** :
   - `View → Tool Windows → Maven` (ou `Alt+1` puis onglet Maven)

2. **Recharger tous les projets** :
   - Cliquer sur l'icône **🔄 Reload All Maven Projects**
   - Attendre la fin de la synchronisation (barre de progression en bas)

### 2. Télécharger les dépendances

Dans la fenêtre Maven :

1. **Expander** le projet parent `microservices-parent`
2. **Expander** `Lifecycle`
3. **Double-cliquer** sur `install` ou `compile`
   - Cela va télécharger toutes les dépendances

**OU** utiliser le terminal IntelliJ :

1. `Alt+F12` pour ouvrir le terminal
2. Exécuter :
   ```bash
   mvn clean install
   ```

### 3. Invalider les caches IntelliJ

1. **File → Invalidate Caches...**
2. Cocher toutes les options :
   - Clear file system cache and Local History
   - Clear downloaded shared indexes
   - Clear VCS Log caches and indexes
3. Cliquer sur **"Invalidate and Restart"**
4. IntelliJ redémarre

### 4. Rebuild le projet

1. **Build → Rebuild Project**
2. Attendre la fin de la compilation

### 5. Vérifier que les dépendances sont téléchargées

Dans la fenêtre Maven :

1. **Expander** `discoveryservice` → `Dependencies`
2. Vous devriez voir :
   - `spring-boot-starter-web`
   - `spring-cloud-starter-netflix-eureka-server`
   - `spring-boot-starter-test`

Si ces dépendances n'apparaissent pas, elles ne sont pas téléchargées.

## Solution alternative : Télécharger manuellement

Si le problème persiste, dans le terminal IntelliJ :

```bash
cd discoveryservice
mvn dependency:resolve
```

Puis pour le parent :
```bash
cd ..
mvn clean install
```

## Vérification finale

Après ces étapes, les erreurs de compilation devraient disparaître. 

Si les erreurs persistent :
1. Vérifier votre connexion Internet (Maven doit télécharger depuis les repositories)
2. Vérifier les paramètres Maven : `File → Settings → Build, Execution, Deployment → Build Tools → Maven`
3. Vérifier que le JDK est bien configuré pour le module

