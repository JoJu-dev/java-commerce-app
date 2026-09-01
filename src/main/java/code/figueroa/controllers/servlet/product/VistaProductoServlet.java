package code.figueroa.controllers.servlet.product;


import jakarta.inject.Inject;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


import java.io.IOException;

import code.figueroa.services.product.ProductServices;

/**
 * Servlet implementation class VistaProductoServlet
 */
@WebServlet("/Vista/Producto")
public class VistaProductoServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
    
	@Inject
	ProductServices prodServ;
	
    public VistaProductoServlet() {
        super();
        
    }

	
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		request.setAttribute("listaProductos", prodServ.listar());
		getServletContext().getRequestDispatcher("/WEB-INF/views/productos/DatosProducto.jsp").forward(request,response);

	}


	

}
