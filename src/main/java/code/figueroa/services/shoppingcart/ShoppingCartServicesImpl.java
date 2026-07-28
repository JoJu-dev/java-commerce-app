package code.figueroa.services.shoppingcart;

import java.util.HashMap;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import code.figueroa.models.carrito.Carrito;
import code.figueroa.models.carrito.ItemCarrito;
import code.figueroa.models.producto.Producto;
import code.figueroa.services.product.ProductServices;
import code.figueroa.services.product.ProductServicesImpl;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class ShoppingCartServicesImpl implements ShoppingCartServices {

	@Inject
	private Carrito carrito;

	public ShoppingCartServicesImpl() {
	}
	//Constructor para test
	public ShoppingCartServicesImpl(Carrito carrito) {
		this.carrito = carrito;
	}

	@Override
	public void addItem(ItemCarrito item) {

		if (this.carrito.listarCarrito().contains(item)) {
			
			Optional<ItemCarrito> nuevoItem = this.carrito.getCarrito().stream()
					.filter(c -> c.getProducto().getSku().equals(item.getProducto().getSku())).findAny();
			if (nuevoItem.isPresent()) {
				ItemCarrito itemCar = nuevoItem.get();
				itemCar.setCantidadProducto(itemCar.getCantidadProducto() + 1);
			}
		} else {

			this.carrito.listarCarrito().add(item);
		}
	}

	@Override
	public ItemCarrito findItemSKU(ItemCarrito item) {
		Optional<ItemCarrito> itemCart = carrito.getCarrito().stream()
				.filter(Item -> Item.getProducto().getSku().equals(item.getProducto().getSku())).findAny();
	
		if (itemCart.isPresent()) {
			return itemCart.get();
		} else {
			return null;
		}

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
	
	@Override  //cantidad para notificación en carrito
	public Integer cantidadProdctosPorItem() {
		var cantidad=0;
		for(ItemCarrito i : carrito.getCarrito()) {
			
			cantidad += i.getCantidadProducto();
		}
		
		return cantidad;
	}
	
	@Override
	public Map<String, String> cartValidation(ItemCarrito item) {

		ProductServicesImpl productImpl = new ProductServicesImpl();

		Map<String, String> error = new HashMap<String, String>();

		Producto prodSKU = productImpl.BusquedaPorSKU(item.getProducto().getSku());

		if (prodSKU == null) {
			error.put("SKU", "Este producto no esta en existencia");
		} else {

			if (item.getProducto().getId() == null || item.getProducto().getId() == 0) {
				error.put("id", "Este producto no existe en el catálogo");
			}
				
			if (item.getCantidadProducto() > prodSKU.getStock()) {
				error.put("stock", "Cantidad insuficiente en stock");
			}

			ItemCarrito itemCartSKU = findItemSKU(item);

			if (itemCartSKU != null) {

				Integer cantidadNueva = item.getCantidadProducto() + itemCartSKU.getCantidadProducto();

				if (cantidadNueva > prodSKU.getStock()) {
					error.put("stockC", "Cantidad insuficiente en stock");
				}

			}
		}
		return error;
	}

	@Override
	public Map<String, String> cartValidation(Integer id) {

		Map<String, String> error = new HashMap<String, String>();

		if(id <= 0 || id == null) {
			error.put("id", "Producto no existe en inventario");
		}else {
			
			ProductServices prodImpl = new ProductServicesImpl();
			Producto prod = prodImpl.BusquedaPorId(id);
			
			if (prod != null) {
				
				if( prod.getSku() == null ) {
					error.put("sku", "Producto no existe en inventario");
				}
				
			}else {
				error.put("id", "Producto no existe en inventario");
			}
			
			
		}
		
		return error;
	}


}
