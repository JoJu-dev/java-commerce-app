package code.figueroa.services.user;

import code.figueroa.validation.EmailValidate;
import code.figueroa.validation.PassValidate;
import code.figueroa.validation.stringutils.EncriptPassword;
import code.figueroa.validation.stringutils.StringUtils;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

import java.sql.Connection;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import javax.sql.DataSource;

import code.figueroa.dto.request.UsuarioDTO;
import code.figueroa.models.usuario.Rol;
import code.figueroa.models.usuario.Usuario;
import code.figueroa.repository.user.UserRepositoryImpl;
import code.figueroa.services.rol.RolServicesImpl;

@ApplicationScoped
public class UserServicesImpl implements UserServices {

	@Inject
	private DataSource dataSource;
	@Inject
	EmailValidate emailIsValid;
	@Inject
	RolServicesImpl rolServices;
	
	@Override
	public List<Usuario> listar() {

		List<Usuario> listUser = new ArrayList<Usuario>();
		try (Connection conn = dataSource.getConnection()) {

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
		try (Connection connection = dataSource.getConnection()) {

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
		try (Connection conn = dataSource.getConnection()) {

			UserRepositoryImpl userRepo = new UserRepositoryImpl(conn);
			user = userRepo.findId(id);

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return user;

	}

	@Override
	public void addUsuario(UsuarioDTO dto) {

		LocalDate fechaNacimiento = LocalDate.parse(dto.getPersona().getFechaNacimiento());
		Rol rolObj = new Rol();
		rolObj.updateIdRol(dto.getRol());
		
		String encryptPassword = EncriptPassword.BcryptPassword(dto.getPassword());
		
		Usuario usuario = new Usuario(dto.getPersona().getNombre(), dto.getPersona().getApellido(), fechaNacimiento,
				dto.getNickname(), dto.getCorreo(), encryptPassword, rolObj);

		usuario.updateNombre(StringUtils.letraInicialMayuscula(usuario.getNombre()).trim());
		usuario.updateApellido(StringUtils.letraInicialMayuscula(usuario.getApellido()).trim());
		usuario.updateNickName(StringUtils.letraInicialMayuscula(usuario.getNickName().trim()));
		usuario.updateCorreo(usuario.getCorreo().toLowerCase().trim());

		try (Connection conn = dataSource.getConnection()) {

			UserRepositoryImpl userRepo = new UserRepositoryImpl(conn);

			userRepo.save(usuario);

		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	@Override
	public void DeleteUser(Integer id) {

		try (Connection conn = dataSource.getConnection()) {

			UserRepositoryImpl userRepo = new UserRepositoryImpl(conn);
			userRepo.softDeleteById(id);

		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	@Override
	public void UpdeteUser(UsuarioDTO dto) {

		Usuario user = new Usuario();
		user.updateId(dto.getId());
		user.updateNombre(dto.getPersona().getNombre());
		user.updateApellido(dto.getPersona().getApellido());
		LocalDate fechaNacimiento = LocalDate.parse(dto.getPersona().getFechaNacimiento());
		user.updatefechaNacimeitno(fechaNacimiento);
		user.updateNickName(dto.getNickname());
		user.updateCorreo(dto.getCorreo());
		String encryptPassword = EncriptPassword.BcryptPassword(dto.getPassword());
		user.updatePassword(encryptPassword);
		Rol rolObj = new Rol();
		rolObj.updateIdRol(dto.getRol());
		user.updateRol(rolObj);

		try (Connection conn = dataSource.getConnection()) {

			UserRepositoryImpl userRepo = new UserRepositoryImpl(conn);
			userRepo.update(user);

		} catch (SQLException e) {
			e.printStackTrace();
		}

	}

	@Override
	public Map<String, String> userValidation(UsuarioDTO dto) {

		//EmailValidate emailIsValid = new EmailValidate();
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
			errores.put("password", passwordValid);
		}

		String confirmPassword = stringUtil.stringValid("confirmPassword", dto.getConfirmPassword());
		String confirmPasswordValid = validatePSSW.validatePsw(dto.getConfirmPassword());
		if (confirmPassword != null) {
			errores.put("confirPassword", confirmPassword);
		} else if (confirmPasswordValid != null) {
			errores.put("confirmPassword", confirmPasswordValid);
		}

		
		if (!rolServices.isExistRol(dto.getRol())) {
			errores.put("rol", "Agrege un rol correctamente");
		}
		return errores;
	}

}
