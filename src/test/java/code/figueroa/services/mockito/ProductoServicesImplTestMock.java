package code.figueroa.services.mockito;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Collections;
import java.util.List;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;


import code.figueroa.models.producto.Producto;
import code.figueroa.repository.product.ProductRepository;
import code.figueroa.services.product.ProductServices;
import code.figueroa.services.product.ProductServicesImpl;

@ExtendWith(MockitoExtension.class)
public class ProductoServicesImplTestMock {
	
	@Mock
	private ProductRepository repo;
	
	@InjectMocks
	private ProductServicesImpl productServices;

	@Test
	@DisplayName("Debe de listar productos")
	void testFindAll() {
		
		//Given
		 when(repo.findAll()).thenReturn(DatosMockeados.listProduct);
		
		 //When
		
		   List<Producto> listaCategoria = productServices.listar();
		   
		//Then
		
		   assertFalse(listaCategoria.isEmpty(), "La lista no debe de ser vacia");
		   
		//Verify
		 verify(repo).findAll();
	}
	
	@Test
	@DisplayName("Lista vacia de Productos")
	void testFindAllIsEmpty() {
		
		//Given
		 when(repo.findAll()).thenReturn(Collections.emptyList());
		
		 //When
		
		   List<Producto> listaCategoria = productServices.listar();
		   
		//Then
		
		   assertTrue(listaCategoria.isEmpty(), "La lista esta vacia");
		   
		//Verify
		 verify(repo).findAll();
	}
	
	
	@Test
	@DisplayName("Busca producto por ID")
	void testBuscarPorId() {
		
		//Given
		Producto productoEsperado = DatosMockeados.listProduct.get(0);
		var idProductoABuscar = 1;
		
		when(repo.findId(idProductoABuscar)).thenReturn(productoEsperado);
		
		//When
		
		Producto productoEncontrado = productServices.BusquedaPorId(idProductoABuscar);
		
		//Then
		
		assertEquals(productoEsperado, productoEncontrado, "El producto esperado debe de ser igual a producto encontrado");
		
		//Verify
		verify(repo).findId(idProductoABuscar);
		
	}
	

	@Test
	@DisplayName("Busca producto que no existe en inventario por ID")
	void testBuscarPorIdNoExiste() {
		
		//Given
		var idProductoABuscar = 100;
		
		when(repo.findId(idProductoABuscar)).thenReturn(null);
		
		//When
		
		Producto productoEncontrado = productServices.BusquedaPorId(idProductoABuscar);
		
		//Then
		
		assertNull(productoEncontrado, "Al no existir producto en inventario el resultado debe de ser null");
		
		//Verify
		verify(repo).findId(idProductoABuscar);
		
	}
	
	@Test
	@DisplayName("Busqueda de producto por sku")
	void testBuscarProductoPorSKU() {
		
		//Given
		Producto productoEsperado = DatosMockeados.listProduct.get(3);
		var skuProductoABuscar = "ALI01";
		
		when(repo.findSKU(skuProductoABuscar)).thenReturn(productoEsperado);
		
		//When
		
		Producto productoEncontrado = productServices.BusquedaPorSKU(skuProductoABuscar);
		
		//Then
		assertEquals(productoEncontrado,productoEsperado);
		
		//Verify
		verify(repo).findSKU(skuProductoABuscar);
	}
	
}
