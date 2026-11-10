package code.figueroa.repository.category;

import java.util.List;

import code.figueroa.config.qualifier.RepositoryJpa;
import code.figueroa.database.JpaUtil;
import code.figueroa.models.producto.Categoria;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;

@ApplicationScoped
@RepositoryJpa
public class CategoryRepositoryJpaImpl  implements CategoryRepository{
	
	@Inject
	private JpaUtil util;

	@Override
	public List<Categoria> findAll() {
		EntityManager em = util.getEntityManager();
		List<Categoria> lista = em.createQuery("SELECT c FROM Categoria c",Categoria.class).getResultList();
		return lista;
	}
	
	
	
	

}
