package code.figueroa.models.carrito;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;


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

	public BigDecimal importeTotal() {
		BigDecimal sumaImporte = new BigDecimal(0);

		for (var p = 0; p <= carritoList.size(); ++p) {
			sumaImporte.add(carritoList.get(p).importePorProducto());
		}
		return sumaImporte;
	}

}
