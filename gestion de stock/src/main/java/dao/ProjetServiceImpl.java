package dao;

import beans.Projet;
import beans.Tache;
import beans.EmployeTache;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;
import util.HibernateUtil;

import java.util.List;

public class ProjetServiceImpl implements ProjetService {

    @Override
    public Projet save(Projet projet) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        try {
            session.persist(projet);
            tx.commit();
            return projet;
        } catch (Exception e) {
            tx.rollback();
            throw e;
        } finally {
            session.close();
        }
    }

    @Override
    public Projet update(Projet projet) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        try {
            session.merge(projet);
            tx.commit();
            return projet;
        } catch (Exception e) {
            tx.rollback();
            throw e;
        } finally {
            session.close();
        }
    }

    @Override
    public void delete(Projet projet) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        try {
            session.remove(projet);
            tx.commit();
        } catch (Exception e) {
            tx.rollback();
            throw e;
        } finally {
            session.close();
        }
    }

    @Override
    public Projet findById(Long id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Projet projet = session.get(Projet.class, id);
        session.close();
        return projet;
    }

    @Override
    public List<Projet> findAll() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        List<Projet> projets = session.createQuery("from Projet", Projet.class).list();
        session.close();
        return projets;
    }

    @Override
    public void afficherListeTachesAvecEmployes(Long projetId) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            // Step 1: Load project with tasks only (avoid multiple bag fetch)
            String hql = "select distinct p from Projet p " +
                    "left join fetch p.taches " +
                    "where p.id = :id";
            Query<Projet> query = session.createQuery(hql, Projet.class);
            query.setParameter("id", projetId);
            Projet projet = query.uniqueResult();

            if (projet == null) {
                System.out.println("Aucun projet trouvé avec l'ID " + projetId);
                return;
            }

            System.out.println("\n========================================");
            System.out.println("LISTE DES TÂCHES DU PROJET");
            System.out.println("========================================");
            System.out.println("Projet : " + projet.getNom());
            System.out.println("Période : " + projet.getDateDebut() + " -> " + projet.getDateFin());
            System.out.println("----------------------------------------");

            if (projet.getTaches() == null || projet.getTaches().isEmpty()) {
                System.out.println("Aucune tâche dans ce projet.");
            } else {
                // Step 2: For each task, load employee assignments separately
                for (Tache tache : projet.getTaches()) {
                    // Load task with employee assignments
                    String tacheHql = "select distinct t from Tache t " +
                            "left join fetch t.employeTaches et " +
                            "left join fetch et.employe " +
                            "where t.id = :tacheId";
                    Query<Tache> tacheQuery = session.createQuery(tacheHql, Tache.class);
                    tacheQuery.setParameter("tacheId", tache.getId());
                    Tache tacheWithEmployes = tacheQuery.uniqueResult();

                    System.out.println("\n  Tâche : " + tacheWithEmployes.getNom());
                    System.out.println(
                            "  Période : " + tacheWithEmployes.getDateDebut() + " -> " + tacheWithEmployes.getDateFin());
                    System.out.println("  Prix : " + tacheWithEmployes.getPrix() + " DH");

                    if (tacheWithEmployes.getEmployeTaches() != null
                            && !tacheWithEmployes.getEmployeTaches().isEmpty()) {
                        System.out.println("  Employés assignés :");
                        for (EmployeTache et : tacheWithEmployes.getEmployeTaches()) {
                            System.out.println(
                                    "    - " + et.getEmploye().getNom() + " " + et.getEmploye().getPrenom() +
                                            " (Tél: " + et.getEmploye().getTelephone() + ")");
                        }
                    } else {
                        System.out.println("  Aucun employé assigné.");
                    }
                }
            }
            System.out.println("\n========================================\n");
        } finally {
            session.close();
        }
    }
}
