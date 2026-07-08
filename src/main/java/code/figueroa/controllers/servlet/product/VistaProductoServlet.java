package code.figueroa.controllers.servlet.product;


import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


import java.io.IOException;
/**
 * Servlet implementation class VistaProductoServlet
 */
@WebServlet("/Vista/Producto")
public class VistaProductoServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
    
    public VistaProductoServlet() {
        super();
        
    }

	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		getServletContext().getRequestDispatcher("/WEB-INF/views/productos/DatosProducto.jsp").forward(request, response);
		
	}


	

}
