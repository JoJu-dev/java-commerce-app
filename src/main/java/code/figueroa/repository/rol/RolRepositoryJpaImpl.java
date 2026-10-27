package code.figueroa.repository.rol;

import java.util.List;

import code.figueroa.config.qualifier.RepositoryJpa;
import code.figueroa.database.JpaUtil;
import code.figueroa.models.usuario.Rol;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;

@RepositoryJpa
@ApplicationScoped
public class RolRepositoryJpaImpl implements RolRepository {
	

	@Inject 
	private JpaUtil jpa;
	@Override
	public List<Rol> findAll() {
		
	    EntityManager em = jpa.getEntityManager();
	    List<Rol> roles = em.createQuery("select r from Rol r", Rol.class).getResultList();
		return roles;
	
	}

}
