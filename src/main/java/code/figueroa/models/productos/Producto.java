package code.figueroa.models.productos;

public class Producto {

	private Integer id;

	private String sku;

	private String nombre;

	private String descripion;

	private Double precio;
	
	private Integer stock; //Unidades existentes disponibles

	private Categoria categoria;

	public Producto(Integer id, String sku, String nombre, String descripion, Double precio, Integer stock,
			Categoria categoria) {
		super();
		this.id = id;
		this.sku = sku;
		this.nombre = nombre;
		this.descripion = descripion;
		this.precio = precio;
		this.stock = stock;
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

	public String getDescripion() {
		return descripion;
	}

	public void setDescripion(String descripion) {
		this.descripion = descripion;
	}

	public Double getPrecio() {
		return precio;
	}

	public void setPrecio(Double precio) {
		this.precio = precio;
	}

	public Integer getStock() {
		return stock;
	}

	public void setStock(Integer stock) {
		this.stock = stock;
	}

	public Categoria getCategoria() {
		return categoria;
	}

	public void setCategoria(Categoria categoria) {
		this.categoria = categoria;
	}

	@Override
	public String toString() {
		return "Producto -> id=" + id + ", sku=" + sku + ", nombre=" + nombre + ", descripion=" + descripion + ", precio="
				+ precio + ", stock=" + stock + ", categoria=" + categoria;
	}
	
	
	
	

}
