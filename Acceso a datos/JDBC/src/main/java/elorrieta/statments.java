package elorrieta;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class statments {

    public static void main(String[] args) {

        try {
            Connection conn = connexion.conn();

            String q1 = "SELECT * FROM departamentos";

            String q2 = "SELECT apellido, oficio, salario "
                      + "FROM empleados WHERE dept_no = 10";

            String q3 = "SELECT apellido, salario, dnombre "
                      + "FROM empleados e "
                      + "JOIN departamentos d ON e.dept_no = d.dept_no "
                      + "WHERE salario = (SELECT MAX(salario) FROM empleados)";

            Statement comando = conn.createStatement();

            
            System.out.println("1. Departamentos");

            ResultSet rs1 = comando.executeQuery(q1);

            while (rs1.next()) {

                System.out.println(rs1.getInt("dept_no"));
                System.out.println(rs1.getString("dnombre"));
                System.out.println(rs1.getString("loc"));
            }

            rs1.close();

          
            System.out.println("2. Empleados del departamento 10");

            ResultSet rs2 = comando.executeQuery(q2);

            while (rs2.next()) {

                System.out.println(rs2.getString("apellido"));
                System.out.println(rs2.getString("oficio"));
                System.out.println(rs2.getDouble("salario"));
            }

            rs2.close();

         
            System.out.println("3. Empleado con máximo salario");

            ResultSet rs3 = comando.executeQuery(q3);

            while (rs3.next()) {

                System.out.println(rs3.getString("apellido"));
                System.out.println(rs3.getDouble("salario"));
                System.out.println(rs3.getString("dnombre"));
            }

            rs3.close();
            comando.close();
            conn.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}