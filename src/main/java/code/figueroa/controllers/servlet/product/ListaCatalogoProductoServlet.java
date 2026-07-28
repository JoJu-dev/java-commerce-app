package code.figueroa.controllers.servlet.product;


import jakarta.inject.Inject;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


import java.io.IOException;

import code.figueroa.services.product.ProductServices;
import code.figueroa.services.product.ProductServicesImpl;
import code.figueroa.services.shoppingcart.ShoppingCartServices;

/**
 * Servlet implementation class VistaProductoServlet
 */
@WebServlet("/Vista/Catalogo_Producto")
public class ListaCatalogoProductoServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
    
	@Inject
	private ShoppingCartServices cartImpl;
	public ListaCatalogoProductoServlet() {
        super();
        
    }

	
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		ProductServices prodServ = new ProductServicesImpl();
		request.setAttribute("listaProductos", prodServ.listar());
		request.setAttribute("CantidadCarrito", cartImpl.cantidadProdctosPorItem());
		
		request.getRequestDispatcher("/listaProductos.jsp").forward(request, response);

	}


	

}
