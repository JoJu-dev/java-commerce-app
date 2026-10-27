package code.figueroa.models.usuario;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="rol")
public class Rol {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="id_rol")
	private int idRol;
	private String nombre;
	private String descripcion;


	public Rol() {}
	public Rol(int idRol, String nombre, String descripcion) {
		//super();
		this.idRol = idRol;
		this.nombre = nombre;
		this.descripcion = descripcion;
	}

	public int IdRol() {
		return idRol;
	}

	public String Nombre() {
		return nombre;
	}

	public String Descripcion() {
		return descripcion;
	}
	
	
	public void updateIdRol(int id) {
		this.idRol = id;
	}
	
	public void updateNombre_rol(String rol) {
		
		 this.nombre = rol;
	}
	
	public void updateDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
	

	@Override
	public boolean equals(Object obj) {
		return obj instanceof Rol rol && rol.idRol == this.IdRol()
				&& rol.nombre.equals(this.nombre) && rol.descripcion.equals(this.descripcion);
		}
	@Override
	public String toString() {
		return "Rol [idRol=" + idRol + ", nombre=" + nombre + ", descripcion=" + descripcion + "]";
	}




}
