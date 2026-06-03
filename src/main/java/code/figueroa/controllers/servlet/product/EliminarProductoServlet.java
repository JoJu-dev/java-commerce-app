package code.figueroa.controllers.servlet.product;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import code.figueroa.services.product.ProductServices;
import code.figueroa.services.product.ProductServicesImpl;

@WebServlet({"/Producto/Eliminar","/EliminarProductoServlet"})
public class EliminarProductoServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    public EliminarProductoServlet() {
        super();
     }

	

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		var id = (request.getParameter("id") == null) ? 0 : Integer.parseInt(request.getParameter("id"));  
		
		System.out.println("ID ->"+ id);
		
		
		ProductServices impl = new ProductServicesImpl();
		impl.DeleteProduct(id);
		response.sendRedirect(request.getContextPath()+ "/Vista/Producto");
	}
		
		
	}


