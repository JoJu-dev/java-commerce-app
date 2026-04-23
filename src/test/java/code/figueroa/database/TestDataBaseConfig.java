package code.figueroa.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class TestDataBaseConfig {

	
	private static String URL = System.getenv("TESTECOJAVA");
	private static String PSW =System.getenv("TESTPSW");
	private static String USER=System.getenv("TESTUSER");
	private static Connection conn;
	
	public static Connection getConnectionTest() throws SQLException {
		
		System.out.println("connexion " + URL);
			if( conn == null) {
			    conn = DriverManager.getConnection(URL,USER,PSW);
			}
		
		return conn;
	}
	
}
