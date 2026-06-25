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


@WebServlet({"/Carrito/Eliminar","/EliminarProductoCarritoServlet"})
public class EliminarProductoCarritoServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
  
    public EliminarProductoCarritoServlet() {
        super();
     
    }	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
			
		var id = request.getParameter("id") != null ? Integer.parseInt(request.getParameter("id")) : null;
		HttpSession session = request.getSession();
		Carrito car = (Carrito) session.getAttribute("carro");
				
		if(car != null) {
			ShoppingCartServices shopCartImpl = new ShoppingCartServicesImpl(car);
			
			Map<String, String>err = shopCartImpl.cartValidation(id);	
			
			if(err.isEmpty()) {
				
			    ProductServices prodImpl = new ProductServicesImpl();
			    Producto prod = prodImpl.BusquedaPorId(id);
			    ItemCarrito item =  new ItemCarrito(prod, 1);
				shopCartImpl.deleteItemSku(item);

		         response.setHeader("Cache-Control","no-cache, no-store, must-revalidate");
		        response.setHeader("Pragma", "no-cache");
		        response.setDateHeader("Expires", 0);
				response.sendRedirect(request.getContextPath() +"/Carrito/Listar");
				
				}else {
				request.setAttribute("error",err);
				request.getRequestDispatcher(  "/listaProductos.jsp").forward(request, response);
			}
		}else {
			request.getRequestDispatcher(  "/listaProductos.jsp").forward(request, response);
		}
		
	}

}
