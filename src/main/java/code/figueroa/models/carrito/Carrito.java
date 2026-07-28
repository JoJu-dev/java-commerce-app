package code.figueroa.models.carrito;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Named;




@SessionScoped
@Named
public class Carrito implements Serializable{

	private static final long serialVersionUID = 1L;
	List<ItemCarrito> carritoList = new ArrayList<ItemCarrito>();;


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
		BigDecimal sumaImporte = BigDecimal.ZERO;
		for (var p = 0; p <= this.carritoList.size()-1; ++p) {
			sumaImporte = sumaImporte.add(this.carritoList.get(p).importePorProducto());
			
		}
		return sumaImporte;
	}

}
