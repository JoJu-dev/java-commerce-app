package code.figueroa.controllers.servlet.cart;


import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.Map;

import code.figueroa.models.carrito.Carrito;
import code.figueroa.models.carrito.ItemCarrito;
import code.figueroa.models.producto.Producto;
import code.figueroa.services.product.ProductServices;
import code.figueroa.services.product.ProductServicesImpl;
import code.figueroa.services.shoppingcart.ShoppingCartServices;
import code.figueroa.services.shoppingcart.ShoppingCartServicesImpl;

@WebServlet({"/Carrito/Agregar","/AgregarProductoCarritoServlet"})
public class AgregarProductoCarritoServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
   
    public AgregarProductoCarritoServlet() {
        super();
        
    }
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
	
		var id = request.getParameter("id") != null ?Integer.parseInt(request.getParameter("id")) : null;
		Carrito cart = new Carrito();
		ShoppingCartServices shopCartImpl = new ShoppingCartServicesImpl(cart);
		
		Map<String, String> err = shopCartImpl.cartValidation(id);
		
			ProductServices prodImpl = new ProductServicesImpl();
			Producto prod = prodImpl.BusquedaPorId(id);
			
		if(err.isEmpty()) {
		      ItemCarrito item = new ItemCarrito(prod,1);	      
		      item = new ItemCarrito(prod,1);
				
				HttpSession session = request.getSession();
				session.setAttribute("scrollID", id);
				
				if(session.getAttribute("carro") == null) {
					cart = new Carrito();
					session.setAttribute("carro", cart);
					
				}else {
					 cart = (Carrito) session.getAttribute("carro");
				}
				
				shopCartImpl = new ShoppingCartServicesImpl(cart);
				err = shopCartImpl.cartValidation(item);
				
				if(err.isEmpty()) {
					shopCartImpl.addItem(item);
					response.setHeader("Cache-Control", "no-cache, no-store, must-revalidate");
				    response.setHeader("Pragma", "no-cache");
				    response.setDateHeader("Expires", 0);
				    response.sendRedirect(request.getContextPath() + "/Vista/Catalogo_Producto");
				
					
				}
		      
		}
		
		if(!err.isEmpty()){
			request.setAttribute("errores", err);
			request.getRequestDispatcher("/listaProductos.jsp").forward(request, response);
		}
	}
	
	

}
