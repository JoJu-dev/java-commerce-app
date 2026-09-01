package code.figueroa.services.mockito;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.math.BigDecimal;
import java.util.Collections;
import java.util.List;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import code.figueroa.dto.request.ProductoDTO;
import code.figueroa.models.producto.Producto;
import code.figueroa.repository.product.ProductRepository;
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
	
	@Test
	@DisplayName("Busqueda de producto inexistente en inventario por sku")
	void testBuscarProductoPorSKUInexistente() {
		
		//Given
		Producto productoEsperado = DatosMockeados.listProduct.get(3);
		var skuProductoABuscar = "AEE01";
		
		when(repo.findSKU(skuProductoABuscar)).thenReturn(null);
		
		//When
		
		Producto productoEncontrado = productServices.BusquedaPorSKU(skuProductoABuscar);
		
		//Then
		assertNull(productoEncontrado, "El resultado de buscar unproducto inexistente por sku es null");
		assertNotEquals(productoEncontrado,productoEsperado,"producto encontrado es diferente a producto esperado");
		
		//Verify
		verify(repo).findSKU(skuProductoABuscar);
	}
	
	 @Test
	 @DisplayName("Guardando producto correctamene")
	 void testAgregarProducto() {
		 //Given
		 	 
		 ProductoDTO productoNuevo = new ProductoDTO("A1234", "Impermeables", "Producto para protección contra lluvia", 
				 									new BigDecimal(150.00), 10, DatosMockeados.listCategory.get(2));
		 
		 doNothing().when(repo).save(any(Producto.class));		 
		 
		 //When
		 
		 productServices.addProduct(productoNuevo);
		 
		 //Then
		 
		 ArgumentCaptor<Producto> captor = ArgumentCaptor.forClass(Producto.class);
		 //Verify
		 verify(repo).save(captor.capture());
	 
		 Producto productoGuardado = captor.getValue();
		 
		 assertEquals(productoNuevo.getSku(),productoGuardado.getSku(),"Prodcuto nuevo es igal al producto guardadp");
		 
	 }
	 
	 @Test
	 @DisplayName("Modificar prodcuto correctamente")
	 void tesModificarUsuario() {
		 
		 //Given
		 ProductoDTO productoAlmacenado = new ProductoDTO("A1234", "Impermeables", "Producto para protección contra lluvia", 
					new BigDecimal(150.00), 10, DatosMockeados.listCategory.get(2));
		 
		 var nuevoNombreProdcuto = "Carpas impermeables";
		 
		 doNothing().when(repo).update(any(Producto.class));
		 
		 //editarNombreProducto
		 productoAlmacenado.setNombre(nuevoNombreProdcuto);
		 
		 //When
		 
		  productServices.UpdeteProduct(productoAlmacenado);
		  
		 //Then
		  ArgumentCaptor<Producto> captor = ArgumentCaptor.forClass(Producto.class);
		 
		 
		  //Verify
		 verify(repo).update(captor.capture());
		 Producto productoActualizado = captor.getValue();
		 
		 assertEquals(productoActualizado.getNombre(), nuevoNombreProdcuto,"el nuevo nombre coincide con el nombre del producto almacenado");
	 }
	
	 
	 @Test
	 @DisplayName("Eliminando producto")
	 void testEliminarProducto() {
		 
		 //Given
		   var productoAEliminado = DatosMockeados.listProduct.get(5); 
		   var idProductoEleminado =productoAEliminado.getId() ;
		   
		   doNothing().when(repo).softDeleteById(idProductoEleminado);
		   
		 //When
		   productServices.DeleteProduct(idProductoEleminado);
		 
		 //Then
		    var nombreProdcutoEliminado = "Mouse Inalámbrico";
		   assertEquals(productoAEliminado.getNombre(), nombreProdcutoEliminado, "El nombre de un producto eliminado coincide");
		   
		  //Verify
		  verify(repo).softDeleteById(idProductoEleminado);
	 
	 }
	 
	 @Test
	 @DisplayName("Sumar stock a un producto")
	 void testAgregarStockAproducto(){
		 
		 //Given
		 var productoActual = DatosMockeados.listProduct.get(4);
		 var stockProductoAltual = productoActual.getStock();
		 var skuProdcutoActual = "TEC01";
		 var agregarStockAProdcutoActual = 5;
		 
		 var nuevoStockEsperado = stockProductoAltual + agregarStockAProdcutoActual;
		
		 when(repo.findSKU(skuProdcutoActual)).thenReturn(productoActual);
	
		 //Then
		 productServices.AddStock(skuProdcutoActual, agregarStockAProdcutoActual);
		
		 //When
	
		assertEquals(nuevoStockEsperado, productoActual.getStock());
		 
		verify(repo).addStock(skuProdcutoActual,nuevoStockEsperado);		 
	 }
}
