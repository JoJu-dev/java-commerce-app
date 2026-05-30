package code.figueroa.database;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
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

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import code.figueroa.models.usuario.Rol;
import code.figueroa.models.usuario.Usuario;
import code.figueroa.repository.user.UserRepositoryImpl;

public class UsuarioRepositoryImplTestIntegration {

	private Connection connection;
	private static UserRepositoryImpl userRepoImpl;

	@BeforeEach
	void setup() throws SQLException {
		connection = TestDataBaseConfig.getConnectionTest();
		connection.setAutoCommit(false);

	}

	@AfterEach()
	void rollback() throws SQLException {
		connection.rollback();
		connection.close();
	}

	@Test
	@DisplayName("Testeando el método Listar Usuario")
	void TestFindAll() {
		userRepoImpl = new UserRepositoryImpl(connection);
		List<Usuario> testUserList = userRepoImpl.findAll();

		assertNotNull(testUserList.size() > 0, "Lista debe de tener registros");
	}

	@Test
	@DisplayName("Test Buscando Por Id")
	void testBuscarPorId() {
		userRepoImpl = new UserRepositoryImpl(connection);
		Usuario userTest = userRepoImpl.findId(1);

		assertNotNull(userTest, "Usuario debe de existir");

	}

	@Test
	@DisplayName("Test para guardar registros")
	void testSave() {

		userRepoImpl = new UserRepositoryImpl(connection);
		Rol rol = new Rol();
		rol.updateIdRol(1);

		Usuario createUser = new Usuario("Juanito", "Matiz", LocalDate.now(), "Juan", "Juan@gmail.com", "Juan123456",
				rol);
		
		userRepoImpl.save(createUser);
		Usuario findId = userRepoImpl.findId(createUser.getId());

		assertNotNull(findId, "Usuario debe de existir");

	}

	@Test
	@DisplayName("Test de el método update usuario")
	void testUpdate() {
		Rol rol = new Rol();
		userRepoImpl = new UserRepositoryImpl(connection);
		rol.updateIdRol(1);

		Usuario user = new Usuario("Juanito", "Matiz", LocalDate.now(), "Juan", "Juan@gmail.com", "Juan123456", rol);
		userRepoImpl.save(user);

		Usuario findId = userRepoImpl.findId(user.getId());

		// editar nombre de usuario usuario
		user.updateNickName("JuanitoUpdate");
		userRepoImpl.update(user);

		Usuario updateUser = userRepoImpl.findId(user.getId());

		assertEquals("JuanitoUpdate", updateUser.getNickName(), "NickName Debe de ser JuanitoUpdate");

	}

	@Test
	@DisplayName("Test para buscar usuario por Email con el método findByEmail de UserRepositoryImpl")
	void testFindByEmail() {
		userRepoImpl = new UserRepositoryImpl(connection);

		Usuario userEmail = userRepoImpl.findByEmail("pepi@gmail.com");
		assertNotNull(userEmail, "Usuario debe de encontrarse, si existe en base de datos");
		assertEquals("Pepito", userEmail.getNombre(), "El nombre de usuario si es Pepito");
	}
	
	@Test
	@DisplayName("Test para eliminar de forma lógica un registro")
	void testDeleteSoft() {
		userRepoImpl = new UserRepositoryImpl(connection);
		Rol rol = new Rol();
		userRepoImpl = new UserRepositoryImpl(connection);
		rol.updateIdRol(1);
 
		//Crea nuevo Usuario
		Usuario user = new Usuario("Juanito", "Matiz", LocalDate.now(), "Juan", "Juan@gmail.com", "Juan123456", rol);
		//Se guarda nuevo Usuario
		userRepoImpl.save(user);

		assertEquals(true, user.getActivo(), "El nuevo usuario este activo");
		
		//Buscar Por Nombre
		Usuario userName = userRepoImpl.findByEmail(user.getCorreo());
		assertEquals("Juanito", userName.getNombre());
		assertNotNull(userName);
		//Eliminando Usuario
		userRepoImpl.softDeleteById(user.getId());
		Usuario userEmail = userRepoImpl.findByEmail(user.getCorreo());
		//System.out.println("Activo user test: " + userEmail.getActivo());
		assertNull(userEmail);
		
		
		
	}

}
