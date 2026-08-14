package code.figueroa.database;

import java.sql.SQLException;

import javax.sql.DataSource;

import org.apache.commons.dbcp2.BasicDataSource;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.inject.Produces;


@ApplicationScoped
public class DBConnection {

	private static BasicDataSource pool;
	private static String url = System.getenv("BDECO");
	private static String user = System.getenv("DBUSER");
	private static String psw = System.getenv("DBPSW");

	
	@PostConstruct
	public void init() {
      
	    	pool =  new BasicDataSource();
			pool.setUrl(url);
			pool.setUsername(user);
			pool.setPassword(psw);
			pool.setInitialSize(3);
			pool.setMinIdle(3);
			pool.setMaxIdle(8);
			pool.setMaxTotal(8);
		
	}
	
	@Produces
	@ApplicationScoped
	public DataSource getdataSource() {
	      return pool;	
	}
	
	@PreDestroy
	 public void cerrarPool() {
        if (pool != null) {
            try {
				pool.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
        }
    }
	
}
