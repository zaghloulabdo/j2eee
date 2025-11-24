# 📮 Exemple de Requête POST - Créer une Machine

## 🌐 Configuration Postman

### URL
```
http://localhost:8080/api/machines
```

### Method
```
POST
```

### Headers
```
Content-Type: application/json
```

### Body (raw JSON)
```json
{
  "code": "MACH-001",
  "name": "Presse hydraulique",
  "status": "ACTIVE",
  "location": "Atelier Production A"
}
```

---

## ✅ Résultat attendu

**Status Code** : `201 Created`

**Response Body** :
```json
{
  "id": 1,
  "code": "MACH-001",
  "name": "Presse hydraulique",
  "status": "ACTIVE",
  "location": "Atelier Production A",
  "equipments": []
}
```

---

## 📝 Instructions Postman

1. **Nouvelle requête** → Méthode : `POST`
2. **URL** : `http://localhost:8080/api/machines`
3. **Headers** → Ajouter : `Content-Type` = `application/json`
4. **Body** → Sélectionner `raw` → Type : `JSON`
5. **Coller le JSON** ci-dessus
6. **Send**

---

## ⚠️ Important

- ✅ L'URL doit être exactement : `http://localhost:8080/api/machines`
- ✅ Pas d'espaces, pas de retours à la ligne dans l'URL
- ✅ Le Gateway doit être démarré (port 8080)
- ✅ service-machines doit être démarré et dans Eureka

