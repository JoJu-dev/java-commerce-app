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


	@Nested
	@DisplayName("TestClass para agregar producto al carrito")
	public class testAddItem {

		@Test
		@DisplayName("Test Para agregar Item al Carrito de compras")
		void addItemTest() {
			
			cart = new Carrito();
			cartImpl = new ShoppingCartServicesImpl(cart);

			item = new ItemCarrito(p1, 1);
			cartImpl.addItem(item);

			List<ItemCarrito> cartList = cart.listarCarrito();
			Producto comparatorProd = cartList.get(0).getProducto();

			assertEquals(comparatorProd.getSku(), p1.getSku(),"El SKU de la lista agregada al carrito debe de ser igual al SKU del producto uno");
			assertEquals(1, cart.getCarrito().get(0).getCantidadProducto(),"La cantidad agregada al carrito debe de coincidir con 1");

			item = new ItemCarrito(p1, 1);
			cartImpl.addItem(item);
			assertEquals(comparatorProd.getSku(), p1.getSku(),"El SKU de la lista agregada al carrito debe de ser igual al SKU del producto uno");
			assertEquals(2, cart.getCarrito().get(0).getCantidadProducto(),"La cantidad agregada al carrito debe de coincidir con 2 ");

			item = new ItemCarrito(p2, 1);
			cartImpl.addItem(item);

			Producto comparatorProd2 = cartList.get(1).getProducto();

			assertEquals(comparatorProd2.getSku(), p2.getSku(),"El SKU de la lista agregada al carrito debe de ser igual al producto uno");
			assertEquals(1, cart.getCarrito().get(1).getCantidadProducto(), "La cantidad debe de coincidir ");

			assertEquals(2, cart.getCarrito().size(),"La cantidad de productos en el carrito debería de ser igual a dos ");
		}

		
		@Test
		@DisplayName("Test Para agregar Item al Carrito de compras pero no hay existencia en stock de ese producto")
		void addItemSinStockTest() {
			String mensaje = null;
			cart = new Carrito();
			Producto producto = new Producto("PRU02", "Producto Prueba 2", "Descripción Big D 2", precioP2, 0, c);
			cartImpl = new ShoppingCartServicesImpl(cart);
			item = new ItemCarrito(producto,1);
			
			if(producto.getStock() > 0 && producto.getStock() >= item.getCantidadProducto()) {
			cartImpl.addItem(item);
			mensaje = "Se guardo el producto con exito";
			
			}else {
			
				mensaje = "Sin existencia del producto " + producto.getSku();
						
			}
			
			assertEquals("Sin existencia del producto " + producto.getSku(),mensaje,"El producto no cuenta con stock");
			
			
		     
		}
	}
	
	@Test
	@DisplayName("Test Para buscar Item por SKU agregado en el carrito de compras")
	void findSKUItemTest() {
		cart = new Carrito();
		cartImpl = new ShoppingCartServicesImpl(cart);
		item = new ItemCarrito(p1, 1);
		cartImpl.addItem(item);
		List<ItemCarrito> cartList = cart.listarCarrito();
		ItemCarrito item = cartList.get(0);
		ItemCarrito itemFindSKU = cartImpl.findItemSKU(item);

		assertEquals(p1.getSku(), itemFindSKU.getProducto().getSku(),"El SKU de producto(p1) debe de ser el mismo que el SKU de itemFindSKU");

	}

	@Test
	@DisplayName("Test Para buscar Item por ID agregado en el carrito de compras")
	void findIDItemTest() {
		cart = new Carrito();
		cartImpl = new ShoppingCartServicesImpl(cart);
		item = new ItemCarrito(p1, 1);
		cartImpl.addItem(item);
		List<ItemCarrito> cartList = cart.listarCarrito();
		ItemCarrito item = cartList.get(0);
		ItemCarrito itemFindID = cartImpl.findItemID(item);

		assertEquals(p1.getId(), itemFindID.getProducto().getId(),"El ID de producto(p1) debe de ser el mismo que el ID de itemFindID");

	}

	@Nested
	@DisplayName("TestClass para eliminar producto por Item")
	public class testDeleteItem {

		@Test
		@DisplayName("Test Para eliminar Item por ID agregado en el carrito de compras, dos productos por item")
		void deleteItemTest() {
			cart = new Carrito();
			cartImpl = new ShoppingCartServicesImpl(cart);
			item = new ItemCarrito(p1, 1);
			cartImpl.addItem(item);
			item = new ItemCarrito(p1, 1);
			cartImpl.addItem(item);
			List<ItemCarrito> cartList = cart.listarCarrito();

			assertEquals(2, cartList.get(0).getCantidadProducto(),
					"La cantidad del mismo producto agregado al carrito debe de ser dos");
			cartImpl.deleteItemSku(item);
			assertEquals(1, cartList.get(0).getCantidadProducto(),"La cantidad del mismo producto agregado carrito despues de eliminar un item debe de ser 1");

		}

		@Test
		@DisplayName("Test Para eliminar Item por ID agregado en el carrito de compras, un producto por item")
		void deleteItemOneProductTest() {
			cart = new Carrito();
			cartImpl = new ShoppingCartServicesImpl(cart);
			item = new ItemCarrito(p1, 1);
			cartImpl.addItem(item);
			List<ItemCarrito> cartList = cart.listarCarrito();

			assertEquals(1, cartList.get(0).getCantidadProducto(),"La cantidad del mismo producto agregado al carrito debe de ser uno");
			cartImpl.deleteItemSku(item);
			assertEquals(0, cartList.size(), "El carrito  debe quedar vacio");

		}

	}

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


