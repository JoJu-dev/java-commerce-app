package code.figueroa.services.shoppingcart;

import java.util.List;
import java.util.Optional;

import code.figueroa.models.carrito.Carrito;
import code.figueroa.models.carrito.ItemCarrito;

public class ShoppingCartServicesImpl implements ShoppingCartServices {

	private Carrito carrito;

	public ShoppingCartServicesImpl(Carrito carrito) {
		this.carrito = carrito;
	}

	@Override
	public void addItem(ItemCarrito item) {
		carrito.addItem(item);
	}

	@Override
	public ItemCarrito findItemSKU(ItemCarrito item) {
		Optional<ItemCarrito> itemCart = carrito.getCarrito().stream()
				.filter(Item -> Item.getProducto().getSku().equals(item.getProducto().getSku())).findAny();
		return itemCart.get();
	}

	public ItemCarrito findItemID(ItemCarrito item) {
		Optional<ItemCarrito> Item = carrito.getCarrito().stream()
				.filter(i -> i.getProducto().getId().equals(item.getProducto().getId())).findAny();
		return Item.get();
	}

	@Override
	public void deleteItemSku(ItemCarrito item) {

		List<ItemCarrito> cartList = carrito.listarCarrito();

		ItemCarrito itemCarFindSKU = findItemSKU(item);
		String productoItemFindSKU = itemCarFindSKU.getProducto().getSku();

		if (carrito.listarCarrito().contains(itemCarFindSKU)) {

			for (var ic = 0; ic <= carrito.listarCarrito().size() - 1; ++ic) {

				String skuPorProducto = carrito.listarCarrito().get(ic).getProducto().getSku();

				if (skuPorProducto.equals(productoItemFindSKU)) {

					if (cartList.get(ic).getCantidadProducto() == 1) {

						cartList.remove(carrito.listarCarrito().get(ic));

					} else {

						cartList.get(ic).setCantidadProducto(cartList.get(ic).getCantidadProducto() - 1);
					}
				}

			}

		}
	}

	@Override
	public void deleteItemsSku(List<String> listSKUItem) {

	}

	@Override
	public void updateCantidadCarrito(Integer ID, Integer cantidad) {

	}

}
