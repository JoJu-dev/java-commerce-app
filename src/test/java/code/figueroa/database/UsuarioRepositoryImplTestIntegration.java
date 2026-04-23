package code.figueroa.database;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import code.figueroa.models.usuario.Rol;
import code.figueroa.models.usuario.Usuario;
import code.figueroa.repository.user.UserRepositoryImpl;

public class UsuarioRepositoryImplTestIntegration {

	private static Connection connection;
	private static UserRepositoryImpl userRepoImp;
	
	
	
	private static String testListarUsuariosSQL = "\r\n"
			+ "SELECT u.id_user, u.nombre AS nombre_usuario, u.apellido, u.fechaNacimiento, u.nickname, u.fechaRegistro,"
			+ " u.correo, u.pass_word, u.activo, r.id_rol, r.nombre AS nombre_rol ,r.descripcion AS descripcion_rol \r\n"
			+ "FROM usuario u JOIN rol r ON u.id_rol = r.id_rol  WHERE u.activo = 1";  
	
	private static String testBuscarUsuarioPorId = "SELECT u.id_user, u.nombre AS nombre_usuario, u.apellido, u.fechaNacimiento, u.nickname, u.fechaRegistro,"
			+ " u.correo, u.pass_word, u.activo, r.id_rol, r.nombre AS nombre_rol ,r.descripcion AS descripcion_rol \r\n"
			+ "FROM usuario u JOIN rol r ON u.id_rol = r.id_rol  WHERE u.activo = 1 and u.id_user = ?";
	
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
	
	@BeforeEach
	void setup() throws SQLException {
	  System.out.println("Se creo la instancia para test");	
		connection = TestDataBaseConfig.getConnectionTest();
	 
	}
	
	
	@Test
	@DisplayName("Testeando el método select")
	void TestSelect(){
		List<Usuario> userListTest = new ArrayList();
		Usuario user = null;
		
		try (
				PreparedStatement stmt = connection.prepareStatement(testListarUsuariosSQL);
		        ResultSet rs =  stmt.executeQuery();
				){
			
			while(rs.next()) {
				
				user = createUserObject(rs);
				userListTest.add(user);
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		assertTrue(userListTest.size() > 0, "Lista tiene almenos un usuario tipado desde la bd");
	}
	
	@Test
	@DisplayName("Test Buscando Por Id")
	void buscarPorId() {
		 Usuario user = null;
		try (
			PreparedStatement stmt = connection.prepareStatement(testBuscarUsuarioPorId)){
			stmt.setInt(1, 1);
			
			try {
				ResultSet rs = stmt.executeQuery();
				
				if(rs.next()) {
					user = createUserObject(rs);
				}
				
				
			} catch (SQLException e) {
					e.printStackTrace();
			}
			
			
		} catch (SQLException  e) {
			e.printStackTrace();
		}
		
		assertNotNull(user, "usuario se encontro");
	}
	
	
}
