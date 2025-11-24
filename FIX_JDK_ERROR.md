# 🔧 Résolution de l'erreur "No JDK for module 'discoveryservice'"

## Solution rapide

### Méthode 1 : Configurer le JDK pour le module (Recommandé)

1. **File → Project Structure** (ou `Ctrl+Alt+Shift+S`)

2. Dans la fenêtre qui s'ouvre :
   - **À gauche** : Cliquez sur **"Modules"**
   - **Sélectionnez** le module `discoveryservice`
   - **À droite** : Dans l'onglet "Dependencies"
   - **Module SDK** : Sélectionnez votre JDK (ex: "17" ou "1.8")
   - Si aucun JDK n'apparaît, cliquez sur "New..." et sélectionnez votre installation JDK

3. **Faites de même pour `serviceguser`** :
   - Sélectionnez `serviceguser`
   - Configurez le même JDK

4. Cliquez sur **"Apply"** puis **"OK"**

### Méthode 2 : Configurer le JDK au niveau du projet

1. **File → Project Structure** (ou `Ctrl+Alt+Shift+S`)

2. **À gauche** : Cliquez sur **"Project"**

3. **Project SDK** : Sélectionnez votre JDK (Java 17 recommandé)
   - Si aucun JDK n'est disponible, cliquez sur "New..." → "JDK"
   - Naviguez vers votre installation JDK (ex: `C:\Program Files\Java\jdk-17`)

4. **Project language level** : Sélectionnez "17 - Sealed classes, always-strict floating-point semantics"

5. Cliquez sur **"Apply"** puis **"OK"**

### Méthode 3 : Vérifier les SDKs disponibles

1. **File → Project Structure** → **"SDKs"** (à gauche)

2. Si aucun SDK n'est listé :
   - Cliquez sur **"+"** → **"Add JDK"**
   - Naviguez vers votre installation Java
   - Exemple : `C:\Program Files\Java\jdk-17` ou `C:\Program Files\Eclipse Adoptium\jdk-17`

3. Cliquez sur **"OK"**

## Vérification

Après configuration :

1. **File → Project Structure** → **"Modules"**
2. Vérifiez que `discoveryservice` et `serviceguser` ont tous les deux un **Module SDK** configuré
3. Relancez l'application

## Si le problème persiste

1. **File → Invalidate Caches / Restart**
   - Cochez toutes les options
   - Cliquez sur "Invalidate and Restart"

2. **Maven → Reload Project**
   - Ouvrez la fenêtre Maven (View → Tool Windows → Maven)
   - Cliquez sur l'icône "Reload All Maven Projects" (🔄)

3. **Build → Rebuild Project**

## Vérifier l'installation Java

Dans le terminal IntelliJ (Alt+F12) :
```bash
java -version
javac -version
```

Si Java n'est pas installé, téléchargez Java 17 depuis :
- https://adoptium.net/ (Eclipse Adoptium - recommandé)
- https://www.oracle.com/java/technologies/downloads/ (Oracle JDK)

