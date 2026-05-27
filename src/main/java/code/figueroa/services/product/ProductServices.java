package code.figueroa.services.product;

import java.util.List;
import java.util.Map;

import code.figueroa.models.producto.Producto;
import code.figueroa.models.usuario.Usuario;

public interface ProductServices {


	List<Producto> listar();
	
	Producto BusquedaPorId(Integer id);
	
	void addProduct(Producto p);

	void DeleteProduct(Integer id);
	
	void UpdeteProduct(Producto p);

	Map<String, String> productValidation(Producto p);
	
}
