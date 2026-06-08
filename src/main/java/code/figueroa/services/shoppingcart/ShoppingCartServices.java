package code.figueroa.services.shoppingcart;

import java.util.List;

import code.figueroa.models.carrito.ItemCarrito;

public interface ShoppingCartServices {

	void addItem(ItemCarrito item);

	//Carrito findAll();

	ItemCarrito findItemSKU(ItemCarrito item);

	ItemCarrito findItemID(ItemCarrito item);

	void deleteItemSku(ItemCarrito item);

	void deleteItemsSku(List<String> listSKUItem);

	void updateCantidadCarrito(Integer ID, Integer cantidad);

}
