package code.figueroa.controllers.servlet.product;

import jakarta.inject.Inject;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import code.figueroa.services.product.ProductServices;

@WebServlet({"/Producto/Eliminar","/EliminarProductoServlet"})
public class EliminarProductoServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
    
	@Inject
	private ProductServices impl;
	
    public EliminarProductoServlet() {
        super();
     }

	

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		var id = (request.getParameter("id") == null) ? 0 : Integer.parseInt(request.getParameter("id"));  
    
		impl.DeleteProduct(id);
		response.sendRedirect(request.getContextPath()+ "/Vista/Producto");
	}
		
		
	}


