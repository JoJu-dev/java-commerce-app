package code.figueroa.database;

import java.sql.SQLException;

import javax.sql.DataSource;

import org.apache.commons.dbcp2.BasicDataSource;

import code.figueroa.config.qualifier.TestDB;
import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.inject.Produces;


@TestDB
@ApplicationScoped
public class DBPoolTest {
	
	private static BasicDataSource pool;
	private static String URL = System.getenv("TESTECOJAVA");
	private static String PSW =System.getenv("TESTPSW");
	private static String USER=System.getenv("TESTUSER");
	
	
	@PostConstruct
	public void init() {
      
	    	pool =  new BasicDataSource();
			pool.setUrl(URL);
			pool.setUsername(USER);
			pool.setPassword(PSW);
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



