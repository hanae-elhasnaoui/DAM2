package util;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;

import modelo.Empleados;
public class Consulta {

	public static void main(String[] args) {
		mostrarempleados();

	}

	public static void mostrarempleados() {
		SessionFactory sesion = HibernateUtil.getSessionFactory();

		Session session = sesion.openSession();

		String hql = "from Empleados e where e.departamentos.deptNo = 10";
		Query<Empleados> q = session.createQuery(hql, Empleados.class);
		List<Empleados> filas = q.list();
		for (int i = 0; i < filas.size(); i++) {
			Empleados e = (Empleados) filas.get(i);
			System.out.println(e.getApellido()+" |  "+e.getOficio()+" |  "+e.getSalario());

		}
		session.close();
		sesion.close();
	}

}
