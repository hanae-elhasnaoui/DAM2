import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;

import ejercico.modelo.Departamento;
import ejercico.modelo.Empleado;
import ejercico.util.HibernateUtil;

public class APP {
	public static void main(String[] args) {
		insertar();
	}
	public static void seleccionar() {
		 try (Session session = HibernateUtil.getSessionFactory().openSession()) {
		 Empleado e = session.get(Empleado.class, 1);
		 if (e != null) {
		 System.out.println("Encontrado: " + e);
		 } else {
		 System.out.println("No existe el empleado");
		 }
	
		 List<Empleado> lista = session
		 .createQuery("from Empleado", Empleado.class)
		 .list();
		 for (Empleado emp : lista) {
		 System.out.println(emp);
		 }
		 }
		}
	public static void insertar() {
		try {
			Session session = HibernateUtil.getSessionFactory().openSession() ;
			Transaction tx = session.beginTransaction();
			try {
				Departamento dep = new Departamento("Informática");
				session.persist(dep);
				Empleado e1 = new Empleado("Ana López", 2100.0, dep);
				Empleado e2 = new Empleado("Luis Pérez", 1850.5, dep);
				session.persist(e1);
				session.persist(e2);
				tx.commit();
				System.out.println("Insertado empleado con id " + e1.getId());
			} catch (Exception ex) {
				tx.rollback();
				ex.printStackTrace();
			}
		}catch (Exception ex) {
			ex.printStackTrace();
		}
	}
}
