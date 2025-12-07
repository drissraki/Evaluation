# Système de Gestion de Projets

Application Java de gestion de projets utilisant Hibernate/JPA pour la persistance des données.

## 📋 Description

Ce projet permet de gérer des projets, des employés et des tâches avec les fonctionnalités suivantes :
- Gestion des employés (CRUD)
- Gestion des projets (CRUD)
- Gestion des tâches (CRUD)
- Assignation de tâches aux employés
- Requêtes personnalisées pour l'affichage et le filtrage des données

## 🏗️ Architecture

### Entités

- **Projet** : Représente un projet avec un nom, une date de début et une date de fin
- **Employe** : Représente un employé avec nom, prénom et téléphone
- **Tache** : Représente une tâche avec nom, dates, prix et projet associé
- **EmployeTache** : Table d'association pour la relation many-to-many entre employés et tâches

### Structure du Projet

```
src/
├── main/
│   ├── java/
│   │   ├── beans/          # Entités JPA
│   │   │   ├── Projet.java
│   │   │   ├── Employe.java
│   │   │   ├── Tache.java
│   │   │   └── EmployeTache.java
│   │   ├── dao/            # Couche service
│   │   │   ├── IDao.java
│   │   │   ├── EmployeService.java
│   │   │   ├── EmployeServiceImpl.java
│   │   │   ├── ProjetService.java
│   │   │   ├── ProjetServiceImpl.java
│   │   │   ├── TacheService.java
│   │   │   └── TacheServiceImpl.java
│   │   ├── test/           # Programme de test
│   │   │   └── Main.java
│   │   └── util/           # Utilitaires
│   │       └── HibernateUtil.java
│   └── resources/
│       └── hibernate.cfg.xml
```

## 🚀 Prérequis

- Java 17 ou supérieur
- Maven 3.6+
- MySQL 8.0+ (ou H2 pour les tests)

## ⚙️ Configuration

### Base de données

Modifiez le fichier `src/main/resources/hibernate.cfg.xml` avec vos paramètres de connexion :

```xml
<property name="hibernate.connection.url">jdbc:mysql://localhost:3306/citoyensdb</property>
<property name="hibernate.connection.username">root</property>
<property name="hibernate.connection.password">votre_mot_de_passe</property>
```

### Création de la base de données

```sql
CREATE DATABASE citoyensdb CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

## 📦 Installation

1. Cloner le projet
2. Configurer la base de données dans `hibernate.cfg.xml`
3. Compiler le projet :
   ```bash
   mvn clean compile
   ```

## ▶️ Exécution

Pour exécuter le programme de test :

```bash
mvn exec:java -Dexec.mainClass="test.Main"
```

## 🔍 Fonctionnalités Testées

Le programme de test (`Main.java`) démontre les fonctionnalités suivantes :

1. **Création d'employés** - Insertion de 4 employés dans la base de données
2. **Création de projets** - Insertion de 2 projets
3. **Création de tâches** - Insertion de 6 tâches associées aux projets
4. **Assignation de tâches** - Assignation des tâches aux employés
5. **Affichage des tâches d'un employé** - Liste toutes les tâches assignées à un employé spécifique
6. **Affichage des tâches d'un projet** - Liste toutes les tâches d'un projet avec les employés assignés
7. **Filtrage par prix** - Affiche les tâches dont le prix est supérieur à 1000 DH
8. **Filtrage par date** - Affiche les tâches réalisées entre deux dates

## 📊 Requêtes Personnalisées

### EmployeService
- `afficherListeTaches(Long employeId)` - Affiche la liste des tâches d'un employé

### ProjetService
- `afficherListeTachesAvecEmployes(Long projetId)` - Affiche les tâches d'un projet avec les employés

### TacheService
- `getTachesPrixSuperieur(double prix)` - Récupère les tâches avec prix > montant spécifié
- `getTachesEntreDates(Date start, Date end)` - Récupère les tâches entre deux dates

## 🛠️ Technologies Utilisées

- **Java 17**
- **Spring Boot 3.3.3**
- **Hibernate 6.x** (via Spring Data JPA)
- **MySQL Connector**
- **Maven**

## 📝 Notes

- Le projet utilise Hibernate pour la gestion automatique du schéma de base de données (`hbm2ddl.auto=update`)
- Les requêtes HQL utilisent des jointures FETCH pour éviter les problèmes de lazy loading
- Toutes les opérations de base de données sont gérées avec des transactions appropriées

## 👥 Auteur

Projet créé pour l'évaluation du module Architecture Microservices, Conception, Déploiement et Orchestration.



https://github.com/user-attachments/assets/2d1e56bf-44ab-4d3d-9ce2-0782d69e8a7e


