# 🎓 Evaluation 6 - Applications Java avec Hibernate/JPA

Collection de trois applications Java pour la gestion de différents systèmes d'information, développées dans le cadre du cours **Architecture Microservices - Conception, Déploiement et Orchestration**.

## 📚 Vue d'ensemble

Ce dépôt contient trois exercices pratiques d'application de concepts de persistance avec Hibernate/JPA :

| Exercice | Application | Description | Technologies |
|----------|-------------|-------------|--------------|
| **1** | [Gestion de Stock](#-1-application-de-gestion-de-stock) | Système de gestion de stock pour magasin informatique | Hibernate 6.4.4, MySQL |
| **2** | [Gestion de Projets](#-2-application-de-gestion-de-projets) | Gestion de projets, employés et tâches | Hibernate 6.4.4, MySQL |
| **3** | [État Civil](#-3-application-de-gestion-de-létat-civil) | Gestion des mariages et état civil | Spring Framework, Hibernate 5.6.12, MySQL |

---

## 📦 1. Application de Gestion de Stock

**Emplacement:** `gestion de stock/`

### Description
Application complète de gestion de stock pour un magasin de produits informatiques avec gestion des catégories, produits, commandes et lignes de commande.

### Fonctionnalités principales
- ✅ CRUD complet pour toutes les entités
- ✅ Gestion des catégories de produits
- ✅ Gestion des produits avec prix et références
- ✅ Gestion des commandes clients
- ✅ Lignes de commande avec quantités

### Requêtes avancées
- Affichage des produits par catégorie
- Affichage des produits commandés entre deux dates
- Liste des produits d'une commande donnée
- Affichage des produits dont le prix est > 100 DH (requête nommée)

### Modèle de données
```
Categorie (id, code, libelle)
    ↓ 1:N
Produit (id, reference, prix, categorie_id)
    ↓ N:M
LigneCommandeProduit (quantite)
    ↓
Commande (id, date)
```

### Technologies
- Java 17
- Hibernate ORM 6.4.4.Final
- MySQL 8.x
- Maven 3.x
- Jakarta Persistence API 3.1.0

### Exécution
```bash
cd "gestion de stock"
mvn clean install
mvn exec:java -Dexec.mainClass="test.Main"
```

---

## 👥 2. Application de Gestion de Projets

**Emplacement:** `gestion de projets/`

### Description
Système de gestion permettant de gérer des projets, des employés et l'assignation de tâches avec suivi des coûts et des dates.

### Fonctionnalités principales
- ✅ Gestion des employés (CRUD)
- ✅ Gestion des projets (CRUD)
- ✅ Gestion des tâches (CRUD)
- ✅ Assignation de tâches aux employés
- ✅ Suivi des dates et prix des tâches

### Requêtes métiers
- Affichage de la liste des tâches réalisées par un employé
- Affichage de la liste des projets gérés par un employé
- Affichage de la liste des tâches planifiées pour un projet
- Affichage de la liste des tâches réalisées dans la période entre deux dates
- Affichage de la liste des tâches dont le prix est supérieur à 1000 DH

### Modèle de données
```
Projet (id, nom, dateDebut, dateFin)
    ↓ 1:N
Tache (id, nom, dateDebut, dateFin, prix, projet_id)
    ↓ N:M
EmployeTache (employe_id, tache_id, dateDebutReelle, dateFinReelle)
    ↓
Employe (id, nom, prenom, telephone)
```

### Technologies
- Java 17
- Hibernate 6.4.4.Final
- MySQL 8.x
- Maven 3.x

### Exécution
```bash
cd "gestion de projets"
mvn clean install
mvn exec:java -Dexec.mainClass="test.TestApp"
```

---

## 💑 3. Application de Gestion de l'État Civil

**Emplacement:** `etat civil/demo/`

### Description
Application permettant de gérer les informations d'état civil, notamment les mariages, avec suivi des conjoints et de leurs relations matrimoniales.

### Fonctionnalités principales
- ✅ Gestion des hommes (nom, prénom, date de naissance)
- ✅ Gestion des femmes (nom, prénom, date de naissance)
- ✅ Enregistrement des mariages avec dates
- ✅ Suivi du nombre d'enfants par mariage
- ✅ Statistiques et analyses

### Requêtes avancées
- Afficher la femme d'un homme donné
- Afficher l'homme d'une femme donnée
- Afficher les épouses d'un homme entre deux dates
- Afficher les femmes mariées deux fois
- Afficher le nombre d'enfants d'une femme entre deux dates
- Afficher les femmes mariées N fois
- Afficher les hommes mariés 4 fois ou plus

### Modèle de données
```
Homme (id, nom, prenom, dateNaissance)
    ↓ N:M
Mariage (id, dateDebut, dateFin, nbrEnfants)
    ↓ N:M
Femme (id, nom, prenom, dateNaissance)
```

### Technologies
- Java 25
- Spring Framework (Context, ORM, Transaction)
- Hibernate 5.6.12.Final
- MySQL 8.0
- Maven

### Exécution
```bash
cd "etat civil/demo"
mvn clean install
mvn spring-boot:run
```

Ou exécutez la classe principale: `com.example.demo.DemoApplication`

---

## 🛠️ Configuration générale

### Prérequis pour tous les projets

- **JDK:** Java 17 ou supérieur (Java 25 pour l'État Civil)
- **Maven:** 3.6+ pour la gestion des dépendances
- **MySQL:** 8.0+ pour la base de données
- **IDE recommandé:** IntelliJ IDEA, Eclipse ou VS Code

### Configuration de la base de données

Chaque projet nécessite sa propre base de données MySQL :

1. **Gestion de Stock:**
```sql
CREATE DATABASE IF NOT EXISTS stock_db;
```

2. **Gestion de Projets:**
```sql
CREATE DATABASE IF NOT EXISTS projet_db;
```

3. **État Civil:**
```sql
CREATE DATABASE IF NOT EXISTS etat_civil_db;
```

### Fichiers de configuration

Chaque projet contient ses propres fichiers de configuration :

- **Gestion de Stock & Projets:** `src/main/resources/hibernate.cfg.xml`
- **État Civil:** `src/main/resources/application.properties`

⚠️ **Important:** Configurez vos identifiants MySQL dans ces fichiers avant d'exécuter les applications.

Exemple de configuration (hibernate.cfg.xml) :
```xml
<property name="hibernate.connection.url">jdbc:mysql://localhost:3306/votre_db</property>
<property name="hibernate.connection.username">votre_username</property>
<property name="hibernate.connection.password">votre_password</property>
```

Exemple de configuration (application.properties) :
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/votre_db
spring.datasource.username=votre_username
spring.datasource.password=votre_password
```

---

## 📊 Schémas de base de données

Chaque application génère automatiquement ses tables via Hibernate avec `hibernate.hbm2ddl.auto=update` ou `create`.

Les schémas visuels sont disponibles dans les dossiers :
- `gestion de stock/screen/`
- `gestion de projets/screen/`
- `etat civil/demo/screens/`

---

## 🚀 Démarrage rapide

### Installation globale

```bash
# Cloner ou télécharger le projet
cd "d:\5MIAGE LCHGAR\Evaluation6"

# Compiler tous les projets
cd "gestion de stock" && mvn clean install && cd ..
cd "gestion de projets" && mvn clean install && cd ..
cd "etat civil/demo" && mvn clean install && cd ..
```

### Exécution individuelle

Voir les sections spécifiques de chaque application ci-dessus pour les commandes d'exécution.

---

## 📁 Structure du dépôt

```
Evaluation6/
├── gestion de stock/          # Exercice 1
│   ├── src/
│   ├── pom.xml
│   └── README.md
├── gestion de projets/        # Exercice 2
│   ├── src/
│   ├── pom.xml
│   └── README.md
├── etat civil/                # Exercice 3
│   └── demo/
│       ├── src/
│       ├── pom.xml
│       └── README.md
└── README.md                  # Ce fichier
```

---

## 📝 Points d'apprentissage clés

### Concepts implémentés

- ✅ **Mapping Objet-Relationnel (ORM)** avec Hibernate/JPA
- ✅ **Annotations JPA** (@Entity, @OneToMany, @ManyToOne, @ManyToMany)
- ✅ **CRUD Operations** complets
- ✅ **Named Queries** et requêtes HQL/JPQL
- ✅ **Relations bidirectionnelles** et cascades
- ✅ **Pattern DAO/Service** pour la séparation des responsabilités
- ✅ **Gestion des transactions** avec Hibernate
- ✅ **Configuration Spring** (pour l'exercice 3)

---

## 🎓 Contexte académique

**Cours:** Architecture Microservices - Conception, Déploiement et Orchestration  
**Niveau:** Master 2 MIAGE  
**Institution:** MIJAÉ.Edu  
**Année universitaire:** 2024-2025

---

## 📖 Documentation supplémentaire

Pour plus de détails sur chaque application, consultez les fichiers README spécifiques dans chaque dossier de projet :

- [README - Gestion de Stock](gestion%20de%20stock/README.md)
- [README - Gestion de Projets](gestion%20de%20projets/README.md)
- [README - État Civil](etat%20civil/demo/README.md)

---

## 🔧 Dépannage

### Problèmes courants

1. **Erreur de connexion MySQL:**
   - Vérifiez que MySQL est démarré
   - Vérifiez les identifiants dans les fichiers de configuration
   - Assurez-vous que les bases de données sont créées

2. **Erreur de compilation Maven:**
   - Vérifiez votre version de Java (`java -version`)
   - Nettoyez le cache Maven: `mvn clean`
   - Supprimez le dossier `target/` et recompilez

3. **Tables non créées:**
   - Vérifiez `hibernate.hbm2ddl.auto` dans la configuration
   - Vérifiez les logs Hibernate pour les erreurs SQL

---

## 📄 License

Projet académique - À usage éducatif uniquement.

---

## ✨ Auteur

Développé dans le cadre du programme  MIAGE - Architecture Microservices

---

**Date de création:** Décembre 2024  
**Dernière mise à jour:** Décembre 2025
