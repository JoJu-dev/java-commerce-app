package code.figueroa.controllers.servlet.product;

import jakarta.inject.Inject;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import code.figueroa.services.product.ProductServices;



@WebServlet({"/Producto/Actualizar/Stock","/ActualizarStockServlet"})
public class ActualizarStockServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
    
	 @Inject 
	 private ProductServices impl;
	    
   
    public ActualizarStockServlet() {
        super();
        
    }


	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		request.getServletContext().getRequestDispatcher("/WEB-INF/views/productos/DatosProducto.jsp").forward(request, response);
		
	}

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		var skuModal = request.getParameter("sku");
		var stock = Integer.parseInt(request.getParameter("cantidad"));
				
	    impl.AddStock(skuModal, stock);
		
	    response.sendRedirect(request.getContextPath()+ "/Vista/Producto");
		
	}

}
