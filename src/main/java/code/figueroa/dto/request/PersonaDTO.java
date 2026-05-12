package code.figueroa.dto.request;

public class PersonaDTO {
	
	private String nombre;
	private String apellido;
	private String fechaNacimiento;
	
	
	public PersonaDTO(String nombre, String apellido, String fechaNacimiento) {
		super();
		this.nombre = nombre;
		this.apellido = apellido;
		this.fechaNacimiento = fechaNacimiento;
	}


	public String getNombre() {
		return nombre;
	}


	public String getApellido() {
		return apellido;
	}

	public String getFechaNacimiento() {
		return fechaNacimiento;
	}


	

}
