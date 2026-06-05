package code.figueroa.database;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;


import code.figueroa.models.producto.Categoria;
import code.figueroa.models.producto.Producto;
import code.figueroa.repository.product.ProductRepository;
import code.figueroa.repository.product.ProductRepositoryImpl;


public class ProductRepositoryImplTestIntegration {

	private static Connection conn;
	ProductRepository impl;

	@BeforeEach
	@DisplayName("Se crea coneción general en el inicio de los test")
	void setup() throws SQLException {
		conn = TestDataBaseConfig.getConnectionTest();
		conn.setAutoCommit(false);
	}

	@AfterEach
	@DisplayName("realiza rollback para guardar a la base de datos y cierra Conexión")
	void close() throws SQLException {
		conn.rollback();
		conn.close();
	}

	@Test
	@DisplayName("Test para Función findAll de Products")
	void TestFindAll() {
		impl = new ProductRepositoryImpl(conn);

		List<Producto> productos = impl.findAll();

		assertNotNull(productos, "No debe de ser null");
		assertTrue(productos.size() > 0, "La lista contiene almenos un registro");

	}

	@Test
	@DisplayName("Test para método findID")
	void testFindID() {
		impl = new ProductRepositoryImpl(conn);
		Producto p = impl.findId(1);

		assertEquals(p.getNombre(), "Laptop Lenovo ThinkPad");
		assertNotNull(p);
	}

	@Test
	@DisplayName("Test para verificar la creación de un producto")
	void testsaveProduct() {

		BigDecimal bigD = new BigDecimal("10.2");

		Categoria c = new Categoria(1, "Cate P", "Categoria de prueba");
		Producto p = new Producto("PRU01", "Producto Prueba", "Descripción Big D", bigD, 12, c);

		impl = new ProductRepositoryImpl(conn);
		impl.save(p);

		Producto productoRegistrado = impl.findId(p.getId());
		assertTrue(productoRegistrado.getNombre().equals(p.getNombre()));

	}
	
	@Test
	@DisplayName("Test para verificar la suma de stock cuando ya existe el producto")
	void testAddProductStock() {
		
		BigDecimal bigD = new BigDecimal("10.2");

		Categoria c = new Categoria(1, "Cate P", "Categoria de prueba");
		Producto p = new Producto("PRU01", "Producto Prueba", "Descripción Big D", bigD, 12, c);

		impl = new ProductRepositoryImpl(conn);
		impl.save(p);	
		
		Producto busquedaSKU = impl.findSKU(p.getSku());
		
		busquedaSKU.addStock(3);
		impl.addStock(p.getSku(), busquedaSKU.getStock());
		
		
		Producto NuevoStock = impl.findSKU(p.getSku());
		
		assertEquals(15,NuevoStock.getStock(),"Se agrego dos unidades mas por lo tanto debería ser 15");
		
		
	}

	@Test
	@DisplayName("Test para verificar funcionalidad de método update producto")
	void testUpdate() {
		BigDecimal bigD = new BigDecimal("10.2");

		Categoria c = new Categoria(1, "Cate P", "Categoria de prueba");
		Producto p = new Producto("PRU01", "Producto Prueba", "Descripción Big D", bigD, 12, c);

		impl = new ProductRepositoryImpl(conn);
		impl.save(p);
        
		Producto productoRegistrado = impl.findId(p.getId());
	
		assertTrue(productoRegistrado.getNombre().equals(p.getNombre()), "El nombre registrado debe ser igual al nombre al momento de crear el producto");
		
		
		//Actualiza nombre de producto
		p.setNombre("Producto Prueba Actualizada");
		impl.update(p);
		
		//Busca el producto por ID  
		Producto prodActualizado =  impl.findId(p.getId());
		
		assertEquals("Producto Prueba Actualizada",prodActualizado.getNombre() );
		
	}
	
	@Test
	@DisplayName("Test para verificar la eliminación por software de producto")
	void softDeleteById() {
		
		BigDecimal bigD = new BigDecimal("10.2");

		Categoria c = new Categoria(1, "Cate P", "Categoria de prueba");
		Producto p = new Producto("PRU01", "Producto Prueba", "Descripción Big D", bigD, 12, c);

		impl = new ProductRepositoryImpl(conn);
		impl.save(p);
        
		Producto productoRegistrado = impl.findId(p.getId());
		
		productoRegistrado.setActivo(false);
		
		impl.softDeleteById(productoRegistrado.getId());
		
		assertFalse(productoRegistrado.getActivo());
		
		
		
	}
	
	@Test
	@DisplayName("Test para verificar la búsqueda de producto por SKU")
	void findSKU() {
		BigDecimal bigD = new BigDecimal("10.2");

		Categoria c = new Categoria(1, "Cate P", "Categoria de prueba");
		Producto p = new Producto("PRU01", "Producto Prueba", "Descripción Big D", bigD, 12, c);
	
		impl = new ProductRepositoryImpl(conn);
		impl.save(p);
			
		Producto psku = impl.findSKU(p.getSku());
		assertEquals(p.getSku(),psku.getSku());
		
	}
	
	
	@Test
	@DisplayName("Probando método de eliminación por software")
	void softDeleteProduct() {
		impl = new ProductRepositoryImpl(conn);
		
		Producto p = impl.findId(2);
		
		
		impl.softDeleteById(p.getId());
		
		Producto p2 = impl.findId(2);
		
		assertFalse(p2.getActivo());
		
		
		
	}

}
