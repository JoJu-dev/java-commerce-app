package code.figueroa.models.producto;

import java.util.Objects;

public class Categoria {

	private Integer id;
	private String nombre;
	private String descripcion;
	
	public Categoria() {}
	
	public Categoria(Integer id, String nombre, String descripcion) {
		super();
		this.id = id;
		this.nombre = nombre;
		this.descripcion = descripcion;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	
	public void setDescripcion(String descripcion) {
		 this.descripcion = descripcion;
	}
	
	public String getDescripcion() {
		return this.descripcion;
	}

	@Override
	public String toString() {
		return "Categoria ->  id: " + id + ", nombre: " + nombre + ", descripción: " + descripcion;
	}

	@Override
	public int hashCode() {
		return Objects.hash(descripcion, id, nombre);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Categoria other = (Categoria) obj;
		return Objects.equals(descripcion, other.descripcion) && Objects.equals(id, other.id)
				&& Objects.equals(nombre, other.nombre);
	}
	
	

}
