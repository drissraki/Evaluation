package dao;

import beans.Employe;
import beans.EmployeTache;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;
import util.HibernateUtil;

import java.util.List;

public class EmployeServiceImpl implements EmployeService {

    @Override
    public Employe save(Employe employe) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        try {
            session.persist(employe);
            tx.commit();
            return employe;
        } catch (Exception e) {
            tx.rollback();
            throw e;
        } finally {
            session.close();
        }
    }

    @Override
    public Employe update(Employe employe) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        try {
            session.merge(employe);
            tx.commit();
            return employe;
        } catch (Exception e) {
            tx.rollback();
            throw e;
        } finally {
            session.close();
        }
    }

    @Override
    public void delete(Employe employe) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        try {
            session.remove(employe);
            tx.commit();
        } catch (Exception e) {
            tx.rollback();
            throw e;
        } finally {
            session.close();
        }
    }

    @Override
    public Employe findById(Long id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Employe employe = session.get(Employe.class, id);
        session.close();
        return employe;
    }

    @Override
    public List<Employe> findAll() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        List<Employe> employes = session.createQuery("from Employe", Employe.class).list();
        session.close();
        return employes;
    }

    @Override
    public void afficherListeTaches(Long employeId) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            // Utiliser une jointure FETCH pour éviter LazyInitializationException
            String hql = "select distinct e from Employe e " +
                    "left join fetch e.employeTaches et " +
                    "left join fetch et.tache t " +
                    "left join fetch t.projet " +
                    "where e.id = :id";
            Query<Employe> query = session.createQuery(hql, Employe.class);
            query.setParameter("id", employeId);
            Employe employe = query.uniqueResult();

            if (employe == null) {
                System.out.println("Aucun employé trouvé avec l'ID " + employeId);
                return;
            }

            System.out.println("\n========================================");
            System.out.println("LISTE DES TÂCHES POUR L'EMPLOYÉ");
            System.out.println("========================================");
            System.out.println("Employé : " + employe.getNom() + " " + employe.getPrenom());
            System.out.println("Téléphone : " + employe.getTelephone());
            System.out.println("----------------------------------------");

            if (employe.getEmployeTaches() == null || employe.getEmployeTaches().isEmpty()) {
                System.out.println("Aucune tâche assignée.");
            } else {
                System.out.println("Tâches assignées :");
                for (EmployeTache et : employe.getEmployeTaches()) {
                    System.out.println(
                            "  • Tâche : " + et.getTache().getNom() +
                                    " | Projet : "
                                    + (et.getTache().getProjet() != null ? et.getTache().getProjet().getNom() : "N/A") +
                                    " | Début : " + et.getTache().getDateDebut() +
                                    " | Fin : " + et.getTache().getDateFin() +
                                    " | Prix : " + et.getTache().getPrix() + " DH");
                }
            }
            System.out.println("========================================\n");
        } finally {
            session.close();
        }
    }
}
