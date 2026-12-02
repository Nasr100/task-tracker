package main.java.taskTracker;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class HybernateUtil {
    private  static final SessionFactory sessionFactory;
    static {
        try {
            sessionFactory = new Configuration().configure().buildSessionFactory();
        } catch (Throwable ex) {
            throw new ExceptionInInitializerError(ex);
        }
    }

    public static SessionFactory getSessionFactory() {
        return sessionFactory;
    }
}
