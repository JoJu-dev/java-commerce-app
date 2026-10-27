package code.figueroa.database;

import java.util.HashMap;
import java.util.Map;


import jakarta.annotation.PreDestroy;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.context.RequestScoped;
import jakarta.enterprise.inject.Produces;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

@ApplicationScoped
public class JpaUtil {


	
	private static  final Map<String, Object> properties = new HashMap<>();
	
	static {
		properties.put("jakarta.persistence.jdbc.url",System.getenv("BDECO"));

		properties.put("jakarta.persistence.jdbc.user", System.getenv("DBUSER"));

		properties.put("jakarta.persistence.jdbc.password", System.getenv("DBPSW"));
			
	}
	
	
    private static final EntityManagerFactory entityManagerFactory = buildEntityManagerFactory();

    private static EntityManagerFactory buildEntityManagerFactory() {
  	
       return Persistence.createEntityManagerFactory("ecomerceJPA",properties);
    }

 
    public static EntityManager getEntityManager() {
        return entityManagerFactory.createEntityManager();
    }
     
	    @Produces
	    @RequestScoped
	    public  EntityManager beanEntity() {
	    	
	    	return JpaUtil.getEntityManager(); 
	    }
	    
		@PreDestroy
		public void close() {
			if (entityManagerFactory.isOpen()) {
				entityManagerFactory.close();
			}
		}


	
	  }

