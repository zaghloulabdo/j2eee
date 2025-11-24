# 📚 Qu'est-ce que Flyway et les Scripts Flyway ?

## 🎯 Définition Simple

**Flyway** est un outil qui gère automatiquement l'évolution de votre base de données.

**Les scripts Flyway** sont des fichiers SQL qui créent et modifient les tables de votre base de données de manière **versionnée** et **automatique**.

---

## 🔍 À Quoi Ça Sert ?

### Problème sans Flyway :
- ❌ Vous devez créer manuellement les tables dans MySQL
- ❌ Si vous changez la structure, vous devez modifier manuellement
- ❌ En production, difficile de savoir quelles modifications ont été faites
- ❌ Risque d'erreurs et d'incohérences

### Solution avec Flyway :
- ✅ Les tables sont créées **automatiquement** au démarrage de l'application
- ✅ Chaque modification est **versionnée** (V1, V2, V3...)
- ✅ Flyway garde un historique de ce qui a été exécuté
- ✅ Pas besoin de créer les tables manuellement

---

## 📁 Où Se Trouvent les Scripts Flyway ?

Dans votre projet, vous avez **3 scripts Flyway** (un par microservice) :

### 1. Script Machines
```
service-machines/src/main/resources/db/migration/
└── V1__init_machines_schema.sql
```

**Contenu** : Crée les tables `machines`, `equipments`, `sensors`, `parameters`

### 2. Script Production
```
service-production/src/main/resources/db/migration/
└── V1__init_production_schema.sql
```

**Contenu** : Crée les tables `production_orders`, `production_batches`, `production_outputs`, `quality_checks`

### 3. Script Maintenance
```
service-maintenance/src/main/resources/db/migration/
└── V1__init_maintenance_schema.sql
```

**Contenu** : Crée les tables `maintenance_schedules`, `interventions`, `parts`, `downtime_events`, `intervention_parts`

---

## 🔢 Convention de Nommage

Le nom du fichier suit une convention stricte :

```
V1__init_machines_schema.sql
│  │  └─ Description (optionnelle)
│  └─ Séparateur (double underscore)
└─ Version (V1, V2, V3...)
```

**Exemples** :
- `V1__init_machines_schema.sql` → Version 1, crée le schéma initial
- `V2__add_indexes.sql` → Version 2, ajoute des index
- `V3__add_new_column.sql` → Version 3, ajoute une colonne

---

## ⚙️ Comment Ça Fonctionne ?

### 1. Au démarrage de l'application

Quand vous lancez `service-machines`, Spring Boot :
1. Détecte Flyway dans les dépendances
2. Cherche les scripts dans `db/migration/`
3. Vérifie dans la base de données quels scripts ont déjà été exécutés
4. Exécute **automatiquement** les nouveaux scripts (dans l'ordre V1, V2, V3...)
5. Crée une table `flyway_schema_history` pour garder l'historique

### 2. Exemple Concret

**Premier démarrage** :
```
✅ V1__init_machines_schema.sql → Exécuté
📊 Tables créées : machines, equipments, sensors, parameters
```

**Si vous ajoutez V2__add_indexes.sql** :
```
✅ V1__init_machines_schema.sql → Déjà exécuté (ignoré)
✅ V2__add_indexes.sql → Exécuté (nouveau)
📊 Index ajoutés
```

---

## 📝 Exemple de Script Flyway

Voici le contenu de `V1__init_machines_schema.sql` :

```sql
-- Création de la table machines
CREATE TABLE machines (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    code VARCHAR(50) NOT NULL UNIQUE,
    name VARCHAR(120) NOT NULL,
    status VARCHAR(50),
    location VARCHAR(120)
);

-- Création de la table equipments avec foreign key
CREATE TABLE equipments (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    code VARCHAR(50) NOT NULL UNIQUE,
    type VARCHAR(80),
    description VARCHAR(120),
    machine_id BIGINT NOT NULL,
    CONSTRAINT fk_equipment_machine FOREIGN KEY (machine_id) REFERENCES machines (id)
);

-- ... autres tables
```

---

## ✅ Avantages pour Votre Projet

1. **Automatisation** : Plus besoin de créer les tables manuellement
2. **Versioning** : Chaque modification est tracée
3. **Reproductibilité** : Même base de données sur tous les environnements (dev, test, prod)
4. **Sécurité** : Flyway ne modifie jamais les données existantes
5. **Collaboration** : Tous les développeurs ont la même structure de base

---

## 🔧 Configuration dans application.properties

```properties
# Activer Flyway
spring.flyway.enabled=true

# Emplacement des scripts
spring.flyway.locations=classpath:db/migration

# Créer un baseline si la base existe déjà
spring.flyway.baseline-on-migrate=true
```

---

## 📊 Table Flyway (créée automatiquement)

Flyway crée une table `flyway_schema_history` qui contient :

| installed_rank | version | description | type | script | installed_on |
|----------------|---------|-------------|------|--------|--------------|
| 1 | 1 | init machines schema | SQL | V1__init_machines_schema.sql | 2025-11-24 |

Cette table permet à Flyway de savoir quels scripts ont déjà été exécutés.

---

## 🎯 Pour Votre Évaluation

**Ce que vous devez savoir** :

1. ✅ **3 scripts Flyway** (un par microservice)
2. ✅ **Emplacement** : `src/main/resources/db/migration/`
3. ✅ **Nommage** : `V1__description.sql`
4. ✅ **Rôle** : Créer automatiquement les tables au démarrage
5. ✅ **Avantage** : Versioning et automatisation de la base de données

**Points à présenter** :
- "Nous utilisons Flyway pour gérer l'évolution du schéma de base de données"
- "Chaque microservice a son propre script de migration"
- "Les tables sont créées automatiquement au démarrage"
- "Cela garantit la cohérence entre les environnements"

---

## 🔍 Vérification

Pour vérifier que Flyway fonctionne :

1. **Démarrez un service** (ex: service-machines)
2. **Regardez les logs** : Vous verrez :
   ```
   Flyway: Successfully applied 1 migration to schema
   ```
3. **Vérifiez dans MySQL** : Les tables doivent être créées
4. **Vérifiez la table Flyway** : `SELECT * FROM flyway_schema_history;`

---

**En résumé** : Les scripts Flyway sont des fichiers SQL qui créent automatiquement vos tables de base de données de manière versionnée et sécurisée ! 🚀

