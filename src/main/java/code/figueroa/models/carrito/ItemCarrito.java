package code.figueroa.models.carrito;

import java.math.BigDecimal;
import java.util.Objects;

import code.figueroa.models.producto.Producto;

public class ItemCarrito {

	Producto producto;
	Integer cantidadProducto = 0;
	
	public ItemCarrito(Producto prod, Integer cantidad ) {
		this.producto = prod;
		this.cantidadProducto = cantidad;
	}

	public Producto getProducto() {
		return producto;
	}

	public void setProducto(Producto producto) {
		this.producto = producto;
	}

	public Integer getCantidadProducto() {
		return cantidadProducto;
	}

	public void setCantidadProducto(Integer cantidadProducto) {
		this.cantidadProducto = cantidadProducto;
	}
	
	public BigDecimal importePorProducto() {
		
		return this.producto.getPrecio().multiply(BigDecimal.valueOf(this.cantidadProducto));
	}

	@Override
	public int hashCode() {
		return Objects.hash(cantidadProducto, producto);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		ItemCarrito other = (ItemCarrito) obj;
		return  Objects.equals(producto.getId(), other.producto.getId()) && Objects.equals(producto.getSku(), other.producto.getSku());
	}
	
}
