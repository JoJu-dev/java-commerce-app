package code.figueroa.models.producto;

import java.math.BigDecimal;
import java.util.Objects;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="producto")
public class Producto {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="id_produ")
	private Integer id;

	private String sku;
	
	@Column(name="nombre_produ")
	private String nombre;

	private String descripcion;

	private BigDecimal precio;
	
	private Integer stock; //Unidades existentes disponibles
	
	private boolean activo;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name="id_categoria")
	private Categoria categoria;

	
	public Producto() {}
	
	public Producto(Integer id, String sku, String nombre, String descripcion, BigDecimal precio, Integer stock,
			Categoria categoria) {
		super();
		this.id = id;
		this.sku = sku;
		this.nombre = nombre;
		this.descripcion = descripcion;
		this.precio = precio;
		this.stock = stock;
		this.activo = true;
		this.categoria = categoria;
	}
	
	public Producto( String sku, String nombre, String descripcion, BigDecimal precio, Integer stock,
			Categoria categoria) {
		super();
		this.sku = sku;
		this.nombre = nombre;
		this.descripcion = descripcion;
		this.precio = precio;
		this.stock = stock;
		this.activo = true;
		this.categoria = categoria;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getSku() {
		return sku;
	}

	public void setSku(String sku) {
		this.sku = sku;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public BigDecimal getPrecio() {
		return precio;
	}

	public void setPrecio(BigDecimal precio) {
		this.precio = precio;
	}

	public Integer getStock() {
		return stock;
	}

	public void setStock(Integer stock) {
		this.stock = stock;
	}
	
	public boolean getActivo() {
		return this.activo;
	}
	
	public void setActivo(boolean activo) {
		this.activo = activo;
	}

	public Categoria getCategoria() {
		return categoria;
	}

	public void setCategoria(Categoria categoria) {
		this.categoria = categoria;
	}
	
	
	public void addStock(Integer newStock) {
		this.setStock(this.getStock() + newStock);
	}
	
	@Override
	public String toString() {
		return "Producto -> id=" + id + ", sku=" + sku + ", nombre=" + nombre + ", descripion=" + descripcion + ", precio="
				+ precio + ", stock=" + stock + ", categoria=" + categoria;
	}

	@Override
	public int hashCode() {
		return Objects.hash(categoria, descripcion, id, nombre, precio, sku, stock);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Producto other = (Producto) obj;
		return Objects.equals(categoria, other.categoria) && Objects.equals(descripcion, other.descripcion)
				&& Objects.equals(id, other.id) && Objects.equals(nombre, other.nombre)
				&& Objects.equals(precio, other.precio) && Objects.equals(sku, other.sku)
				&& Objects.equals(stock, other.stock);
	}
	
	
	
	

}
