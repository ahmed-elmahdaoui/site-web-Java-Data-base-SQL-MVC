# Livre d'Or - Application Web 📖

[![Java](https://img.shields.io/badge/Java-8+-orange.svg)](https://www.oracle.com/java/)
[![Jakarta EE](https://img.shields.io/badge/Jakarta%20EE-Servlets-blue.svg)](https://jakarta.ee/)
[![MySQL](https://img.shields.io/badge/MySQL-8.0-blue.svg)](https://www.mysql.com/)
[![License](https://img.shields.io/badge/License-MIT-green.svg)](LICENSE)

> Application web de gestion de livre d'or permettant aux utilisateurs de partager leurs appréciations et commentaires.

## 📋 Table des Matières

- [Aperçu](#aperçu)
- [Fonctionnalités](#fonctionnalités)
- [Architecture](#architecture)
- [Prérequis](#prérequis)
- [Installation](#installation)
- [Configuration](#configuration)
- [Structure de la Base de Données](#structure-de-la-base-de-données)
- [Utilisation](#utilisation)
- [Structure du Projet](#structure-du-projet)
- [Sécurité](#sécurité)
- [Captures d'Écran](#captures-décran)
- [Technologies](#technologies)
- [Problèmes Connus](#problèmes-connus)
- [Contribuer](#contribuer)

## 🎯 Aperçu

Le **Livre d'Or** est une application web JavaEE permettant aux utilisateurs authentifiés de publier, modifier et supprimer leurs appréciations. L'application offre une interface intuitive inspirée des réseaux sociaux modernes avec un système d'authentification sécurisé.

### Cas d'usage

- 📝 Publication d'appréciations avec titre et contenu
- ✏️ Modification de ses propres publications
- 🗑️ Suppression de posts
- 👤 Système d'authentification avec cookies
- 🔐 Hachage sécurisé des mots de passe (SHA-256)

## ✨ Fonctionnalités

### Authentification
- ✅ Inscription de nouveaux utilisateurs
- ✅ Connexion avec identifiants
- ✅ Option "Se souvenir de moi" (cookies persistants)
- ✅ Déconnexion sécurisée
- ✅ Hachage SHA-256 des mots de passe

### Gestion des Posts
- ✅ Création d'appréciations (titre + contenu)
- ✅ Modification des posts existants
- ✅ Suppression de posts
- ✅ Affichage avec date de publication/modification
- ✅ Interface type réseau social

### Sécurité
- 🔒 Vérification de session pour toutes les actions
- 🔒 Protection contre l'accès non autorisé
- 🔒 Validation côté serveur
- 🔒 Gestion sécurisée des cookies

## 🏗️ Architecture

### Modèle MVC (Model-View-Controller)

```
┌─────────────────────────────────────────────────────────┐
│                    CLIENT (Browser)                      │
└─────────────────────┬───────────────────────────────────┘
                      │
                      ▼
┌─────────────────────────────────────────────────────────┐
│                   VIEW (JSP Pages)                       │
│  ┌──────────────┐  ┌──────────────┐  ┌──────────────┐  │
│  │Authentifica- │  │  Form.jsp    │  │  Posts.jsp   │  │
│  │   tion.jsp   │  │              │  │              │  │
│  └──────────────┘  └──────────────┘  └──────────────┘  │
└─────────────────────┬───────────────────────────────────┘
                      │
                      ▼
┌─────────────────────────────────────────────────────────┐
│              CONTROLLER (Servlets)                       │
│  ┌─────────────────────────────────────────────────┐   │
│  │         LivreServlet (Main Controller)          │   │
│  │  • doGet()  • doPost()  • LoginHandler()        │   │
│  │  • insertPost()  • updatePost()  • deletePost() │   │
│  └─────────────────────┬───────────────────────────┘   │
│                        │                                 │
│  ┌─────────────────────▼───────────────────────────┐   │
│  │         PostsController (Business Logic)        │   │
│  │  • addPost()  • updatePost()  • deletePost()    │   │
│  │  • getAllPosts()  • getPostById()               │   │
│  └─────────────────────┬───────────────────────────┘   │
└────────────────────────┼─────────────────────────────────┘
                         │
                         ▼
┌─────────────────────────────────────────────────────────┐
│                 MODEL & DAO (Data Layer)                │
│  ┌──────────────┐  ┌──────────────┐  ┌──────────────┐ │
│  │    User      │  │    Posts     │  │   Comment    │ │
│  │   (Model)    │  │   (Model)    │  │   (Model)    │ │
│  └──────────────┘  └──────────────┘  └──────────────┘ │
│                                                          │
│  ┌──────────────┐  ┌──────────────┐  ┌──────────────┐ │
│  │ UserService  │  │PostsService  │  │ConnectionDB  │ │
│  │    (DAO)     │  │    (DAO)     │  │              │ │
│  └──────────────┘  └──────────────┘  └──────────────┘ │
└─────────────────────┬───────────────────────────────────┘
                      │
                      ▼
┌─────────────────────────────────────────────────────────┐
│              DATABASE (MySQL)                            │
│  ┌──────────────┐         ┌──────────────┐             │
│  │   users      │         │    posts     │             │
│  └──────────────┘         └──────────────┘             │
└─────────────────────────────────────────────────────────┘
```

### Composants Principaux

1. **Controllers** : Gestion des requêtes HTTP
   - `LivreServlet` : Contrôleur principal
   - `PostsController` : Logique métier des posts

2. **Models** : Représentation des données
   - `User` : Modèle utilisateur
   - `Posts` : Modèle d'appréciation
   - `Comment` : Modèle de commentaire (à implémenter)

3. **DAO (Data Access Objects)** : Accès aux données
   - `UserService` : Opérations CRUD utilisateurs
   - `PostsService` : Opérations CRUD posts
   - `ConnectionDB` : Gestion des connexions MySQL

4. **Views** : Interfaces utilisateur (JSP)
   - `Authentification.jsp` : Page de connexion/inscription
   - `Form.jsp` : Formulaire d'ajout/modification
   - `Posts.jsp` : Liste des appréciations

## 📦 Prérequis

### Logiciels Requis

```bash
Java JDK 8 ou supérieur
Apache Tomcat 9.0+ ou serveur compatible Jakarta EE
MySQL 8.0+
Maven 3.6+ (optionnel, pour gestion des dépendances)
IDE : Eclipse, IntelliJ IDEA, ou VS Code
```

### Dépendances Maven (si utilisé)

```xml
<dependencies>
    <!-- Servlet API -->
    <dependency>
        <groupId>jakarta.servlet</groupId>
        <artifactId>jakarta.servlet-api</artifactId>
        <version>5.0.0</version>
        <scope>provided</scope>
    </dependency>
    
    <!-- JSTL -->
    <dependency>
        <groupId>jakarta.servlet.jsp.jstl</groupId>
        <artifactId>jakarta.servlet.jsp.jstl-api</artifactId>
        <version>2.0.0</version>
    </dependency>
    
    <!-- MySQL Connector -->
    <dependency>
        <groupId>mysql</groupId>
        <artifactId>mysql-connector-java</artifactId>
        <version>8.0.33</version>
    </dependency>
</dependencies>
```

## 🔧 Installation

### 1. Cloner le Repository

```bash
git clone https://github.com/ahmed-elmahdaoui/livre-dor.git
cd livre-dor
```

### 2. Configurer MySQL

#### Créer la base de données

```sql
CREATE DATABASE livred_or CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE livred_or;
```

#### Créer la table `users`

```sql
CREATE TABLE users (
    nom VARCHAR(50) PRIMARY KEY,
    pwd VARCHAR(64) NOT NULL,
    date_creation DATE NOT NULL
);
```

#### Créer la table `posts`

```sql
CREATE TABLE posts (
    id INT AUTO_INCREMENT PRIMARY KEY,
    titre_appreciation VARCHAR(255) NOT NULL,
    content TEXT NOT NULL,
    auteur VARCHAR(50) NOT NULL,
    date_creation TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    date_modification TIMESTAMP NULL,
    FOREIGN KEY (auteur) REFERENCES users(nom) ON DELETE CASCADE
);
```

#### Ajouter un utilisateur de test (optionnel)

```sql
-- Mot de passe "test123" haché en SHA-256
INSERT INTO users (nom, pwd, date_creation) 
VALUES ('testuser', 'ecd71870d1963316a97e3ac3408c9835ad8cf0f3c1bc703527c30265534f75ae', CURDATE());
```

### 3. Configurer la Connexion à la Base de Données

Éditez `src/main/java/dao/ConnectionDB.java` :

```java
private static final String URL = "jdbc:mysql://localhost:3306/livred_or";
private static final String USER = "root";
private static final String PASSWORD = "votre_mot_de_passe_mysql";
```

⚠️ **Important** : Ne commitez jamais vos identifiants réels sur GitHub !

### 4. Compiler le Projet

#### Avec un IDE (Eclipse/IntelliJ)
1. Importez le projet comme "Dynamic Web Project"
2. Configurez le serveur Tomcat
3. Build automatique

#### Avec Maven
```bash
mvn clean package
```

### 5. Déployer sur Tomcat

#### Option A : Via IDE
1. Clic droit sur le projet → Run As → Run on Server
2. Sélectionnez Tomcat
3. Finish

#### Option B : Manuel
```bash
# Copier le WAR dans Tomcat
cp target/LivreD_or.war /path/to/tomcat/webapps/

# Démarrer Tomcat
/path/to/tomcat/bin/startup.sh  # Linux/Mac
# OU
\path\to\tomcat\bin\startup.bat  # Windows
```

### 6. Accéder à l'Application

```
http://localhost:8080/LivreD_or/livreDor
```

## ⚙️ Configuration

### Variables d'Environnement (Recommandé pour Production)

Au lieu de coder en dur les identifiants, utilisez des variables d'environnement :

```java
// Dans ConnectionDB.java
private static final String URL = System.getenv("DB_URL");
private static final String USER = System.getenv("DB_USER");
private static final String PASSWORD = System.getenv("DB_PASSWORD");
```

Définissez ensuite :

```bash
export DB_URL="jdbc:mysql://localhost:3306/livred_or"
export DB_USER="root"
export DB_PASSWORD="your_password"
```

### Configuration du Serveur Tomcat

**Context Path** : Modifiez dans `server.xml` si nécessaire

```xml
<Context docBase="LivreD_or" path="/livre-dor" reloadable="true"/>
```

## 🗄️ Structure de la Base de Données

### Table `users`

| Colonne         | Type        | Contraintes           | Description                    |
|-----------------|-------------|-----------------------|--------------------------------|
| nom             | VARCHAR(50) | PRIMARY KEY           | Nom d'utilisateur unique       |
| pwd             | VARCHAR(64) | NOT NULL              | Mot de passe haché (SHA-256)   |
| date_creation   | DATE        | NOT NULL              | Date de création du compte     |

### Table `posts`

| Colonne              | Type         | Contraintes                    | Description                    |
|----------------------|--------------|--------------------------------|--------------------------------|
| id                   | INT          | PRIMARY KEY, AUTO_INCREMENT    | Identifiant unique du post     |
| titre_appreciation   | VARCHAR(255) | NOT NULL                       | Titre de l'appréciation        |
| content              | TEXT         | NOT NULL                       | Contenu de l'appréciation      |
| auteur               | VARCHAR(50)  | FOREIGN KEY → users(nom)       | Auteur du post                 |
| date_creation        | TIMESTAMP    | DEFAULT CURRENT_TIMESTAMP      | Date de création               |
| date_modification    | TIMESTAMP    | NULL                           | Date de dernière modification  |

### Schéma Relationnel

```
users (1) ──────< (N) posts
  └─ nom                └─ auteur (FK)
```

## 🚀 Utilisation

### 1. Inscription/Connexion

#### Créer un compte
1. Accédez à `http://localhost:8080/LivreD_or/livreDor`
2. Entrez un nom d'utilisateur et un mot de passe
3. Cochez "Créer un nouveau compte"
4. (Optionnel) Cochez "Se souvenir de moi"
5. Cliquez sur "S'inscrire"

#### Se connecter
1. Entrez vos identifiants
2. Ne cochez PAS "Créer un nouveau compte"
3. Cliquez sur "S'inscrire"

### 2. Gestion des Appréciations

#### Ajouter une appréciation
```
GET /livreDor?action=new
```
1. Cliquez sur "Ajouter une nouvelle appréciation"
2. Remplissez le titre et le contenu
3. Cliquez sur "Publier"

#### Modifier une appréciation
```
GET /livreDor?action=edit&id={post_id}
```
1. Cliquez sur "Modifier" sur un post
2. Modifiez les champs
3. Cliquez sur "Mettre à jour"

#### Supprimer une appréciation
```
GET /livreDor?action=delete&id={post_id}
```
1. Cliquez sur "Supprimer" sur un post
2. Le post est supprimé immédiatement

#### Lister toutes les appréciations
```
GET /livreDor?action=list
```
Affiche tous les posts avec informations d'auteur et dates.

### 3. Déconnexion

```
POST /livreDor?action=logout
```
ou
```
GET /livreDor?action=logout
```

Invalide la session et supprime les cookies.

## 📁 Structure du Projet

```
LivreD_or/
├── src/
│   └── main/
│       ├── java/
│       │   ├── controller/
│       │   │   ├── LivreServlet.java          # Contrôleur principal
│       │   │   └── PostsController.java       # Logique métier posts
│       │   ├── dao/
│       │   │   ├── ConnectionDB.java          # Connexion MySQL
│       │   │   ├── PostsService.java          # DAO Posts
│       │   │   └── UserService.java           # DAO Users
│       │   └── model/
│       │       ├── Comment.java               # Modèle Commentaire
│       │       ├── Posts.java                 # Modèle Post
│       │       └── User.java                  # Modèle Utilisateur
│       └── webapp/
│           ├── META-INF/
│           │   └── MANIFEST.MF
│           ├── WEB-INF/
│           │   └── web.xml                    # Descripteur de déploiement
│           └── views/
│               ├── Authentification.jsp       # Page de login
│               ├── Comment.jsp                # Page commentaires (WIP)
│               ├── Form.jsp                   # Formulaire post
│               └── Posts.jsp                  # Liste des posts
├── pom.xml                                    # Configuration Maven (si utilisé)
└── README.md                                  # Documentation
```

## 🔒 Sécurité

### Mesures Implémentées

1. **Hachage des mots de passe** : SHA-256
   ```java
   MessageDigest digest = MessageDigest.getInstance("SHA-256");
   byte[] hashBytes = digest.digest(password.getBytes());
   ```

2. **Vérification de session** : Toutes les actions nécessitent une authentification
   ```java
   HttpSession session = request.getSession(false);
   if (session == null || session.getAttribute("user") == null) {
       response.sendRedirect("/views/Authentification.jsp");
   }
   ```

3. **Cookies sécurisés** : Durée de vie limitée (24h)
   ```java
   Cookie cookie = new Cookie("user", username);
   cookie.setMaxAge(24 * 60 * 60);
   ```

4. **Validation des entrées** : Vérification côté serveur
   ```java
   if (titre != null && !titre.trim().isEmpty()) {
       // Traitement
   }
   ```

### Améliorations Recommandées

⚠️ **Important pour la production** :

1. **Utiliser bcrypt au lieu de SHA-256** pour le hachage
   ```xml
   <dependency>
       <groupId>org.mindrot</groupId>
       <artifactId>jbcrypt</artifactId>
       <version>0.4</version>
   </dependency>
   ```

2. **Ajouter HTTPS** pour chiffrer les communications

3. **Implémenter CSRF tokens** pour protéger les formulaires

4. **Validation stricte** des entrées (XSS, SQL Injection)

5. **Limiter les tentatives de connexion** (rate limiting)

6. **Cookies HttpOnly et Secure**
   ```java
   cookie.setHttpOnly(true);
   cookie.setSecure(true); // Nécessite HTTPS
   ```

## 📸 Captures d'Écran

### Page de Connexion
![Login Page](docs/images/login.png)

### Liste des Appréciations
![Posts List](docs/images/posts.png)

### Formulaire d'Ajout
![Add Form](docs/images/form.png)

> **Note** : Ajoutez vos propres captures d'écran dans le dossier `docs/images/`

## 🛠️ Technologies

### Backend
- **Java 8+** : Langage principal
- **Jakarta EE Servlets** : Gestion des requêtes HTTP
- **JSP & JSTL** : Génération de vues dynamiques
- **JDBC** : Communication avec MySQL

### Frontend
- **HTML5 / CSS3** : Structure et style
- **Bootstrap 5.3** : Framework CSS responsive
- **JavaScript** : Interactions côté client (minimal)

### Base de Données
- **MySQL 8.0** : SGBDR relationnel

### Outils
- **Apache Tomcat 9+** : Serveur d'applications
- **Maven** : Gestion de projet (optionnel)
- **Eclipse / IntelliJ** : IDE de développement

## 🐛 Problèmes Connus

### 1. Erreur SQL dans `PostsService.update()`

**Problème** :
```sql
UPDATE posts SET titre_appreciation = ?, content = ?, auteur = ? date_modification= ? WHERE id = ?
```
Il manque une virgule avant `date_modification`.

**Solution** :
```java
String query = "UPDATE posts SET titre_appreciation = ?, content = ?, auteur = ?, date_modification = ? WHERE id = ?";
```

### 2. Driver MySQL déprécié

**Avertissement** :
```
Loading class `com.mysql.jdbc.Driver'. This is deprecated.
```

**Solution** : Utiliser le nouveau driver
```java
Class.forName("com.mysql.cj.jdbc.Driver");
```

### 3. Connexion non fermée dans certains cas

**Problème** : Fuite de connexions potentielle

**Solution** : Utiliser try-with-resources partout
```java
try (Connection conn = ConnectionDB.connexion();
     PreparedStatement ps = conn.prepareStatement(query)) {
    // Code
}
```

### 4. Pas de gestion des commentaires

Le modèle `Comment.java` existe mais n'est pas implémenté.

**TODO** : Implémenter la fonctionnalité de commentaires.

## 🔄 Améliorations Futures

- [ ] Système de commentaires sur les posts
- [ ] Pagination des posts
- [ ] Recherche et filtrage
- [ ] Upload d'images de profil
- [ ] Système de likes/réactions
- [ ] Notifications en temps réel
- [ ] API RESTful pour mobile
- [ ] Tests unitaires et d'intégration
- [ ] Interface d'administration
- [ ] Export PDF des appréciations

## 🤝 Contribuer

Les contributions sont les bienvenues ! Voici comment participer :

1. **Fork** le projet
2. **Créer** une branche de fonctionnalité
   ```bash
   git checkout -b feature/AmazingFeature
   ```
3. **Commit** vos changements
   ```bash
   git commit -m 'Add some AmazingFeature'
   ```
4. **Push** vers la branche
   ```bash
   git push origin feature/AmazingFeature
   ```
5. **Ouvrir** une Pull Request

### Conventions de Code

- Suivez les conventions Java standard
- Commentez le code complexe
- Ajoutez des tests si possible
- Mettez à jour la documentation

## 📄 License

Ce projet est sous licence MIT. Voir le fichier [LICENSE](LICENSE) pour plus de détails.

```
MIT License

Copyright (c) 2024 [Votre Nom]

Permission is hereby granted, free of charge, to any person obtaining a copy
of this software and associated documentation files (the "Software"), to deal
in the Software without restriction...
```

## 👥 Auteurs

**Ahmed el mahdaoui**
- GitHub: [@ahmed el mahdaoui](https://github.com/ahmed-elmahdaoui)
- Email: ahmed.elmahdawi@usmba.ac.ma

## 🙏 Remerciements

- [Jakarta EE Documentation](https://jakarta.ee/learn/)
- [Apache Tomcat](https://tomcat.apache.org/)
- [MySQL Documentation](https://dev.mysql.com/doc/)
- [Bootstrap](https://getbootstrap.com/)
- La communauté Java open source

## 📚 Ressources Utiles

- [Tutoriel Java Servlets](https://www.oracle.com/java/technologies/servlets-jsp.html)
- [JSTL Documentation](https://jakarta.ee/specifications/tags/)
- [MySQL JDBC Tutorial](https://dev.mysql.com/doc/connector-j/8.0/en/)
- [Bootstrap Components](https://getbootstrap.com/docs/5.3/components/)

---

⭐ Si ce projet vous aide, n'hésitez pas à lui donner une étoile !

💬 Des questions ? Ouvrez une [issue](https://github.com/ahmed-elmahdaoui/livre-dor/issues) !

Made with ❤️ and ☕ by Ahmed el mahdaoui
