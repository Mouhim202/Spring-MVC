# Spring Boot Product Management App

Cette application web **Spring Boot + Thymeleaf** permet la gestion complète de produits avec opérations CRUD, validation des formulaires, recherche, et sécurité basée sur les rôles avec Spring Security.

## Fonctionnalités

- 🔐 Système d'authentification avec rôles `USER` et `ADMIN`
- 📦 Gestion des produits : ajout, modification, suppression, liste
- 🔍 Recherche de produits par nom (recherche insensible à la casse)
- ✅ Validation des formulaires avec affichage des erreurs
- 🌐 Interface Thymeleaf avec design Bootstrap responsive
- 🛡️ Sécurité Spring Security avec protection CSRF activée
- 📄 Support base de données H2 (en mémoire) et MySQL

## 📸 Captures d'écran

### 🔑 Page de connexion
### User Meryem
![user](Captures/10.png)

![user](Captures/11.png)

### Admin
![Admin](Captures/2.png)

![Admin](Captures/9.png)

### 📦 Liste des produits
![Liste produits](Captures/3.png)

### ➕ Ajouter un produit
![Ajouter produit](Captures/7.png)
### Produit HPC ajouter

![Ajouter produit](Captures/8.png)

### ✏️ Modifier un produit
![Modifier produit](Captures/4.png)

![Modifier produit](Captures/5.png)

### ✏️ Supprimer  un produit
![delete produit](Captures/6.png)

## 🧰 Technologies utilisées

- Java 
- Spring Boot 
- Spring Web, Security, Data JPA, Validation
- Thymeleaf avec Layout Dialect
- Bootstrap 5 via WebJars
- Bases de données H2 (runtime) + MySQL (runtime)
- Lombok

## 👤 Default Users

| Username | Password | Role  |
|----------|----------|-------|
| meryem   | 1234     | USER  |
| admin    | 1234     | ADMIN |
| user2    | 1234     | USER  |
