package util;

import org.hibernate.SessionFactory;
import org.hibernate.boot.MetadataSources;
import org.hibernate.boot.registry.StandardServiceRegistry;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;

import java.util.Properties;

public class HibernateUtil {
    private static final SessionFactory SESSION_FACTORY = build();

    private static SessionFactory build() {
        try {
            Properties props = new Properties();
            props.load(Thread.currentThread()
                    .getContextClassLoader()
                    .getResourceAsStream("application.properties"));

            StandardServiceRegistry registry = new StandardServiceRegistryBuilder()
                    .applySettings(props)
                    .build();

            return new MetadataSources(registry)
                    .addAnnotatedClass(classes.Employe.class)
                    .addAnnotatedClass(classes.Projet.class)
                    .addAnnotatedClass(classes.Tache.class)
                    .addAnnotatedClass(classes.EmployeTache.class)
                    .buildMetadata()
                    .buildSessionFactory();
        } catch (Exception e) {
            System.err.println("Échec SessionFactory: " + e);
            throw new ExceptionInInitializerError(e);
        }
    }

    public static SessionFactory getSessionFactory() { return SESSION_FACTORY; }
}
