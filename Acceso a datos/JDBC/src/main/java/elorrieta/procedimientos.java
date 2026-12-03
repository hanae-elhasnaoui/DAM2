package elorrieta;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;

public class procedimientos {

	public static void main(String[] args) {
		/**
		 * DELIMITER //
		 * 
		 * CREATE PROCEDURE mostrarDepartamentos() BEGIN SELECT * FROM departamentos;
		 * END //
		 * 
		 * CREATE PROCEDURE mostrarEmpleados10() BEGIN SELECT apellido, oficio, salario
		 * FROM empleados WHERE dept_no = 10; END //
		 * 
		 * CREATE PROCEDURE mostrarMaxSalario() BEGIN SELECT apellido, salario, dnombre
		 * FROM empleados e JOIN departamentos d ON e.dept_no = d.dept_no WHERE salario
		 * = (SELECT MAX(salario) FROM empleados); END //
		 * 
		 * DELIMITER ;
		 */

		try {

			Connection conn = connexion.conn();


			System.out.println("1. Departamentos");

			CallableStatement cs1 = conn.prepareCall("{call mostrarDepartamentos()}");

			ResultSet rs1 = cs1.executeQuery();

			while (rs1.next()) {

				System.out.println(
						rs1.getInt("dept_no") + " | " + rs1.getString("dnombre") + " | " + rs1.getString("loc"));
			}

			rs1.close();
			cs1.close();


			System.out.println("2. Empleados del departamento 10");

			CallableStatement cs2 = conn.prepareCall("{call mostrarEmpleados10()}");

			ResultSet rs2 = cs2.executeQuery();

			while (rs2.next()) {

				System.out.println(
						rs2.getString("apellido") + " | " + rs2.getString("oficio") + " | " + rs2.getDouble("salario"));
			}

			rs2.close();
			cs2.close();


			System.out.println("3. Empleado con máximo salario");

			CallableStatement cs3 = conn.prepareCall("{call mostrarMaxSalario()}");

			ResultSet rs3 = cs3.executeQuery();

			while (rs3.next()) {

				System.out.println(rs3.getString("apellido") + " | " + rs3.getDouble("salario") + " | "
						+ rs3.getString("dnombre"));
			}

			rs3.close();
			cs3.close();

			conn.close();

		} catch (Exception e) {

			e.printStackTrace();
		}
	}

}
