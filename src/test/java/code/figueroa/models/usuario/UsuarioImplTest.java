package code.figueroa.models.usuario;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.Test;

import code.figueroa.services.user.UserServices;
import code.figueroa.services.user.UserServicesImpl;
import jdk.jfr.Name;

public class UsuarioImplTest {
	private static UserServices usuarioServices = new UserServicesImpl();

	@Test
	@Name("Verificando que la lista devulva valor")
	void RecibirListaDeUsuario() {

		assertNotNull(usuarioServices.listar(), "Debe de retornar lista de usuarios");
	}

	@Test
	@Name("Verificando que la lista devuelva un valor especifico")
	void RecibirUsuario() {
		List<Usuario> listaUsuarios = usuarioServices.listar();
		Usuario pepito = listaUsuarios.get(0);
		assertEquals("Pepito", pepito.getNombre(), "Debe de retornar lista de usuarios");
	}

	@Test
	@Name("Prueba de funcionamiento de buscar usuario por correo")
	void BusquedaUsuarioPorCorreoNoExistente() {

		assertNotEquals("pepito@gmail.com", usuarioServices.buscarPorCorreo("pepito@gmail.com"));
	}

	@Test
	@Name("Prueba de funcionamiento de buscar usuario por correo")
	void BusquedaUsuarioPorCorreo() {

		assertNotEquals("pepi@gmail.com", usuarioServices.buscarPorCorreo("pepi@gmail.com"));
	}

	@Test
	@Name("Probando usuario existente por busqueda por id")
	void BusquedaPorID() {

		assertNotNull(usuarioServices.BusquedaPorId(1), "Debe de existir este usuario");

	}
	
	@Test
	@Name("Probando usuario existente por busqueda por id")
	void BusquedaPorIDInexistente() {

		assertTrue(usuarioServices.BusquedaPorId(100).isEmpty(), "No debe de existir este usuario");

	}

}