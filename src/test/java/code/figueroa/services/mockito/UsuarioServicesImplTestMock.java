package code.figueroa.services.mockito;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import code.figueroa.models.usuario.Usuario;
import code.figueroa.repository.user.UsuarioRepository;
import code.figueroa.services.user.UserServicesImpl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.*;

import java.util.List;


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

	


}
