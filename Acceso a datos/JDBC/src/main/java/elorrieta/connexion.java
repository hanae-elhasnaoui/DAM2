package elorrieta;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class connexion {
	private static Connection  con;
	
	public static Connection conn() {
		
		String ip="192.168.222.133";
		String port="3306";
		String db="db1";
		String url="jdbc:mysql://"+ip+":"+port+"/"+db;
		String usr="admin";
		String pswd="1234";
		try {
			con=DriverManager.getConnection(url, usr, pswd);
			System.out.println("connectada con exito a db");

		} catch (SQLException e) {
			System.out.println("error al connectar con db");
			e.printStackTrace();
		}
		return con;
		
	}

}
