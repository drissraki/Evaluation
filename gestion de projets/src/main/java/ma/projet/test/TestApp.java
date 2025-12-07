package ma.projet.test;

import ma.projet.classes.*;
import ma.projet.service.*;
import ma.projet.util.HibernateUtil;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

public class TestApp {

    private static final SimpleDateFormat dateFormat = new SimpleDateFormat("dd MMMM yyyy");

    public static void main(String[] args) {
        // Initialize services
        CategorieService categorieService = new CategorieService();
        ProduitService produitService = new ProduitService();
        CommandeService commandeService = new CommandeService();
        LigneCommandeService ligneCommandeService = new LigneCommandeService();

        System.out.println("=== STOCK MANAGEMENT SYSTEM - TEST APPLICATION ===\n");

        try {
            // 1. Create Categories
            System.out.println("1. Creating categories...");
            Categorie catOrdinateurs = new Categorie("ORD", "Ordinateurs");
            Categorie catImprimantes = new Categorie("IMP", "Imprimantes");
            Categorie catAccessoires = new Categorie("ACC", "Accessoires");

            categorieService.create(catOrdinateurs);
            categorieService.create(catImprimantes);
            categorieService.create(catAccessoires);
            System.out.println("   ✓ Categories created successfully\n");

            // 2. Create Products
            System.out.println("2. Creating products...");
            Produit p1 = new Produit("ES12", 120.0, catOrdinateurs);
            Produit p2 = new Produit("ZR85", 100.0, catImprimantes);
            Produit p3 = new Produit("EE85", 200.0, catAccessoires);
            Produit p4 = new Produit("HP50", 150.0, catImprimantes);
            Produit p5 = new Produit("DL30", 80.0, catAccessoires);
            Produit p6 = new Produit("AS45", 250.0, catOrdinateurs);

            produitService.create(p1);
            produitService.create(p2);
            produitService.create(p3);
            produitService.create(p4);
            produitService.create(p5);
            produitService.create(p6);
            System.out.println("   ✓ Products created successfully\n");

            // 3. Create Orders
            System.out.println("3. Creating orders...");
            Date date1 = dateFormat.parse("14 Mars 2013");
            Date date2 = dateFormat.parse("20 Avril 2013");
            Date date3 = dateFormat.parse("10 Mai 2013");

            Commande cmd1 = new Commande(date1);
            Commande cmd2 = new Commande(date2);
            Commande cmd3 = new Commande(date3);

            commandeService.create(cmd1);
            commandeService.create(cmd2);
            commandeService.create(cmd3);
            System.out.println("   ✓ Orders created successfully\n");

            // 4. Create Order Lines
            System.out.println("4. Creating order lines...");
            // Order 1 (14 Mars 2013)
            ligneCommandeService.create(new LigneCommande(p1, cmd1, 7));
            ligneCommandeService.create(new LigneCommande(p2, cmd1, 14));
            ligneCommandeService.create(new LigneCommande(p3, cmd1, 5));

            // Order 2 (20 Avril 2013)
            ligneCommandeService.create(new LigneCommande(p4, cmd2, 3));
            ligneCommandeService.create(new LigneCommande(p5, cmd2, 10));

            // Order 3 (10 Mai 2013)
            ligneCommandeService.create(new LigneCommande(p1, cmd3, 2));
            ligneCommandeService.create(new LigneCommande(p6, cmd3, 8));
            System.out.println("   ✓ Order lines created successfully\n");

            System.out.println("\n" + "=".repeat(70));
            System.out.println("TESTING CUSTOM QUERIES");
            System.out.println("=".repeat(70) + "\n");

            // Test 1: Products by Category
            System.out.println("TEST 1: Products by Category (Ordinateurs)");
            System.out.println("-".repeat(70));
            List<Produit> produitsOrdinateurs = produitService.findByCategorie(catOrdinateurs);
            if (produitsOrdinateurs != null && !produitsOrdinateurs.isEmpty()) {
                System.out.printf("%-15s %-15s %-15s%n", "Référence", "Prix", "Catégorie");
                System.out.println("-".repeat(70));
                for (Produit p : produitsOrdinateurs) {
                    System.out.printf("%-15s %-15s %-15s%n",
                            p.getReference(),
                            p.getPrix() + " DH",
                            p.getCategorie().getLibelle());
                }
            }
            System.out.println();

            // Test 2: Products ordered between dates
            System.out.println("TEST 2: Products ordered between 01 Mars 2013 and 30 Avril 2013");
            System.out.println("-".repeat(70));
            Date startDate = dateFormat.parse("01 Mars 2013");
            Date endDate = dateFormat.parse("30 Avril 2013");
            List<Produit> produitsBetweenDates = produitService.findProductsOrderedBetweenDates(startDate, endDate);
            if (produitsBetweenDates != null && !produitsBetweenDates.isEmpty()) {
                System.out.printf("%-15s %-15s %-15s%n", "Référence", "Prix", "Catégorie");
                System.out.println("-".repeat(70));
                for (Produit p : produitsBetweenDates) {
                    System.out.printf("%-15s %-15s %-15s%n",
                            p.getReference(),
                            p.getPrix() + " DH",
                            p.getCategorie().getLibelle());
                }
            }
            System.out.println();

            // Test 3: Products in a specific order (formatted as required)
            System.out.println("TEST 3: Products in Order #" + cmd1.getId() + " (Format as required)");
            System.out.println("-".repeat(70));
            Commande commandeToDisplay = commandeService.getById(cmd1.getId());
            if (commandeToDisplay != null) {
                System.out.println("Commande : " + commandeToDisplay.getId() +
                        "     Date : " + dateFormat.format(commandeToDisplay.getDate()));
                System.out.println("Liste des produits :");
                System.out.printf("%-15s %-15s %-15s%n", "Référence", "Prix", "Quantité");

                // Get order lines for this order
                List<LigneCommande> lignesCommande = ligneCommandeService.getAll();
                if (lignesCommande != null) {
                    for (LigneCommande lc : lignesCommande) {
                        if (lc.getCommande().getId() == commandeToDisplay.getId()) {
                            System.out.printf("%-15s %-15s %-15s%n",
                                    lc.getProduit().getReference(),
                                    lc.getProduit().getPrix() + " DH",
                                    lc.getQuantite());
                        }
                    }
                }
            }
            System.out.println();

            // Test 4: Products with price > 100 DH (using named query)
            System.out.println("TEST 4: Products with price > 100 DH (Named Query)");
            System.out.println("-".repeat(70));
            List<Produit> produitsExpensifs = produitService.findProductsWithPriceGreaterThan100();
            if (produitsExpensifs != null && !produitsExpensifs.isEmpty()) {
                System.out.printf("%-15s %-15s %-15s%n", "Référence", "Prix", "Catégorie");
                System.out.println("-".repeat(70));
                for (Produit p : produitsExpensifs) {
                    System.out.printf("%-15s %-15s %-15s%n",
                            p.getReference(),
                            p.getPrix() + " DH",
                            p.getCategorie().getLibelle());
                }
            }
            System.out.println();

            // Display all categories
            System.out.println("\n" + "=".repeat(70));
            System.out.println("ALL CATEGORIES IN DATABASE");
            System.out.println("=".repeat(70));
            List<Categorie> allCategories = categorieService.getAll();
            if (allCategories != null) {
                System.out.printf("%-10s %-15s %-30s%n", "ID", "Code", "Libellé");
                System.out.println("-".repeat(70));
                for (Categorie c : allCategories) {
                    System.out.printf("%-10s %-15s %-30s%n", c.getId(), c.getCode(), c.getLibelle());
                }
            }
            System.out.println();

            // Display all products
            System.out.println("=".repeat(70));
            System.out.println("ALL PRODUCTS IN DATABASE");
            System.out.println("=".repeat(70));
            List<Produit> allProducts = produitService.getAll();
            if (allProducts != null) {
                System.out.printf("%-10s %-15s %-15s %-20s%n", "ID", "Référence", "Prix", "Catégorie");
                System.out.println("-".repeat(70));
                for (Produit p : allProducts) {
                    System.out.printf("%-10s %-15s %-15s %-20s%n",
                            p.getId(),
                            p.getReference(),
                            p.getPrix() + " DH",
                            p.getCategorie().getLibelle());
                }
            }
            System.out.println();

            System.out.println("\n" + "=".repeat(70));
            System.out.println("✓ ALL TESTS COMPLETED SUCCESSFULLY!");
            System.out.println("=".repeat(70));

        } catch (Exception e) {
            System.err.println("Error during testing: " + e.getMessage());
            e.printStackTrace();
        } finally {
            // Close SessionFactory
            HibernateUtil.getSessionFactory().close();
        }
    }
}
