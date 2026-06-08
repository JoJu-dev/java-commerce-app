package code.figueroa.services.shoppingcart;

import java.util.List;
import java.util.Optional;

import code.figueroa.models.carrito.Carrito;
import code.figueroa.models.carrito.ItemCarrito;

public class ShoppingCartServicesImpl implements ShoppingCartServices {

	private  Carrito carrito;
	
	public ShoppingCartServicesImpl(Carrito carrito) {
		this.carrito = carrito;
	}

	@Override
	public void addItem(ItemCarrito item) {
		carrito.addItem(item);
	}

	@Override
	public ItemCarrito findItemSKU(ItemCarrito item) {
	  Optional<ItemCarrito> itemCart = carrito.getCarrito().stream().filter(Item -> Item.getProducto().getSku().equals(item.getProducto().getSku())).findAny();
		return itemCart.get();
	}

	public ItemCarrito findItemID(ItemCarrito item) {
		Optional<ItemCarrito> Item = carrito.getCarrito().stream().filter(i -> i.getProducto().getId() == item.getProducto().getId()).findAny();
		return Item.get();
	}

	@Override
	public void deleteItemSku(ItemCarrito item) {

		
	}

	@Override
	public void deleteItemsSku(List<String> listSKUItem) {

	
	}

	@Override
	public void updateCantidadCarrito(Integer ID, Integer cantidad) {

		
	}

	

}
