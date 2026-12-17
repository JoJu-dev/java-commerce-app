package code.figueroa.services.product;

import java.util.List;
import java.util.Map;

import code.figueroa.dto.request.ProductoDTO;
import code.figueroa.models.producto.Producto;

public interface ProductServices {


	List<Producto> listar();
	
	Producto BusquedaPorId(Integer id);
	
	void addProduct(ProductoDTO p);

	void DeleteProduct(Integer id);
	
	Producto BusquedaPorSKU(String sku);
	
	void UpdeteProduct(ProductoDTO p);
	
	void AddStock(String sku,Integer nuevoStock);

	Map<String, String> productValidationSave(ProductoDTO p);
	
	Map<String, String> productValidationUpdate(ProductoDTO p);
	
}
