package code.figueroa.controllers.servlet.cart;

import jakarta.inject.Inject;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

import code.figueroa.models.carrito.Carrito;

/**
 * Servlet implementation class verCarritoServlet
 */
@WebServlet({"/Carrito/Listar","/verCarritoServlet"})
public class verCarritoServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
   
	@Inject 
	private Carrito car;
   
    public verCarritoServlet() {
        super();
       
    }

 
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	
		if (car.getCarrito().size() != 0) {

			getServletContext().getRequestDispatcher("/WEB-INF/views/carrito/Carrito.jsp").forward(request, response);

		} else {
			response.sendRedirect(request.getContextPath() + "/Vista/Catalogo_Producto");
		}
	}
	
}
