package code.figueroa.services.usermock;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import code.figueroa.models.usuario.Persona;
import code.figueroa.models.usuario.Rol;
import code.figueroa.models.usuario.Usuario;
import code.figueroa.services.login.LoginServices;
import code.figueroa.services.login.LoginServicesImpl;
import code.figueroa.services.usermock.UserMockServices;
import code.figueroa.services.usermock.UserMockServicesImpl;
import jdk.jfr.Name;

public class UsuarioMockTest {

	private static Rol rolAdmin = new Rol(1, "Admin", "Usuario administrador");
	private static LocalDate fecha = LocalDate.of(2000, 2, 20);
	private static Usuario persona = new Usuario(4, "Usuario1", "usuarioApellido", fecha, "userAdmin",
			"Prueba@gmail.com", "12345", rolAdmin);
	private static UserMockServices mockServices = new UserMockServicesImpl();
	private static LoginServices loginImpl = new LoginServicesImpl();

	@Nested
	@DisplayName("Testeando Método listar usuarios de Services Mock")
	public class TestListMock {

		@Test
		@Name("Verificando que la lista retorne valor")
		void RecibirListaDeUsuario() {

			assertNotNull(mockServices.listar(), "Debe de retornar lista de usuarios");
		}

		@Test
		@DisplayName("Probar nuevo Usuario")
		void CrearInstanciaPersona() {

			assertNotNull(persona, "Esta instancia contiene datos");
			assertTrue(persona instanceof Persona, "Usuario deberia heredar de Persona");
		}

		@Disabled
		@Test
		@DisplayName("Probando credenciales correctas agregando espacio")
		void CredencianlesCorrectasAgregandoEspacio() {
			assertFalse(loginImpl.inicioSession("Prueba@gmail.com ", " 12345 "),
					"Persona deberia de no coincidir con las credenciales");
		}

		@Disabled
		@Test
		@DisplayName("Probando credenciales incorrectas")
		void CredencianlesIncorrectas() {
			assertFalse(loginImpl.inicioSession("pepi@gmail.com", "1qqqqq"),
					"Persona deberia de no coincidir con las credenciales");
		}

		@Disabled
		@Test
		@DisplayName("Probando credenciales correctas")
		void CredencianlesCorrectas() {
			assertTrue(loginImpl.inicioSession("pepi@gmail.com", " pepi123 "),
					"Persona deberia coincidir con las credenciales");
		}

		@Test
		@Name("Verificando que la lista devuelva un valor especifico")
		void RecibirUsuario() {
			List<Usuario> listaUsuarios = mockServices.listar();
			Usuario pepito = listaUsuarios.get(0);
			assertEquals("Pepito", pepito.getNombre(), "Debe de retornar lista de usuarios");
		}

		@Test
		@DisplayName("Prueba de un Usuario de la lista de Registros")
		void PruebaUsuarioDeListaDeRegistrosIncorrecto() {
			List<Usuario> listadoUsuario = mockServices.listar();
			Usuario Luis = listadoUsuario.get(1);

			assertNotEquals("Pedro", Luis.getNombre(), "El nombre de usuario no debería coincidir");

		}

	}

	@Nested
	@DisplayName("Testeando método para buscar usuario por email de datos Mockeados")
	public class TestFindByEmail {

		Optional<Usuario> user = mockServices.buscarPorCorreo("pepito@gmail.com");

		@Test
		@Name("Prueba de funcionamiento de buscar usuario por correo que no existe en la base de datos Mockeados")
		void BusquedaUsuarioPorCorreoNoExistente() {

			Optional<Usuario> user = mockServices.buscarPorCorreo("pepito@gmail.com");
			String correo = null;

			if (user.isPresent()) {

				Usuario userget = user.get();
				correo = userget.getCorreo();
			}

			assertNotEquals("pepi@gmail.com", correo,
					"Correo no existe, por lo tanto el resultado esperado es que no es false");

			assertNull(correo, "Al no existir correo deberia ser null");
		}

		@Test
		@Name("Prueba de funcionamiento de buscar usuario por correo existente en la base de datos Mockeados")
		void BusquedaUsuarioPorCorreoExistente() {

			Optional<Usuario> user = mockServices.buscarPorCorreo("pepi@gmail.com");
			String correo = null;

			if (user.isPresent()) {

				Usuario userget = user.get();
				correo = userget.getCorreo();
			}

			assertEquals("pepi@gmail.com", correo, "Correo existe, por lo tanto el resultado esperado  es true");

			assertNotNull(correo, "Al no existir correo deberia ser null");
		}

	}

	@Nested
	@DisplayName("Testeando método para buscar usuario por ID de datos Mockeados")
	public class TestFindById {

		@Test
		@Name("Prueba de funcionamiento de buscar usuario por id no registrado en la base de datos mockeados")
		void BusquedaUsuarioPorIDNoExistente() {
			Optional<Usuario> user = mockServices.BusquedaPorId(100);
			String nombre = null;

			if (user.isPresent()) {
				Usuario userGet = user.get();
				nombre = userGet.getNombre();
			}

			assertNull(nombre, "Usuario con ID 100 no esta registrado en la base de datos resultado -> null");

		}

		@Test
		@Name("Testeando funcionamiento de buscar usuario id registrado en la base de datos mockeados")
		void BusquedaUsuarioPorIdExistente() {

			Optional<Usuario> user = mockServices.BusquedaPorId(1);
			String nombre = null;
			if (user.isPresent()) {
				Usuario userGet = user.get();
				nombre = userGet.getNombre();
			}

			assertNotNull(nombre, "Usuario con ID 1  esta registrado en la base de datos resultado -> No es null null");
			assertEquals("Pepito", nombre, "Los nombres son iguales");

		}

	}

	@Nested
	@DisplayName("Testeando método gregar Registros a base de datos volatil (lista) de datos mockeados")
	public class TestSave {
		@Test
		@DisplayName("Agregando registro a lista de usuario")
		void agregarAlistaUsuario() {
			List<Rol> listRol = mockServices.listRol();
			Rol accessRol = listRol.get(0);
			Usuario userAdd = new Usuario(5, "name", "lastName", fecha, "nickName", "email@gmail.com", "111111",
					accessRol);
			mockServices.addUsuario(userAdd);
			assertEquals("email@gmail.com", userAdd.getCorreo(), "Correo debe de existir en la lista");

		}
	}

	@Nested
	@DisplayName("Testeando método registros de base de datos volatil (lista) de datos mockeados")
	public class Testdelete {

		@Test
		@DisplayName("Prueba Eliminando usuario")
		void EliminandoUsuario() {

			mockServices.addUsuario(persona);
			assertEquals("Usuario1", persona.getNombre());
			assertNotNull(persona, "Persona aun no ha sido eliminada, por lo tanto existe");

			mockServices.DeleteUser(persona.getId());

			Optional<Usuario> usuarioEncontrado = mockServices.BusquedaPorId(persona.getId());

			Usuario testPersona = null;
			if (usuarioEncontrado.isPresent()) {

				testPersona = usuarioEncontrado.get();
			}

			assertNull(testPersona, "persona fue eliminada, el objeto es null");

		}

	}

	@Nested
	@Disabled("Testeando métodos registro de base de datos volatil (lista) de datos mockeados")
	public class TestUpdate {
		@Test
		@DisplayName("Probando método para actualizar services")
		void pruebaMétodoActializar() {
			var Actualizado = "UsuarioActualizado";
			assertNotEquals(Actualizado, persona.getNombre(), "Usuario debe de ser diferente");

			Optional<Usuario> getUser = mockServices.buscarPorCorreo(persona.getCorreo());
			if (getUser.isPresent()) {
				Usuario user = getUser.get();
				user.updateNombre(Actualizado);
				assertEquals(Actualizado, persona.getNombre(), "El usuario actual deberia de ser igual al del test");

			}
		}

	}
}