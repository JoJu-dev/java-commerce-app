package code.figueroa.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import org.apache.commons.dbcp2.BasicDataSource;

public class TestDataBaseConfig {

	
	private static String URL = System.getenv("TESTECOJAVA");
	private static String PSW =System.getenv("TESTPSW");
	private static String USER=System.getenv("TESTUSER");
	//private static Connection conn;
	private static BasicDataSource pool;
	/*
	  private static BasicDataSource pool;
	   
	   	
	public static Connection getConnectionTest() throws SQLException {
			if( pool == null) {
			    pool = New  BasicDataSource();
			    pool.serUrl(URL)
			    pool.setUsername(USER);
			    pool.setPassword(PSW);
			    pool.setInitialSize(3);
			    pool.setMinIdle(3) // minimo de conexines esperando a ser utilizadas
			    pool.serMaxIdle(8) // esperando a ser utilizadas
			    pool.setMaxTotal(8); // Maximas conexiones esperando a ser conextadas
			}
		
		return conn;
	}
	   
	   
	   
	 * */
	
	
	public static BasicDataSource getInstance() throws SQLException {
			   // conn = DriverManager.getConnection(URL,USER,PSW);
		
		if(pool == null) {
			pool = new BasicDataSource();
			pool.setUrl(URL);
			pool.setUsername(USER);
			pool.setPassword(PSW);
			pool.setInitialSize(3);
			pool.setMinIdle(3);
			pool.setMaxIdle(8);
			pool.setMaxTotal(8);
		}
		
		return pool;
	}
	
	public static Connection getConnectionTest() throws SQLException {
		return getInstance().getConnection();
	}
}
