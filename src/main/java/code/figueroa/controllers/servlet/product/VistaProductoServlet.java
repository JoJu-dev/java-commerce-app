package code.figueroa.controllers.servlet.product;

import jakarta.jms.Session;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

import code.figueroa.dto.request.SessionDTO;
import code.figueroa.dto.request.UsuarioDTO;
import code.figueroa.models.usuario.Usuario;
import code.figueroa.services.login.LoginServices;
import code.figueroa.services.login.LoginServicesImpl;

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
