package code.figueroa.repository.user;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import javax.sql.DataSource;

import code.figueroa.config.qualifier.RepositoryJdbc;
import code.figueroa.models.usuario.Rol;
import code.figueroa.models.usuario.Usuario;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;


@ApplicationScoped
@RepositoryJdbc
public class UserRepositoryImpl implements UsuarioRepository {

	private static String listarUsuariosSQL = "\r\n"
			+ "SELECT u.id_user, u.nombre AS nombre_usuario, u.apellido, u.fechaNacimiento, u.nickname, u.fechaRegistro,"
			+ " u.correo, u.pass_word, u.activo, r.id_rol, r.nombre AS nombre_rol ,r.descripcion AS descripcion_rol \r\n"
			+ "FROM usuario u JOIN rol r ON u.id_rol = r.id_rol  WHERE u.activo = 1";

	private static String BuscarUsuarioPorId = "SELECT u.id_user, u.nombre AS nombre_usuario, u.apellido, u.fechaNacimiento, u.nickname, u.fechaRegistro,"
			+ " u.correo, u.pass_word, u.activo, r.id_rol, r.nombre AS nombre_rol ,r.descripcion AS descripcion_rol \r\n"
			+ "FROM usuario u JOIN rol r ON u.id_rol = r.id_rol  WHERE u.activo = 1 and u.id_user = ?";

	private static String InsertarUsuario = "INSERT INTO usuario (nombre,apellido,fechaNacimiento,nickname,fechaRegistro,correo,pass_word, activo, id_rol)\r\n"
			+ "VALUES  ( ?,?,?,?,?,?,?,?,?);";

	private static String UpdateUsuario = "UPDATE usuario SET nombre = ? , apellido = ?, fechaNacimiento = ?,  nickName= ?, correo = ?, pass_word= ?, id_rol =? where id_user = ? ";

	private static String BuscarUsuarioPorEmail = "SELECT u.id_user, u.nombre AS nombre_usuario, u.apellido, u.fechaNacimiento, u.nickname, u.fechaRegistro,"
			+ " u.correo, u.pass_word, u.activo, r.id_rol, r.nombre AS nombre_rol ,r.descripcion AS descripcion_rol \r\n"
			+ "FROM usuario u JOIN rol r ON u.id_rol = r.id_rol  WHERE u.activo = 1 and u.correo = ?";
	
	private static String softDelete = "UPDATE usuario SET activo = 0  WHERE id_user = ?";
	
	
	@Inject
	private DataSource dataSource;

	@Override
	public List<Usuario> findAll() {

		List<Usuario> userList = new ArrayList<Usuario>();

		try (Connection conn = dataSource.getConnection();
				PreparedStatement stmt = conn.prepareStatement(listarUsuariosSQL);
				ResultSet rs = stmt.executeQuery();) {

			while (rs.next()) {

				Usuario usuario = createUserObject(rs);
				userList.add(usuario);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return userList;
	}

	@Override
	public Usuario findId(Integer id) {
		Usuario user = new Usuario();

		try (Connection conn = dataSource.getConnection();
				PreparedStatement stmt = conn.prepareStatement(BuscarUsuarioPorId)) {
			stmt.setInt(1, id);
			try (ResultSet rs = stmt.executeQuery()) {

				if (rs.next()) {

					user = createUserObject(rs);

				}
			} catch (SQLException e) {
				e.printStackTrace();
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}
		return user;
	}

	@Override
	public void save(Usuario u) {

		try (Connection conn = dataSource.getConnection();
				PreparedStatement stmt = conn.prepareStatement(InsertarUsuario, Statement.RETURN_GENERATED_KEYS)) {
			stmt.setString(1, u.getNombre());
			stmt.setString(2, u.getApellido());
			Date getFechaNacimientoSQLDate = Date.valueOf(u.getFechaNacimiento()); // Convertir tipo localDate -> tipo
																					// dete
			stmt.setDate(3, getFechaNacimientoSQLDate);
			stmt.setString(4, u.getNickName());
			stmt.setObject(5, u.getHoraRegistroUsiario()); // uso de setObject empezo a partir de java 8 recomendado
			stmt.setString(6, u.getCorreo());
			stmt.setString(7, u.getPassword());
			stmt.setBoolean(8, u.getActivo());
			stmt.setInt(9, u.getRol().IdRol());
			stmt.executeUpdate();

			ResultSet rs = stmt.getGeneratedKeys();
			if (rs.next()) {
				u.updateId(rs.getInt(1));
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

	}

	@Override
	public void update(Usuario u) {

		try (Connection conn = dataSource.getConnection();
				PreparedStatement stmt = conn.prepareStatement(UpdateUsuario);) {

			stmt.setString(1, u.getNombre());
			stmt.setString(2, u.getApellido());
			Date getFechaNacimientoSQLDate = Date.valueOf(u.getFechaNacimiento()); // Convertir tipo localDate -> tipo
																					// dete
			stmt.setDate(3, getFechaNacimientoSQLDate);
			stmt.setString(4, u.getNickName());
			// stmt.setObject(5, u.getHoraRegistroUsiario()); //uso de setObject empezo a
			// a partir de java 8 recomendado
			stmt.setString(5, u.getCorreo());
			stmt.setString(6, u.getPassword());
			// stmt.setBoolean(8, u.getActivo());
			stmt.setInt(7, u.getRol().IdRol());
			stmt.setInt(8, u.getId());
			stmt.executeUpdate();

		} catch (SQLException e) {
			e.printStackTrace();
		}

	}

	@Override
	public void softDeleteById(Integer id) {
		try (Connection conn = dataSource.getConnection(); PreparedStatement stmt = conn.prepareStatement(softDelete)) {
			stmt.setInt(1, id);
			stmt.executeUpdate();

		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	@Override
	public Usuario findByEmail(String email) {
		Usuario user = null;

		try (Connection conn = dataSource.getConnection();
				PreparedStatement stmt = conn.prepareStatement(BuscarUsuarioPorEmail);) {
			stmt.setString(1, email);

			try (ResultSet rs = stmt.executeQuery();) {

				if (rs.next()) {
					user = createUserObject(rs);
				}

			} catch (SQLException e) {
				e.printStackTrace();
			}

		} catch (SQLException e) {

			e.printStackTrace();
		}

		return user;
	}

	private static Usuario createUserObject(ResultSet rs) throws SQLException {
		Usuario user = new Usuario();
		user.updateId(rs.getInt("id_user"));
		user.updateNombre(rs.getString("nombre_usuario"));
		user.updateApellido(rs.getString("apellido"));
		LocalDate fechaNacimiento = rs.getDate("fechaNacimiento").toLocalDate();
		user.updatefechaNacimeitno(fechaNacimiento);
		user.updateNickName(rs.getString("nickname"));
		LocalDateTime fechaRegistro = rs.getTimestamp("fechaRegistro").toLocalDateTime();
		user.updatetHoraRegistroUsiario(fechaRegistro);
		user.updateCorreo(rs.getString("correo"));
		user.updatePassword(rs.getString("pass_word"));
		user.updateActivo(rs.getBoolean("activo"));
		Rol rol = new Rol();
		rol.updateIdRol(rs.getInt("id_rol"));
		rol.updateNombre_rol(rs.getString("nombre_rol"));
		rol.updateDescripcion(rs.getString("descripcion_rol"));
		user.updateRol(rol);
		return user;
	}
}
