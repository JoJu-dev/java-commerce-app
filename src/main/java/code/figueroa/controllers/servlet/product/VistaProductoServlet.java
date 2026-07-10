package code.figueroa.controllers.servlet.product;


import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


import java.io.IOException;
import java.util.List;

import code.figueroa.models.producto.Producto;
import code.figueroa.services.product.ProductServices;
import code.figueroa.services.product.ProductServicesImpl;
/**
 * Servlet implementation class VistaProductoServlet
 */
@WebServlet("/Vista/Producto")
public class VistaProductoServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
    
    public VistaProductoServlet() {
        super();
        
    }

	
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		ProductServices prodServ = new ProductServicesImpl();
		request.setAttribute("listaProductos", prodServ.listar());
		getServletContext().getRequestDispatcher("/WEB-INF/views/productos/DatosProducto.jsp").forward(request,
				response);

	}


	

}
