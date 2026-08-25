package code.figueroa.services.mockito;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import code.figueroa.dto.request.PersonaDTO;
import code.figueroa.dto.request.UsuarioDTO;
import code.figueroa.models.usuario.Usuario;
import code.figueroa.repository.user.UsuarioRepository;
import code.figueroa.services.user.UserServicesImpl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.*;


import java.util.Collections;
import java.util.List;
import java.util.Optional;


@ExtendWith(MockitoExtension.class)
public class UsuarioServicesImplTestMock {
	
	@Mock
	private UsuarioRepository userRepository;
	
	@InjectMocks
    private UserServicesImpl service;	
	
	
	@Test
	@DisplayName("Debe de listar Usuarios")
	void TestFindAll() {
		
		//Given
		
		when(userRepository.findAll()).thenReturn(DatosMockeados.listUser);
		
		//When
		List<Usuario> listaUsuarios = service.listar();
		
		//Then
		assertNotNull(listaUsuarios,"Lista debe de tener registros");
		assertEquals(DatosMockeados.listUser,listaUsuarios, "Listas deben de ser iguales");
		
		
		//Verify
		verify(userRepository).findAll();
		
		
	}
	
	
	@Test
	@DisplayName("No existen los usuarios")
	void TestFindAllIsEmpty() {
		
		//Given
		
		when(userRepository.findAll()).thenReturn(Collections.emptyList());
		
		//When
		List<Usuario> listaUsuarios = service.listar();
		
		//Then
		assertTrue(listaUsuarios.isEmpty(),"La lista debe estar vacía");
		assertEquals(Collections.emptyList(),listaUsuarios, "Listas deben de ser iguales");
		
		
		//Verify
		verify(userRepository).findAll();
		
		
	}
	
	@Test
	@DisplayName("Debe buscar un usuario por ID")
	void testBuscarPorId() {
		
		//Given
		Usuario userJuanita = DatosMockeados.listUser.get(0);
		var usuarioId = 1;
		
		
		when(userRepository.findId(usuarioId)).thenReturn(userJuanita);
		
		//When
		Usuario resultado = service.BusquedaPorId(usuarioId);
		
		//Then
		assertNotNull(resultado, "El resultado debe de mostrar un objeto usuario");
		assertEquals(userJuanita, resultado);	
		
		// Verify
	    verify(userRepository).findId(usuarioId);
	}
	
	
	@Test
	@DisplayName("Debe retornar null cuando el ID no existe")
	void testBuscarPorIDNoExiste() {
	    // Given
	    var usuarioID = 100;
 
	    when(userRepository.findId(usuarioID)).thenReturn(null);

	    // When
	    Usuario resultado = service.BusquedaPorId(usuarioID);

	    // Then
	    assertNull(resultado,"debe de ser cierto porque usuario no existe");
	 

	    // Verify
	    verify(userRepository).findId(usuarioID);
	}
	

	@Test
	@DisplayName("Debe buscar un usuario por Email")
	void testBuscarPorEmail() {
		
		//Given
		Usuario userJuanita = DatosMockeados.listUser.get(0);
		var usuarioEmail = "juana@gmail.com";
		
		
		when(userRepository.findByEmail(usuarioEmail)).thenReturn(userJuanita);
		
		//When
		Optional<Usuario> usuarioEncontradoPorMail = service.buscarPorCorreo(usuarioEmail);
		
		//Then
		assertTrue(usuarioEncontradoPorMail.isPresent(), "El resultado debe de mostrar un objeto usuario");
		assertEquals(userJuanita.getCorreo(), usuarioEncontradoPorMail.get().getCorreo(), "Los correos deben de ser iguales");	
		
		// Verify
	    verify(userRepository).findByEmail(usuarioEmail);
	}
	
	@Test
	@DisplayName("Buscando un email cuando no existe en la Base de datos")
	void testBuscarPorEmailNoExiste() {
	    // Given
	    var usuarioEmail = "noexiste@gmail.com";

	    when(userRepository.findByEmail(usuarioEmail)).thenReturn(null);

	    // When
	    Optional<Usuario> resultado = service.buscarPorCorreo(usuarioEmail);

	    // Then
	    assertNotNull(resultado, "El resultado debe de ser vacio, no null");
	    assertTrue(resultado.isEmpty(), "El resultado debe de ser vacio");

	    // Verify
	    verify(userRepository).findByEmail(usuarioEmail);
	}
	
	@Test
	@DisplayName("Debe de guardar usuario correctamente")
	void testGuardarUsuario() {
	 
	   //Given
	   
	   PersonaDTO persona = new PersonaDTO("nuevo", "nuevo apellido", "2026-08-20"); 
	 
	   UsuarioDTO dto = new UsuarioDTO("nuevo nickname1", "nuevo@gmail.com","11111111","11111111", 1,persona);
	
	   doNothing().when(userRepository).save(any(Usuario.class));

	   
	    // When
	    service.addUsuario(dto);

	    
	    // Then
	    ArgumentCaptor<Usuario> captor = ArgumentCaptor.forClass(Usuario.class);

	    //Verify
	    verify(userRepository).save(captor.capture());
	    
	    Usuario usuarioGuardado = captor.getValue();

	    assertNotNull(usuarioGuardado);
	    assertEquals("Nuevo nickname1", usuarioGuardado.getNickName(), "Se espera que el nickname coincida");
	    assertEquals("nuevo@gmail.com", usuarioGuardado.getCorreo(),"Se espera que email coincida");

	    assertNotNull(usuarioGuardado.getHoraRegistroUsiario(),"Si usuario se registra correctamente debe de generarse una hora de registro");

	    assertEquals(1, usuarioGuardado.getRol().IdRol(), "Se espera que el rol coincida con el rol que se guardo el usuario");
	   
	   
		   
	}

	@Test
	@DisplayName("Debe de modificar un usuario correctamente")
	void testModificarUsuario() {
	 
	   //Given
	   
	   PersonaDTO persona = new PersonaDTO("nuevo", "nuevo apellido", "2026-08-20"); 
	 
	   UsuarioDTO dto = new UsuarioDTO("nuevo nickname1", "nuevo@gmail.com","11111111","11111111", 1,persona);
	
	   doNothing().when(userRepository).update(any(Usuario.class));
	   
	    // When
	    service.UpdeteUser(dto);

	    
	    // Then
	    ArgumentCaptor<Usuario> captor =
	            ArgumentCaptor.forClass(Usuario.class);

	    //Verify
	    verify(userRepository).update(captor.capture());
	    
	    Usuario usuarioModificado = captor.getValue();

	    assertNotNull(usuarioModificado);
	    assertNotEquals("nuevo nickname1", usuarioModificado.getNickName(), "Se espera que Nuevo inicie con mayúsculas");
	    assertEquals("Nuevo nickname1", usuarioModificado.getNickName(), "Se espera quecoincidan el Nigckname");
	    assertEquals("nuevo@gmail.com", usuarioModificado.getCorreo());
	   
	   
		   
	}

	@Test
	@DisplayName("Debe eliminar correctamente a usuario")
	void testEliminarUsuario() {
		//Given
		
		Usuario usuarioQueSeraEliminado = DatosMockeados.listUser.get(0);
		var eliminaId = 1;
		
		doNothing().when(userRepository).softDeleteById(eliminaId);
		
		//When
		service.DeleteUser(eliminaId);
		
		//Then
	 
		assertEquals(usuarioQueSeraEliminado.getId(), eliminaId, "El id de usuario eliminado debe coincidir con el id obtenido");
		
		//Verify
		verify(userRepository).softDeleteById(eliminaId);
		
		
	
	}

}
