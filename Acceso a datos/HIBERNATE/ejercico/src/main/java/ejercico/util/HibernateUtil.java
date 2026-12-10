package ejercico.util;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class HibernateUtil {
	
	private static final SessionFactory sessionFactory = construir();

	private static SessionFactory construir() {
		try {
			return new Configuration().configure().buildSessionFactory();
		} catch (Throwable ex) {
			
			System.err.println("Error al crear el SessionFactory: " + ex);
			throw new ExceptionInInitializerError(ex);
		}
	}

	public static SessionFactory getSessionFactory() {
		return sessionFactory;
	}

	public static void cerrar() {
		sessionFactory.close();
	}
}
