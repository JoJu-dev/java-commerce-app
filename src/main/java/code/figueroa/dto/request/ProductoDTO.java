package code.figueroa.dto.request;


import java.math.BigDecimal;

import code.figueroa.models.producto.Categoria;

public class ProductoDTO {
	private Integer id;

	private String sku;

	private String nombre;

	private String descripcion;

	private BigDecimal precio;
	
	private Integer stock;
	
	private boolean activo;

	private Categoria categoria;

	
	
	public ProductoDTO(Integer id, String sku, String nombre, String descripcion, BigDecimal precio, Integer stock,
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
	
	public ProductoDTO( String sku, String nombre, String descripcion, BigDecimal precio, Integer stock,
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

	public boolean isActivo() {
		return activo;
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
	
	
	
}
