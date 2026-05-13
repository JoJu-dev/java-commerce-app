package code.figueroa.services.user;

import code.figueroa.validation.EmailValidate;
import code.figueroa.validation.PassValidate;
import code.figueroa.validation.stringutils.StringUtils;

import java.sql.Connection;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import code.figueroa.database.DBConnection;
import code.figueroa.dto.request.UsuarioDTO;
import code.figueroa.models.usuario.Rol;
import code.figueroa.models.usuario.Usuario;
import code.figueroa.repository.user.UserRepositoryImpl;

public class UserServicesImpl implements UserServices {

/*	private List<Rol> listRols = new ArrayList<>();
	{
		listRols.add(new Rol(1, "Administrador", "Usuario Administrador"));
		listRols.add(new Rol(2, "Cliente", "Usuario comprador"));
		listRols.add(new Rol(3, "User", "Usuario vendedor"));

	}
	private Rol rolAdmin = listRols.get(0);
	private Rol rolCliente = listRols.get(1);
	private Rol rolUser = listRols.get(2);

	public static List<Usuario> UserList = new ArrayList<>();
	{
		if (UserList.isEmpty()) {
			UserList.add(new Usuario(1, "Pepito", "Alcantara", LocalDate.of(1998, 4, 30), "Pepi", "pepi@gmail.com",
					"pepi123", rolAdmin));
			UserList.add(new Usuario(2, "Luis", "Manzanares", LocalDate.of(1986, 2, 3), "Wicho", "luis@gmail.com",
					"luis123", rolCliente));
			UserList.add(new Usuario(3, "Parito", "Cantara", LocalDate.of(1998, 4, 30), "Paparito", "parito@gmail.com",
					"parito123", rolUser));

		}
	}*/

	// private static Connection connection = DBConnection.getInstance();
	// private static UserRepositoryImpl userRepositoryImpl = new
	// UserRepositoryImpl(connection);

	@Override
	public List<Usuario> listar() {

		List<Usuario> listUser = new ArrayList<Usuario>();
		try (Connection conn = DBConnection.getConnection()) {

			UserRepositoryImpl userRepositoryImpl = new UserRepositoryImpl(conn);
			listUser = userRepositoryImpl.findAll();

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return listUser;
	}

	@Override
	public Optional<Usuario> buscarPorCorreo(String correo) {
		Usuario user = null;
		try (Connection connection = DBConnection.getConnection()) {

			UserRepositoryImpl userRepositoryImpl = new UserRepositoryImpl(connection);
			user = userRepositoryImpl.findByEmail(correo);

		} catch (SQLException e) {
			e.printStackTrace();
		}
		return Optional.ofNullable(user); 
	}

	@Override
	public Usuario BusquedaPorId(Integer id) {
		Usuario user = new Usuario();
		try (Connection conn = DBConnection.getConnection()) {

			UserRepositoryImpl userRepo = new UserRepositoryImpl(conn);
			user = userRepo.findId(id);

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return user;

	}

	@Override
	public void addUsuario(UsuarioDTO dto) {

		var rol = dto.getRol();
		rol = switch (rol) {
		case 1 -> rol = 0;
		case 2 -> rol = 1;
		case 3 -> rol = 2;
		default -> rol;
		};

		LocalDate fechaNacimiento = LocalDate.parse(dto.getPersona().getFechaNacimiento());
		Rol rolObj = new Rol();
		rolObj.updateIdRol(dto.getRol());

		Usuario usuario = new Usuario(dto.getPersona().getNombre(), dto.getPersona().getApellido(), fechaNacimiento,
				dto.getNickname(), dto.getCorreo(), dto.getPassword(), rolObj);

		usuario.updateNombre(StringUtils.letraInicialMayuscula(usuario.getNombre()).trim());
		usuario.updateApellido(StringUtils.letraInicialMayuscula(usuario.getApellido()).trim());
		usuario.updateNickName(StringUtils.letraInicialMayuscula(usuario.getNickName().trim()));
		usuario.updateCorreo(usuario.getCorreo().toLowerCase().trim());

		try (Connection conn = DBConnection.getConnection()) {

			UserRepositoryImpl userRepo = new UserRepositoryImpl(conn);

			userRepo.save(usuario);

		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	@Override
	public void DeleteUser(Integer id) {
		// Usuario user = BusquedaPorId(id);

		try (Connection conn = DBConnection.getConnection()) {

			UserRepositoryImpl userRepo = new UserRepositoryImpl(conn);
			userRepo.softDeleteById(id);

		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	@Override
	public void UpdeteUser(UsuarioDTO dto) {

		var rol = dto.getRol();
		rol = switch (rol) {
		case 1 -> rol = 0;
		case 2 -> rol = 1;
		case 3 -> rol = 2;
		default -> rol;
		};

		Usuario user = new Usuario();
		user.updateId(dto.getId());
		user.updateNombre(dto.getPersona().getNombre());
		user.updateApellido(dto.getPersona().getApellido());
		LocalDate fechaNacimiento = LocalDate.parse(dto.getPersona().getFechaNacimiento());
		user.updatefechaNacimeitno(fechaNacimiento);
		user.updateNickName(dto.getNickname());
		user.updateCorreo(dto.getCorreo());
		user.updatePassword(dto.getPassword());
		Rol rolObj = new Rol();
		rolObj.updateIdRol(dto.getRol());
		user.updateRol(rolObj);

		try (Connection conn = DBConnection.getConnection()) {

			UserRepositoryImpl userRepo = new UserRepositoryImpl(conn);
			System.out.println("Lectura desde el services en el try antes de update repository : " + user.getId());
			userRepo.update(user);

		} catch (SQLException e) {
			e.printStackTrace();
		}

	}

/*	@Override
	public List<Rol> listRol() {
		return this.listRols;
	}

	@Override
	public Optional<Rol> buscarRol(int idRol) {
		return listRols.stream().filter(rol -> rol.IdRol() == idRol).findAny();
	}*/

	@Override
	public Map<String, String> userValidation(UsuarioDTO dto) {

		EmailValidate emailIsValid = new EmailValidate();
		StringUtils stringUtil = new StringUtils();
		PassValidate validatePSSW = new PassValidate();

		Map<String, String> errores = new HashMap<String, String>();

		String name = stringUtil.stringValid("name", dto.getPersona().getNombre());
		if (name != null) {
			errores.put("name", name);
		}

		String lastName = stringUtil.stringValid("lastName", dto.getPersona().getApellido());

		if (lastName != null) {
			errores.put("lastName", lastName);
		}
		String fechaNacimiento = stringUtil.stringValid("dateOfBirth", dto.getPersona().getFechaNacimiento());

		if (fechaNacimiento != null) {
			errores.put(fechaNacimiento, "Seleccione fecha de Nacimiento");
		}

		String nickName = stringUtil.stringValid("nickName", dto.getNickname());

		if (nickName != null) {
			errores.put("nickName", nickName);
		}

		String email = stringUtil.stringValid("email", dto.getCorreo());
		if (email != null) {
			errores.put("email", email);
		}

		Optional<Usuario> userExiste = buscarPorCorreo(dto.getCorreo());

		if (userExiste.isPresent()) {
			var usuarioExistente = userExiste.get();
			// Permite actualizar el correo solo si es de ese usuario y ese correo no existe
			// en la bd
			if (emailIsValid.existEmail(dto.getCorreo()) != null && dto.getId() != usuarioExistente.getId()) {
				errores.put("email", "Email ya existe");
			}
		}
		String password = stringUtil.stringValid("password", dto.getPassword());
		String passwordValid = validatePSSW.validatePsw(dto.getPassword());
		if (password != null) {

			errores.put("password", password);
		} else if (passwordValid != null) {
			System.out.println("Imprimiendo Password: " + passwordValid);
			errores.put("password", passwordValid);
		}

		String confirmPassword = stringUtil.stringValid("confirmPassword", dto.getConfirmPassword());
		String confirmPasswordValid = validatePSSW.validatePsw(dto.getConfirmPassword());
		if (confirmPassword != null) {
			errores.put("confirPassword", confirmPassword);
		} else if (confirmPasswordValid != null) {
			errores.put("confirmPassword", confirmPasswordValid);
		}

		if (dto.getRol() > 3 && dto.getRol() <= 0) {
			errores.put("rol", "Agrege un rol correctamente");
		}
		return errores;
	}

}
