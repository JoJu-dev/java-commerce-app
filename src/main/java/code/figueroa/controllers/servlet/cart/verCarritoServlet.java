package code.figueroa.controllers.servlet.cart;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

import code.figueroa.models.carrito.Carrito;

/**
 * Servlet implementation class verCarritoServlet
 */
@WebServlet({"/Carrito/Listar","/verCarritoServlet"})
public class verCarritoServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
   
    public verCarritoServlet() {
        super();
       
    }


	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	
		HttpSession sessionCar = request.getSession();
		Carrito car = (Carrito) sessionCar.getAttribute("carro");

		if (car != null) {

			if (car.getCarrito().size() != 0) {
				getServletContext().getRequestDispatcher("/WEB-INF/views/carrito/Carrito.jsp").forward(request,response);
			} else {
				{
				    sessionCar.removeAttribute("carrito");
				    response.sendRedirect(request.getContextPath() + "/Vista/Catalogo_Producto");
				}
			}

		}

		if (car == null) {
			request.getSession().invalidate();
			response.sendRedirect(request.getContextPath() + "/listaProductos.jsp");
		}
	}
	
}
