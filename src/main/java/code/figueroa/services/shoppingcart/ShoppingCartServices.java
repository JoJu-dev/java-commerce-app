package code.figueroa.services.shoppingcart;

import java.util.List;
import java.util.Map;

import code.figueroa.models.carrito.ItemCarrito;

public interface ShoppingCartServices {

	void addItem(ItemCarrito item);

	ItemCarrito findItemSKU(ItemCarrito item);
	
	ItemCarrito findItemID(ItemCarrito item);
	
	void deleteItemSku(ItemCarrito item);

	void deleteItemsSku(List<String> listSKUItem);

	void updateCantidadCarrito(Integer ID, Integer cantidad);
	
	Integer cantidadProdctosPorItem();
	
    Map<String, String> cartValidation(ItemCarrito item);
    
    Map<String, String> cartValidation(Integer id);

}
