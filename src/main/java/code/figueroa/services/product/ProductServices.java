package code.figueroa.services.product;

import java.util.List;
import java.util.Map;

import code.figueroa.dto.request.ProductoDAO;
import code.figueroa.models.producto.Producto;

public interface ProductServices {


	List<Producto> listar();
	
	Producto BusquedaPorId(Integer id);
	
	void addProduct(ProductoDAO p);

	void DeleteProduct(Integer id);
	
	void UpdeteProduct(ProductoDAO p);

	Map<String, String> productValidation(Producto p);
	
}
