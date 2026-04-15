package code.figueroa.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
// Usando patron singlenton v1

	private static Connection connection;
	private static String url = System.getenv("BDECO");
	private static String user = System.getenv("DBUSER");
	private static String psw = System.getenv("DBPSW");

	public static Connection getInstance() throws SQLException {
        System.out.println("Probando desde Conexion BD" + url);
		if (connection == null) {
			
			connection = DriverManager.getConnection(url.trim(), user, psw);
		}

		return connection;
	}

}
