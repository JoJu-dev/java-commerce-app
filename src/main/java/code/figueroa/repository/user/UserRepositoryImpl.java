package code.figueroa.repository.user;


import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import code.figueroa.database.DBConnection;
import code.figueroa.models.usuario.Rol;
import code.figueroa.models.usuario.Usuario;
import code.figueroa.repository.AbstractRepository;

public class UserRepositoryImpl implements UsuarioRepository{
	
	private static String listarUsuariosSQL = "\r\n"
			+ "SELECT u.id_user, u.nombre AS nombre_usuario, u.apellido, u.fechaNacimiento, u.nickname, u.fechaRegistro,"
			+ " u.correo, u.pass_word, u.activo, r.id_rol, r.nombre AS nombre_rol ,r.descripcion AS descripcion_rol \r\n"
			+ "FROM usuario u JOIN rol r ON u.id_rol = r.id_rol  WHERE u.activo = 1";
	
     //Creamos la instancia para la conexion
	private Connection getConnection() throws SQLException {
		
		return DBConnection.getInstance();
	}

	@Override
	public List<Usuario> findAll() {
		
		List<Usuario> userList = new ArrayList<Usuario>();
		Rol rol = new Rol();
		Usuario user = new Usuario();
		
		try (
				PreparedStatement stmt = getConnection().prepareStatement(listarUsuariosSQL);
				ResultSet rs = stmt.executeQuery();
				){
				
			while(rs.next()) {
				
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
				rol.updateNombre_rol(rs.getString("nombre_rol"));
				rol.updateDescripcion(rs.getString("descripcion_rol"));
				user.updateRol(rol);
				userList.add(user);
			}
			
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		return userList;
	}

	@Override
	public Usuario findId(Integer id) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void save(Usuario t) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void update(Usuario t) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public Usuario softDeleteById(Integer id) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Usuario findByEmail(String email) {
		// TODO Auto-generated method stub
		return null;
	}
	

	 
	
}
