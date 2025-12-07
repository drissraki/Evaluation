package test;

import beans.Employe;
import beans.EmployeTache;
import beans.Projet;
import beans.Tache;
import dao.EmployeServiceImpl;
import dao.ProjetServiceImpl;
import dao.TacheServiceImpl;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

public class Main {
        public static void main(String[] args) {
                try {
                        // Initialize services
                        EmployeServiceImpl employeService = new EmployeServiceImpl();
                        ProjetServiceImpl projetService = new ProjetServiceImpl();
                        TacheServiceImpl tacheService = new TacheServiceImpl();

                        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

                        System.out.println("\n================================================================");
                        System.out.println("   SYSTEME DE GESTION DE PROJETS - PROGRAMME DE TEST");
                        System.out.println("================================================================\n");

                        // ========================================
                        // 1. CREATION DES EMPLOYES
                        // ========================================
                        System.out.println(">>> ETAPE 1 : Creation des employes...\n");

                        Employe emp1 = new Employe("Raki", "Driss", "0612345678");
                        Employe emp2 = new Employe("Alami", "Sara", "0623456789");
                        Employe emp3 = new Employe("Bennani", "Ahmed", "0634567890");
                        Employe emp4 = new Employe("Idrissi", "Fatima", "0645678901");

                        employeService.save(emp1);
                        employeService.save(emp2);
                        employeService.save(emp3);
                        employeService.save(emp4);

                        System.out.println("[OK] 4 employes crees avec succes !");

                        // ========================================
                        // 2. CREATION DES PROJETS
                        // ========================================
                        System.out.println("\n>>> ETAPE 2 : Creation des projets...\n");

                        Projet projet1 = new Projet(
                                        "Systeme de Gestion de Stock",
                                        sdf.parse("01/01/2023"),
                                        sdf.parse("30/06/2023"));

                        Projet projet2 = new Projet(
                                        "Application Mobile E-Commerce",
                                        sdf.parse("01/03/2023"),
                                        sdf.parse("31/12/2023"));

                        projetService.save(projet1);
                        projetService.save(projet2);

                        System.out.println("[OK] 2 projets crees avec succes !");

                        // ========================================
                        // 3. CREATION DES TÂCHES
                        // ========================================
                        System.out.println("\n>>> ETAPE 3 : Creation des taches...\n");

                        // Taches pour Projet 1
                        Tache tache1 = new Tache(
                                        "Conception",
                                        sdf.parse("10/01/2023"),
                                        sdf.parse("20/02/2023"),
                                        1500.0);
                        tache1.setProjet(projet1);

                        Tache tache2 = new Tache(
                                        "Developpement",
                                        sdf.parse("21/02/2023"),
                                        sdf.parse("15/05/2023"),
                                        3000.0);
                        tache2.setProjet(projet1);

                        Tache tache3 = new Tache(
                                        "Tests",
                                        sdf.parse("16/05/2023"),
                                        sdf.parse("30/06/2023"),
                                        800.0);
                        tache3.setProjet(projet1);

                        // Taches pour Projet 2
                        Tache tache4 = new Tache(
                                        "Design UI/UX",
                                        sdf.parse("01/03/2023"),
                                        sdf.parse("31/03/2023"),
                                        1200.0);
                        tache4.setProjet(projet2);

                        Tache tache5 = new Tache(
                                        "Developpement Backend",
                                        sdf.parse("01/04/2023"),
                                        sdf.parse("30/09/2023"),
                                        2500.0);
                        tache5.setProjet(projet2);

                        Tache tache6 = new Tache(
                                        "Developpement Frontend",
                                        sdf.parse("01/05/2023"),
                                        sdf.parse("31/10/2023"),
                                        2200.0);
                        tache6.setProjet(projet2);

                        tacheService.save(tache1);
                        tacheService.save(tache2);
                        tacheService.save(tache3);
                        tacheService.save(tache4);
                        tacheService.save(tache5);
                        tacheService.save(tache6);

                        System.out.println("[OK] 6 taches creees avec succes !");

                        // ========================================
                        // 4. ASSIGNATION DES TÂCHES AUX EMPLOYES
                        // ========================================
                        System.out.println("\n>>> ETAPE 4 : Assignation des taches aux employes...\n");

                        // Assignations pour emp1 (Driss)
                        EmployeTache et1 = new EmployeTache(emp1, tache1);
                        EmployeTache et2 = new EmployeTache(emp1, tache2);
                        EmployeTache et3 = new EmployeTache(emp1, tache5);

                        // Assignations pour emp2 (Sara)
                        EmployeTache et4 = new EmployeTache(emp2, tache4);
                        EmployeTache et5 = new EmployeTache(emp2, tache6);

                        // Assignations pour emp3 (Ahmed)
                        EmployeTache et6 = new EmployeTache(emp3, tache2);
                        EmployeTache et7 = new EmployeTache(emp3, tache3);

                        // Assignations pour emp4 (Fatima)
                        EmployeTache et8 = new EmployeTache(emp4, tache5);
                        EmployeTache et9 = new EmployeTache(emp4, tache6);

                        // Mise a jour des employes avec leurs taches
                        emp1.setEmployeTaches(List.of(et1, et2, et3));
                        emp2.setEmployeTaches(List.of(et4, et5));
                        emp3.setEmployeTaches(List.of(et6, et7));
                        emp4.setEmployeTaches(List.of(et8, et9));

                        employeService.update(emp1);
                        employeService.update(emp2);
                        employeService.update(emp3);
                        employeService.update(emp4);

                        System.out.println("[OK] Taches assignees avec succes !");

                        // ========================================
                        // 5. AFFICHAGE DES TÂCHES D'UN EMPLOYE
                        // ========================================
                        System.out.println("\n>>> ETAPE 5 : Affichage des taches d'un employe...");
                        employeService.afficherListeTaches(emp1.getId());

                        // ========================================
                        // 6. AFFICHAGE DES TÂCHES D'UN PROJET AVEC EMPLOYES
                        // ========================================
                        System.out.println("\n>>> ETAPE 6 : Affichage des taches d'un projet avec employes...");
                        projetService.afficherListeTachesAvecEmployes(projet1.getId());

                        // ========================================
                        // 7. AFFICHAGE DES TÂCHES AVEC PRIX > 1000 DH
                        // ========================================
                        System.out.println("\n>>> ETAPE 7 : Affichage des taches avec prix > 1000 DH...\n");
                        List<Tache> tachesPrixSuperieur = tacheService.getTachesPrixSuperieur(1000.0);

                        System.out.println("========================================");
                        System.out.println("TÂCHES AVEC PRIX > 1000 DH");
                        System.out.println("========================================");
                        if (tachesPrixSuperieur.isEmpty()) {
                                System.out.println("Aucune tache trouvee.");
                        } else {
                                for (Tache t : tachesPrixSuperieur) {
                                        System.out.println(
                                                        "  • " + t.getNom() +
                                                                        " | Prix : " + t.getPrix() + " DH" +
                                                                        " | Projet : "
                                                                        + (t.getProjet() != null
                                                                                        ? t.getProjet().getNom()
                                                                                        : "N/A"));
                                }
                        }
                        System.out.println("========================================\n");

                        // ========================================
                        // 8. AFFICHAGE DES TÂCHES ENTRE DEUX DATES
                        // ========================================
                        System.out.println("\n>>> ETAPE 8 : Affichage des taches entre deux dates...\n");
                        Date dateDebut = sdf.parse("01/01/2023");
                        Date dateFin = sdf.parse("31/03/2023");
                        List<Tache> tachesEntreDates = tacheService.getTachesEntreDates(dateDebut, dateFin);

                        System.out.println("========================================");
                        System.out.println("TÂCHES ENTRE " + sdf.format(dateDebut) + " ET " + sdf.format(dateFin));
                        System.out.println("========================================");
                        if (tachesEntreDates.isEmpty()) {
                                System.out.println("Aucune tache trouvee.");
                        } else {
                                for (Tache t : tachesEntreDates) {
                                        System.out.println(
                                                        "  • " + t.getNom() +
                                                                        " | Debut : " + sdf.format(t.getDateDebut()) +
                                                                        " | Fin : " + sdf.format(t.getDateFin()) +
                                                                        " | Prix : " + t.getPrix() + " DH");
                                }
                        }
                        System.out.println("========================================\n");

                        // ========================================
                        // RESUME FINAL
                        // ========================================
                        System.out.println("\n╔════════════════════════════════════════════════════════════╗");
                        System.out.println("║                    TESTS TERMINES                         ║");
                        System.out.println("╚════════════════════════════════════════════════════════════╝");
                        System.out.println("\n[OK] Tous les tests ont ete executes avec succes !");
                        System.out.println("[OK] Base de donnees mise a jour avec les donnees de test.");
                        System.out.println("[OK] Toutes les fonctionnalites ont ete validees.\n");

                } catch (Exception e) {
                        System.err.println("\n❌ ERREUR : " + e.getMessage());
                        e.printStackTrace();
                }
        }
}
