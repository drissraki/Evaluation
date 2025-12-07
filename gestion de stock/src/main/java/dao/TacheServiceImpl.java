package dao;

import beans.Tache;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;
import util.HibernateUtil;

import java.util.Date;
import java.util.List;

public class TacheServiceImpl implements TacheService {

    @Override
    public Tache save(Tache tache) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        try {
            session.persist(tache);
            tx.commit();
            return tache;
        } catch (Exception e) {
            tx.rollback();
            throw e;
        } finally {
            session.close();
        }
    }

    @Override
    public Tache update(Tache tache) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        try {
            session.merge(tache);
            tx.commit();
            return tache;
        } catch (Exception e) {
            tx.rollback();
            throw e;
        } finally {
            session.close();
        }
    }

    @Override
    public void delete(Tache tache) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        try {
            session.remove(tache);
            tx.commit();
        } catch (Exception e) {
            tx.rollback();
            throw e;
        } finally {
            session.close();
        }
    }

    @Override
    public Tache findById(Long id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Tache tache = session.get(Tache.class, id);
        session.close();
        return tache;
    }

    @Override
    public List<Tache> findAll() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        List<Tache> taches = session.createQuery("from Tache", Tache.class).list();
        session.close();
        return taches;
    }

    @Override
    public List<Tache> getTachesPrixSuperieur(double prix) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            String hql = "from Tache t where t.prix > :prix order by t.prix desc";
            Query<Tache> query = session.createQuery(hql, Tache.class);
            query.setParameter("prix", prix);
            return query.list();
        } finally {
            session.close();
        }
    }

    @Override
    public List<Tache> getTachesEntreDates(Date start, Date end) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            String hql = "from Tache t where t.dateDebut between :start and :end order by t.dateDebut";
            Query<Tache> query = session.createQuery(hql, Tache.class);
            query.setParameter("start", start);
            query.setParameter("end", end);
            return query.list();
        } finally {
            session.close();
        }
    }
}
