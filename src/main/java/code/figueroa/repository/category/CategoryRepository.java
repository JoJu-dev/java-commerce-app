package code.figueroa.repository.category;

import java.util.List;

import code.figueroa.models.producto.Categoria;

public interface CategoryRepository {

	
	List<Categoria> findAll();
	
}
