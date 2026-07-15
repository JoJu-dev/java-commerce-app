package code.figueroa.controllers.servlet.product;


import jakarta.jms.Session;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

import code.figueroa.models.carrito.Carrito;
import code.figueroa.services.product.ProductServices;
import code.figueroa.services.product.ProductServicesImpl;
import code.figueroa.services.shoppingcart.ShoppingCartServices;
import code.figueroa.services.shoppingcart.ShoppingCartServicesImpl;

/**
 * Servlet implementation class VistaProductoServlet
 */
@WebServlet("/Vista/Catalogo_Producto")
public class ListaCatalogoProductoServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
    
    public ListaCatalogoProductoServlet() {
        super();
        
    }

	
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		ProductServices prodServ = new ProductServicesImpl();
		request.setAttribute("listaProductos", prodServ.listar());
		HttpSession session = request.getSession();
		Carrito car = (Carrito) session.getAttribute("carro");
		ShoppingCartServices cartImpl = new ShoppingCartServicesImpl(car);
		
		if(car != null) {
		request.setAttribute("CantidadCarrito", cartImpl.cantidadProdctosPorItem());
		}else {
			request.setAttribute("CantidadCarrito", 0);
		}
		//getServletContext().getRequestDispatcher("/WEB-INF/listaProductos.jsp").forward(request,response);
		request.getRequestDispatcher("/listaProductos.jsp").forward(request, response);

	}


	

}
