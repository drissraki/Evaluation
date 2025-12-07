# 📦 Stock Management System (Gestion de Stock)

A comprehensive Hibernate-based stock management application for an IT products store, implementing complete CRUD operations and advanced query functionalities.

## 📋 Table of Contents

- [Features](#features)
- [Technologies](#technologies)
- [Database Schema](#database-schema)
- [Project Structure](#project-structure)
- [Installation & Setup](#installation--setup)
- [Running the Application](#running-the-application)
- [Execution Results](#execution-results)
- [Custom Queries](#custom-queries)
- [Author](#author)

## ✨ Features

### Core Functionality
- ✅ **Complete CRUD Operations** for all entities
- ✅ **Category Management** - Organize products by categories
- ✅ **Product Management** - Track products with prices and references
- ✅ **Order Management** - Create and manage customer orders
- ✅ **Order Lines** - Link products to orders with quantities

### Advanced Queries
1. **Products by Category** - Filter products by specific category
2. **Products Ordered Between Dates** - Find products ordered within a date range
3. **Products in Specific Order** - Display all products in a given order with formatted output
4. **Products with Price > 100 DH** - Using named query for efficient filtering

## 🛠 Technologies

| Technology | Version |
|------------|---------|
| Java | 17 |
| Hibernate ORM | 6.4.4.Final |
| MySQL | 8.x |
| Maven | 3.x |
| Jakarta Persistence API | 3.1.0 |
| SLF4J | 2.0.9 |

## 🗄 Database Schema

The application automatically creates the following database structure:

![Database Schema](screen/db.png)

### Tables Created:
- **`categorie`** - Product categories (id, code, libelle)
- **`produit`** - Products (id, reference, prix, categorie_id)
- **`commande`** - Orders (id, date)
- **`lignecommande`** - Order lines with composite key (produit_id, commande_id, quantite)

### Relationships:
- `Categorie` ↔ `Produit` (One-to-Many)
- `Produit` ↔ `LigneCommande` (One-to-Many)
- `Commande` ↔ `LigneCommande` (One-to-Many)

## 📁 Project Structure

```
src/main/java/ma/projet/
├── 📦 classes/              # Entity Classes
│   ├── Categorie.java       # Category entity
│   ├── Produit.java         # Product entity with named query
│   ├── Commande.java        # Order entity
│   ├── LigneCommande.java   # Order line entity
│   └── LigneCommandePK.java # Composite key for order lines
│
├── 🔌 dao/                  # Data Access Layer
│   └── IDao.java            # Generic DAO interface
│
├── 🔧 service/              # Service Layer
│   ├── CategorieService.java
│   ├── ProduitService.java       # Includes 4 custom methods
│   ├── CommandeService.java
│   └── LigneCommandeService.java
│
├── 🧪 test/                 # Test Applications
│   └── TestApp.java         # Comprehensive test program
│
└── ⚙️ util/                 # Utilities
    └── HibernateUtil.java   # Hibernate SessionFactory configuration

src/main/resources/
└── application.properties   # Database configuration
```

## 🚀 Installation & Setup

### Prerequisites
- Java Development Kit (JDK) 17 or higher
- MySQL Server 8.x
- Maven 3.x

### Database Configuration

1. Ensure MySQL server is running on `localhost:3306`

2. Edit `src/main/resources/application.properties` if needed:

```properties
hibernate.connection.driver_class=com.mysql.cj.jdbc.Driver
hibernate.connection.url=jdbc:mysql://localhost:3306/gstock?createDatabaseIfNotExist=true&useSSL=false&allowPublicKeyRetrieval=true
hibernate.connection.username=root
hibernate.connection.password=
hibernate.hbm2ddl.auto=update
hibernate.show_sql=true
hibernate.format_sql=true
hibernate.dialect=org.hibernate.dialect.MySQLDialect
```

> **Note**: The database `gstock` will be created automatically on first run.

### Build the Project

```bash
# Clean and compile
mvn clean compile
```

## ▶️ Running the Application

### Using Maven

```bash
mvn exec:java
```

### Using IDE (IntelliJ IDEA / Eclipse)

Run the main class: `ma.projet.test.TestApp`

## 📊 Execution Results

The test application demonstrates all functionality with formatted output:

![Execution Results](screen/exec.png)

### Sample Output

```
=== STOCK MANAGEMENT SYSTEM - TEST APPLICATION ===

1. Creating categories...
   ✓ Categories created successfully

2. Creating products...
   ✓ Products created successfully

3. Creating orders...
   ✓ Orders created successfully

4. Creating order lines...
   ✓ Order lines created successfully

======================================================================
TESTING CUSTOM QUERIES
======================================================================

TEST 1: Products by Category (Ordinateurs)
----------------------------------------------------------------------
Référence       Prix            Catégorie
----------------------------------------------------------------------
ES12            120.0 DH        Ordinateurs
AS45            250.0 DH        Ordinateurs

TEST 2: Products ordered between 01 Mars 2013 and 30 Avril 2013
----------------------------------------------------------------------
Référence       Prix            Catégorie
----------------------------------------------------------------------
ES12            120.0 DH        Ordinateurs
ZR85            100.0 DH        Imprimantes
EE85            200.0 DH        Accessoires

TEST 3: Products in Order #1 (Format as required)
----------------------------------------------------------------------
Commande : 1     Date : 14 Mars 2013
Liste des produits :
Référence       Prix            Quantité
ES12            120.0 DH        7
ZR85            100.0 DH        14
EE85            200.0 DH        5

TEST 4: Products with price > 100 DH (Named Query)
----------------------------------------------------------------------
Référence       Prix            Catégorie
----------------------------------------------------------------------
ES12            120.0 DH        Ordinateurs
EE85            200.0 DH        Accessoires
HP50            150.0 DH        Imprimantes
AS45            250.0 DH        Ordinateurs

✓ ALL TESTS COMPLETED SUCCESSFULLY!
```

## 🔍 Custom Queries

### 1. Products by Category
```java
List<Produit> produits = produitService.findByCategorie(categorie);
```

### 2. Products Ordered Between Dates
```java
List<Produit> produits = produitService.findProductsOrderedBetweenDates(startDate, endDate);
```

### 3. Products in Specific Order
```java
List<Produit> produits = produitService.findProductsByCommande(commande);
```

### 4. Products with Price > 100 DH (Named Query)
```java
List<Produit> produits = produitService.findProductsWithPriceGreaterThan100();
```

## 📝 Key Implementation Details

### Named Query Example
```java
@Entity
@NamedQuery(
    name = "Produit.findByPriceGreaterThan100",
    query = "SELECT p FROM Produit p WHERE p.prix > 100"
)
public class Produit {
    // ... entity fields
}
```

### Composite Key Implementation
```java
@Embeddable
public class LigneCommandePK implements Serializable {
    @ManyToOne
    private Produit produit;
    
    @ManyToOne
    private Commande commande;
    
    // equals() and hashCode() implemented
}
```

## 🎓 Author

**Created for**: MIAGE - Evaluation 6  
**Subject**: Gestion de Stock (Stock Management System)  
**Framework**: Hibernate ORM with MySQL

---

## 📄 License

This project is created for educational purposes as part of the MIAGE curriculum.

---

## 🤝 Contributing

This is an academic project. For suggestions or improvements, please contact the course instructor.

---

**Last Updated**: December 2025
