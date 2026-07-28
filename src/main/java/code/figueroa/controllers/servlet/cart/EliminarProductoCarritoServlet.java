package code.figueroa.controllers.servlet.cart;

import jakarta.inject.Inject;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


import java.io.IOException;
import java.util.Map;

import code.figueroa.models.carrito.Carrito;
import code.figueroa.models.carrito.ItemCarrito;
import code.figueroa.models.producto.Producto;
import code.figueroa.services.product.ProductServices;
import code.figueroa.services.product.ProductServicesImpl;
import code.figueroa.services.shoppingcart.ShoppingCartServices;


@WebServlet({"/Carrito/Eliminar","/EliminarProductoCarritoServlet"})
public class EliminarProductoCarritoServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	
    @Inject   
    private Carrito car;
    @Inject 
	private ShoppingCartServices shopCartImpl;
    public EliminarProductoCarritoServlet() {
        super();
     
    }	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
			
		var id = request.getParameter("id") != null ? Integer.parseInt(request.getParameter("id")) : null;			
		if(car.listarCarrito().size() >0) {
			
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
				request.getRequestDispatcher( "/Vista/Catalogo_Producto").forward(request, response);
			}
		}else {
			response.sendRedirect(request.getContextPath() + "/Vista/Catalogo_Producto");
		}
		
	}

}
