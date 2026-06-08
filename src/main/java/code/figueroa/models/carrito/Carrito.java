package code.figueroa.models.carrito;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class Carrito {

	List<ItemCarrito> carritoList;

	public Carrito() {
		this.carritoList = new ArrayList<ItemCarrito>();
	}

	public List<ItemCarrito> getCarrito() {
		return carritoList;
	}

	public void setCarrito(List<ItemCarrito> carrito) {
		this.carritoList = carrito;
	}

	
	public List<ItemCarrito> listarCarrito(){
		
		return carritoList;
		
	}
	
	public void addItem(ItemCarrito item) {
		
		if (carritoList.contains(item)) {
			Optional<ItemCarrito> nuevoItem = carritoList.stream().filter(c -> c.getProducto().getSku().equals(item.getProducto().getSku())).findAny();
			if (nuevoItem.isPresent()) {
				ItemCarrito itemCar = nuevoItem.get();
				itemCar.setCantidadProducto(itemCar.getCantidadProducto() + 1);
			}
		} else {

			carritoList.add(item);
		}
	}

	public BigDecimal importeTotal() {
		BigDecimal sumaImporte = new BigDecimal(0);

		for (var p = 0; p <= carritoList.size(); ++p) {
			sumaImporte.add(carritoList.get(p).importePorProducto());
		}
		return sumaImporte;
	}

}
