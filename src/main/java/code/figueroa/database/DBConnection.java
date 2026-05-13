package code.figueroa.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import org.apache.commons.dbcp2.BasicDataSource;

public class DBConnection {
// Usando patron singlenton v3 Pool

	//private static Connection connection;
	private static BasicDataSource pool;
	private static String url = System.getenv("BDECO");
	private static String user = System.getenv("DBUSER");
	private static String psw = System.getenv("DBPSW");

	private static BasicDataSource getInstance() throws SQLException {
        
		if (pool == null) {
		
			pool =  new BasicDataSource();
			pool.setUrl(url);
			pool.setUsername(user);
			pool.setPassword(psw);
			pool.setInitialSize(3);
			pool.setMinIdle(3);
			pool.setMaxIdle(8);
			pool.setMaxTotal(8);
		}

		return pool;
	}
	
	
	public static Connection getConnection() throws SQLException {
		return getInstance().getConnection();
	}

}
