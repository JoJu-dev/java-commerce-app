package code.figueroa.repository.product;

import code.figueroa.models.producto.Producto;
import code.figueroa.repository.AbstractRepository;

public interface ProductRepository extends AbstractRepository<Producto> {
	
	Producto findSKU(String sku);
	
	void addStock(String sku, Integer cantidad);

}
