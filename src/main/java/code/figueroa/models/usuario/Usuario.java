package code.figueroa.models.usuario;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.jar.Attributes.Name;

import code.figueroa.validation.stringutils.EncriptPassword;

public class Usuario extends Persona {
	private Integer id;
	private String nickName;
	private LocalDateTime horaRegistroUsiario;
	private String correo;
	private String password;
	private boolean activo; // 1:(true) Activo, 0 (false)inactivo
	private Rol rol;

	public Usuario() {
	}

	public Usuario(Integer id, String nombre, String apellido, LocalDate fechaNacimiento, String nickName,
			String correo, String password, Rol rol) {
		super(nombre, apellido, fechaNacimiento);
		this.id = id;
		this.nickName = nickName;
		this.correo = correo;
		this.password = password;
		this.horaRegistroUsiario = LocalDateTime.now();
		this.activo = true;
		this.rol = rol;

	}

	public Usuario(String nombre, String apellido, LocalDate fechaNacimiento, String nickName, String correo,
			String password, Rol rol) {
		super(nombre, apellido, fechaNacimiento);
		this.nickName = nickName;
		this.correo = correo;
		this.password = password;
		this.horaRegistroUsiario = LocalDateTime.now();
		this.activo = true;
		this.rol = rol;

	}

	public Usuario(String correo, String password) {
		this.correo = correo;
		this.password = password;
	}

	public Integer getId() {
		return id;
	}

	public String getNickName() {
		return nickName;
	}

	public LocalDateTime getHoraRegistroUsiario() {
		return horaRegistroUsiario;
	}

	public String getCorreo() {
		return correo;
	}

	public String getPassword() {
		return password;
	}

	public boolean getActivo() {
		return activo;
	}

	public Rol getRol() {
		return rol;
	}

	public void updateId(Integer id) {
		this.id = id;
	}

	public void updateNickName(String nickName) {
		this.nickName = nickName;
	}

	public void updatetHoraRegistroUsiario(LocalDateTime horaRegistroUsiario) {
		this.horaRegistroUsiario = horaRegistroUsiario;
	}

	public void updateCorreo(String correo) {
		this.correo = correo;
	}

	public void updatePassword(String password) {
		this.password = password;
	}

	public void updateActivo(boolean activo) {
		this.activo = activo;
	}

	public void updateRol(Rol rol) {
		this.rol = rol;
	}

	public boolean acceso(String correo, String password) {
		boolean passwordEquals = EncriptPassword.matches(password,this.getPassword());;
		return this.getCorreo().equals(correo) &&  passwordEquals;
	}

	@Override
	public boolean equals(Object obj) {
		return obj instanceof Usuario user && user.getId() == this.getId() && user.getNombre().equals(this.getNombre())
				&& user.getApellido().equals(this.getApellido())
				&& user.getFechaNacimiento().equals(this.getFechaNacimiento())
				&& user.getNickName().equals(this.getNickName()) && user.correo.equals(this.correo)
				&& user.password.equals(this.password) && user.getRol().equals(this.getRol());

	}

	@Override
	public String toString() {
		return "Usuario [id=" + id + ", Nombre=" + getNombre() + ", nickName=" + nickName + ", horaRegistroUsuario=" + horaRegistroUsiario
				+ ", correo=" + correo + ",  activo=" + activo + ", rol=" + rol + "]";
	}

}
