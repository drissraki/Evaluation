package test;

import classes.*;
import service.*;
import java.text.SimpleDateFormat;
import java.util.List;

public class TestApp {
    public static void main(String[] args) throws Exception {
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        EmployeService empServ = new EmployeService();
        ProjetService projServ = new ProjetService();
        TacheService tacheServ = new TacheService();
        EmployeTacheService etServ = new EmployeTacheService();

        Employe e1 = new Employe(); e1.setNom("driss"); e1.setPoste("Chef de projet"); empServ.create(e1);
        Projet p1 = new Projet(); p1.setNom("Gestion de stock"); p1.setDateDebut(sdf.parse("29/06/2019")); projServ.create(p1);

        Tache t1 = new Tache(); t1.setNom("dev"); t1.setDateDebutReelle(sdf.parse("08/07/2019"));
        t1.setDateFinReelle(sdf.parse("20/08/2019")); t1.setPrix(1200); t1.setProjet(p1); tacheServ.create(t1);

        EmployeTache et1 = new EmployeTache(); et1.setEmploye(e1); et1.setTache(t1); etServ.create(et1);

        System.out.println("Tâches > 1000 DH : " + tacheServ.getTachesPrixSup1000().size());
        System.out.println("Projets de driss : " + empServ.getProjetsByEmploye(e1.getId()).size());
    }
}
