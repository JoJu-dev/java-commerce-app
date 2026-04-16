package code.figueroa.models.usuario;

public class Rol {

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


	public String updateDescripcion() {
		return descripcion;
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




}
