package code.figueroa.services.shoppingcartimpltest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import code.figueroa.models.carrito.Carrito;
import code.figueroa.models.carrito.ItemCarrito;
import code.figueroa.models.producto.Categoria;
import code.figueroa.models.producto.Producto;
import code.figueroa.services.shoppingcart.ShoppingCartServicesImpl;

public class ShoppingCartServicesImplTest {

	public static ShoppingCartServicesImpl cartImpl;
	private static BigDecimal precioP1 = new BigDecimal("10.2");
	private static BigDecimal precioP2 = new BigDecimal("20.00");
	private static Categoria c = new Categoria(1, "Cate P", "Categoria de prueba");
	private static Producto p1 = new Producto(1, "PRU01", "Producto Prueba 2", "Descripción Big D 1", precioP1, 12, c);
	private static Producto p2 = new Producto("PRU02", "Producto Prueba 2", "Descripción Big D 2", precioP2, 10, c);
	private static Producto p3 = new Producto("PNULL", "Producto Prueba 2", "Descripción Big D 2", precioP2, 10, c);
	private static Producto producto = new Producto("Lap-001", "Producto Prueba 2", "Descripción Big D 2", precioP2, 10, c);
	private static Producto productoConID = new Producto(1,"Lap-001", "Producto Prueba 2", "Descripción Big D 2", precioP2, 11, c);
	
	 
	private static Carrito cart;
	private ItemCarrito item;

	@Disabled
	@Nested
	@DisplayName("TestClass para simular errores al agregar producto al carrito")
	public class TestErrorAddCart{
		
	@Test
	@DisplayName("Test para intentar agregar producto inexistente al carrito")
	void testNullSKU() {
		cart = new Carrito();
		cartImpl = new ShoppingCartServicesImpl(cart);
		Map<String, String> err;
		item = new ItemCarrito(p3, 1);
		
		err = cartImpl.cartValidation(item);
		if(!err.isEmpty())  {
			assertEquals("Este producto no esta en existencia", err.get("SKU"));
		}
		
	}
	
	@Test
	@DisplayName("Test para intentar agregar producto al carrito con ID inexistente")
	void testNullID() {
		cart = new Carrito();
		cartImpl = new ShoppingCartServicesImpl(cart);
		Map<String, String> err;
		item = new ItemCarrito(producto, 1);
		cartImpl.addItem(item);
		err = cartImpl.cartValidation(item);
		if(!err.isEmpty())  {
			assertEquals("Este producto no existe en el catálogo", err.get("id"));
		}
		
		
	}
	
	@Test
	@DisplayName("Test para intentar agregar producto al carrito de compras sin stock en ese producto")
	void testAddCartStockCero() {
		cart = new Carrito();
		cartImpl = new ShoppingCartServicesImpl(cart);
		Map<String, String> err;
		ItemCarrito item2 = new ItemCarrito(productoConID, 11);
		err = cartImpl.cartValidation(item2);
		if(!err.isEmpty())  {
			assertEquals("Cantidad insuficiente en stock", err.get("stock"));
		}
		
	}

	
	@Test
	@DisplayName("Test para intentar agregar producto al carrito de compras con el total de stock de ese producto agregado más `n` productos")
	void testAddCartStockMoreOne() {
		cart = new Carrito();
		cartImpl = new ShoppingCartServicesImpl(cart);
		Map<String, String> err;
		item = new ItemCarrito(productoConID, 10);
		err = cartImpl.cartValidation(item);
		cartImpl.addItem(item);
		
		ItemCarrito item2 = new ItemCarrito(productoConID,1);
		err = cartImpl.cartValidation(item2);
		if(!err.isEmpty()) {
			assertEquals("Cantidad insuficiente en stock", err.get("stockC"));
		}		
		
	}
		
	}
}


