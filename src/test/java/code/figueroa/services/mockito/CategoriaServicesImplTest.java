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

import code.figueroa.models.producto.Categoria;
import code.figueroa.repository.category.CategoryRepository;
import code.figueroa.services.category.CategoryServicesImpl;


@ExtendWith(MockitoExtension.class)
public class CategoriaServicesImplTest {
	
	
	@Mock
	CategoryRepository repo;
	
	@InjectMocks
	CategoryServicesImpl services;
	
	
	@Test
	@DisplayName("Listar Categorias")
	void listarCategoria() {
		
		//Given
		when(repo.findAll()).thenReturn(DatosMockeados.listCategory);
		
		//When
		List<Categoria> listaCategoria =  services.findAll();
		
		//Then
	   assertFalse(listaCategoria.isEmpty(),"La lista contiene registros");
	   
	   //Verify
	   verify(repo).findAll();
	  }
	
	

}
