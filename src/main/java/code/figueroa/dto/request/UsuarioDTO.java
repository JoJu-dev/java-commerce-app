package code.figueroa.dto.request;

public class UsuarioDTO {
	

	private Integer id;
	private String nickname;
	private String horaRegistroUsuario;
	private String correo;
	private String password;
	private String confirmPassword;
	private Integer rol;
	private PersonaDTO persona;
	
	
	public UsuarioDTO(Integer id, String nickname, String correo, String password, String confirmPassword,
			Integer rol, PersonaDTO persona) {
		super();
		this.id = id;
		this.nickname = nickname;
		this.correo = correo;
		this.password = password;
		this.confirmPassword = confirmPassword;
		this.rol = rol;
		this.persona = persona;
	}

	public UsuarioDTO(String nickname, String correo, String password, String confirmPassword,
			Integer rol, PersonaDTO persona) {
		super();
		this.nickname = nickname;
		this.correo = correo;
		this.password = password;
		this.confirmPassword = confirmPassword;
		this.rol = rol;
		this.persona = persona;
	}


	public Integer getId() {
		return id;
	}


	public String getNickname() {
		return nickname;
	}



	public String getHoraRegistroUsuario() {
		return horaRegistroUsuario;
	}




	public String getCorreo() {
		return correo;
	}



	public String getPassword() {
		return password;
	}


	

	public String getConfirmPassword() {
		return confirmPassword;
	}




	public Integer getRol() {
		return rol;
	}



	public PersonaDTO getPersona() {
		return persona;
	}



	
	

}
