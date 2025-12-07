# 📋 Application de Gestion de l'État Civil

Application Java pour la gestion des mariages, permettant de suivre les unions, les conjoints et les enfants dans un système de gestion d'état civil.

## 🎯 Description

Cette application permet de gérer les informations relatives aux mariages, incluant :
- Gestion des hommes et des femmes (nom, prénom, date de naissance)
- Enregistrement des mariages avec dates de début et fin
- Suivi du nombre d'enfants par mariage
- Requêtes avancées pour des statistiques et analyses

## 🛠️ Technologies Utilisées

- **Java 25**
- **Spring Framework** (Context, ORM, Transaction Management)
- **Hibernate 5.6.12** (ORM)
- **MySQL 8.0** (Base de données)
- **Maven** (Gestion des dépendances)
- **JPA/Hibernate** (Persistence)

## 📦 Structure du Projet

```
demo/
├── src/main/java/com/example/demo/
│   ├── classes/           # Entités JPA
│   │   ├── Homme.java
│   │   ├── Femme.java
│   │   └── Mariage.java
│   ├── dao/              # Interface DAO générique
│   │   └── IDao.java
│   ├── service/          # Couche service
│   │   ├── HommeService.java
│   │   ├── FemmeService.java
│   │   └── MariageService.java
│   ├── util/             # Configuration
│   │   └── HibernateConfig.java
│   └── DemoApplication.java
└── src/main/resources/
    └── application.properties
```

## 🗄️ Modèle de Données

### Entité Homme
- `id` : Identifiant unique
- `nom` : Nom de famille
- `prenom` : Prénom
- `dateNaissance` : Date de naissance
- `mariages` : Liste des mariages (relation OneToMany)

### Entité Femme
- `id` : Identifiant unique
- `nom` : Nom de famille
- `prenom` : Prénom
- `dateNaissance` : Date de naissance
- `mariages` : Liste des mariages (relation OneToMany)

### Entité Mariage
- `id` : Identifiant unique
- `dateDebut` : Date de début du mariage
- `dateFin` : Date de fin du mariage (null si en cours)
- `nombreEnfants` : Nombre d'enfants
- `homme` : Référence à l'homme (relation ManyToOne)
- `femme` : Référence à la femme (relation ManyToOne)

## 🚀 Installation et Configuration

### Prérequis
- Java JDK 25+
- MySQL Server 8.0+
- Maven 3.6+


1. **Configurer la base de données MySQL**

Créer une base de données MySQL (optionnel, elle sera créée automatiquement) :
```sql
CREATE DATABASE gcivil;
```

2. **Configurer les propriétés de connexion**

Éditer `src/main/resources/application.properties` :
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/gcivil
spring.datasource.username=root
spring.datasource.password=VOTRE_MOT_DE_PASSE
```

3. **Compiler le projet**
```bash
mvn clean install
```

4. **Exécuter l'application**
```bash
mvn exec:java -Dexec.mainClass="com.example.demo.DemoApplication"
```

Ou via votre IDE (IntelliJ IDEA, Eclipse, etc.)

## 📊 Fonctionnalités

### 1. Gestion de base (CRUD)
- Créer, lire, mettre à jour et supprimer des hommes, femmes et mariages
- Recherche par ID

### 2. Requêtes avancées

#### Femmes
- ✅ Afficher la liste de toutes les femmes
- ✅ Afficher la femme la plus âgée
- ✅ Afficher le nombre d'enfants d'une femme entre deux dates
- ✅ Afficher les femmes mariées au moins deux fois

#### Hommes
- ✅ Afficher les épouses d'un homme entre deux dates
- ✅ Compter les hommes mariés à au moins 4 femmes entre deux dates
- ✅ Afficher tous les détails des mariages d'un homme (mariages en cours et échoués)

### 3. Exemples de sortie

```
=== TESTS DES FONCTIONNALITÉS ===

--- Liste des femmes ---
- SALINA BAMI (Née le: 1965-02-12)
- AMAL ALI (Née le: 1970-06-18)
...

--- Femme la plus âgée ---
SALINA BAMI (Née le: 1965-02-12)

--- Épouses de SAFI SAID entre 1990 et 2000 ---
- SALINA BAMI
- AMAL ALI
- MAHA ALLAOUI

--- Détails des mariages de SAFI SAID ---
Nom : SAFI SAID
Mariages En Cours :
1. Femme : SALINA BAMI  Date Début : 08/09/1990  Nbr Enfants : 4
2. Femme : AMAL ALI  Date Début : 08/09/1995  Nbr Enfants : 2
...
```

## ⚙️ Configuration Hibernate

L'application utilise Hibernate avec les paramètres suivants :

- **Dialect** : MySQL8Dialect
- **DDL Auto** : update (création/mise à jour automatique des tables)
- **Show SQL** : true (affichage des requêtes SQL)
- **Format SQL** : true (formatage des requêtes pour meilleure lisibilité)

## 🏗️ Architecture

### Pattern DAO Générique
L'application utilise une interface DAO générique `IDao<T>` qui définit les opérations CRUD de base :
- `create(T o)` : Créer une entité
- `update(T o)` : Mettre à jour une entité
- `delete(T o)` : Supprimer une entité
- `findById(int id)` : Trouver par ID
- `findAll()` : Récupérer toutes les entités

### Couche Service
Chaque entité possède un service dédié qui implémente `IDao<T>` et ajoute des méthodes métier spécifiques.

## 🔧 Dépendances Maven

```xml
<dependencies>
    <dependency>
        <groupId>org.springframework</groupId>
        <artifactId>spring-context</artifactId>
        <version>6.1.10</version>
    </dependency>
    <dependency>
        <groupId>org.hibernate</groupId>
        <artifactId>hibernate-core</artifactId>
        <version>5.6.12.Final</version>
    </dependency>
    <dependency>
        <groupId>mysql</groupId>
        <artifactId>mysql-connector-java</artifactId>
        <version>8.0.29</version>
    </dependency>
    <!-- Autres dépendances Spring et validation -->
</dependencies>
```

## 🐛 Résolution des problèmes

### Erreur de connexion MySQL
- Vérifier que MySQL est démarré
- Vérifier les identifiants dans `application.properties`
- Vérifier que le port 3306 est ouvert

### Erreur de création de tables
- Vérifier que l'utilisateur MySQL a les droits CREATE/DROP
- Vérifier que `spring.jpa.hibernate.ddl-auto=update` dans `application.properties`

### Erreur de package
- Vérifier que `@ComponentScan(basePackages = "com.example.demo")` est correctement configuré dans `HibernateConfig.java`

## 📝 Notes

- L'application nettoie les données existantes à chaque démarrage pour garantir des tests cohérents
- Les dates utilisent `LocalDate` de Java 8+
- Les mariages en cours ont une `dateFin` à `null`
- La base de données est créée automatiquement si elle n'existe pas

## 👥 Auteur

Projet développé dans le cadre de l'évaluation MIAGE - Gestion de l'État Civil

## 📄 Licence
Ce projet est à usage éducatif.

https://github.com/user-attachments/assets/e73072a4-e89a-483b-9f94-0c1dea0b4902




