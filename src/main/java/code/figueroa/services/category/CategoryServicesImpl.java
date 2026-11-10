package code.figueroa.services.category;


import java.util.ArrayList;
import java.util.List;

import code.figueroa.config.qualifier.RepositoryJpa;
import code.figueroa.models.producto.Categoria;
import code.figueroa.repository.category.CategoryRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class CategoryServicesImpl implements CategoryServices {

	
	@Inject
	@RepositoryJpa
	private CategoryRepository repo;
	
	
	@Override
	public List<Categoria> findAll() {
		List<Categoria> cList = new ArrayList<Categoria>();
	
			cList = repo.findAll();
			
		return cList;
	}

}
