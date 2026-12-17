package code.figueroa.controllers.servlet.product;

import jakarta.inject.Inject;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.Map;

import code.figueroa.dto.request.ProductoDTO;
import code.figueroa.models.producto.Categoria;
import code.figueroa.services.category.CategoryServices;
import code.figueroa.services.product.ProductServices;

/**
 * Servlet implementation class RegistroProductoServlet
 */
@WebServlet("/Producto/Registro")
public class RegistroProductoServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
	@Inject
	private ProductServices impl;
	@Inject
	CategoryServices cate;
	
    public RegistroProductoServlet() {
        super();
        
    }


	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		
		request.setAttribute("listCate", cate.findAll());
		System.out.println("ListaCategoria " + cate.findAll());
		getServletContext().getRequestDispatcher("/WEB-INF/views/productos/RegistroProducto.jsp").forward(request,response);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		var sku = request.getParameter("sku");
		var name = request.getParameter("name");
		var descripcion =  request.getParameter("descripcion");
		var precio = (request.getParameter("precio") == null || request.getParameter("precio").trim().isEmpty()) ? new BigDecimal(0) : new BigDecimal(request.getParameter("stock"));
		var stock = (request.getParameter("stock") == null || request.getParameter("stock").trim().isEmpty()) ? 0 : Integer.parseInt(request.getParameter("stock"));
		var idCategoria = (request.getParameter("categoria") == null ) ? 0 : Integer.parseInt(request.getParameter("categoria"));
	    System.out.println(idCategoria);
		Categoria cateProd = new Categoria();
		cateProd.setId(idCategoria);
		
		ProductoDTO pdto = new ProductoDTO(sku,name,descripcion,precio, stock, cateProd);
		
		Map<String, String> errores  = impl.productValidationSave(pdto);
         
		 
         if(errores.isEmpty()) {
		 
        	impl.addProduct(pdto);
        	response.sendRedirect(request.getContextPath() + "/Vista/Producto");
        	 
		 }else {
			 request.setAttribute("listCate", cate.findAll());
				System.out.println("ListaCategoria else " + cate.findAll());
			 request.setAttribute("erroresR", errores);
			 request.getRequestDispatcher("/WEB-INF/views/productos/RegistroProducto.jsp").forward(request, response);
		 }
	
		
		
	}

}
