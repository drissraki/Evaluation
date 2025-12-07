package ma.projet.util;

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
                    .addAnnotatedClass(ma.projet.classes.Categorie.class)
                    .addAnnotatedClass(ma.projet.classes.Produit.class)
                    .addAnnotatedClass(ma.projet.classes.Commande.class)
                    .addAnnotatedClass(ma.projet.classes.LigneCommande.class)
                    .buildMetadata()
                    .buildSessionFactory();
        } catch (Exception e) {
            System.err.println("Échec SessionFactory: " + e);
            throw new ExceptionInInitializerError(e);
        }
    }

    public static SessionFactory getSessionFactory() {
        return SESSION_FACTORY;
    }
}
