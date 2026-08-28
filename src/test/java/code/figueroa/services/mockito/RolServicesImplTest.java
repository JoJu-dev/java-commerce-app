package code.figueroa.services.mockito;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.List;


import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import code.figueroa.models.usuario.Rol;
import code.figueroa.repository.rol.RolRepository;
import code.figueroa.services.rol.RolServicesImpl;


@ExtendWith(MockitoExtension.class)
public class RolServicesImplTest {
	
	
	@Mock
	RolRepository repo;
	
	@InjectMocks
	RolServicesImpl services;
	
	
	@Test
	@DisplayName("Listar Rol")
	void listarRol() {
		
		//Given
		when(repo.findAll()).thenReturn(DatosMockeados.listRol);
		
		//When
		List<Rol> listaCategoria =  services.listRol();
		
		//Then
	   assertFalse(listaCategoria.isEmpty(),"La lista contiene registros");
	   
	   //Verify
	   verify(repo).findAll();
	  }
	
	

}
