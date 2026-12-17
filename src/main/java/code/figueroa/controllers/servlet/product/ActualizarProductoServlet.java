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
import code.figueroa.models.producto.Producto;
import code.figueroa.services.category.CategoryServices;
import code.figueroa.services.product.ProductServices;


@WebServlet({"/Producto/Actualizar","/ActualizarProductoServlet"})
public class ActualizarProductoServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
    
	 @Inject 
	 private ProductServices impl;
	 @Inject
	 CategoryServices cateImpl;
  
	 private Producto p;
    public ActualizarProductoServlet() {
        super();
    }
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
			var id= Integer.parseInt(request.getParameter("id"));		
		
			if(id != 0) {
			    p = impl.BusquedaPorId(id);
				request.setAttribute("producto", p);
				System.out.println("descripcion en actualizar "+ p.getDescripcion() + " SKU " + p.getSku());
				request.setAttribute("cate", cateImpl.findAll());
				request.getRequestDispatcher("/WEB-INF/views/productos/EditarProducto.jsp").forward(request, response);
			}
	
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		var id = Integer.parseInt(request.getParameter("id"));
		var sku = request.getParameter("sku");
		var name = request.getParameter("name");
		var descripcion = (request.getParameter("descripcion"));
		var precio = (request.getParameter("precio") == null || request.getParameter("precio").trim().isEmpty()) ? new BigDecimal(0) : new BigDecimal(request.getParameter("precio"));
		var stock = (request.getParameter("stock") == null || request.getParameter("stock").trim().isEmpty()) ? 0 : Integer.parseInt(request.getParameter("stock"));
		var idCategoria = (request.getParameter("categoria") == null ) ? 0 : Integer.parseInt(request.getParameter("categoria"));

		Categoria cate = new Categoria();
		cate.setId(idCategoria);
		
		ProductoDTO pdto = new ProductoDTO(id,sku,name,descripcion,precio, stock, cate);
		
		Map<String, String> errores  = impl.productValidationUpdate(pdto);
         
		 if(errores.isEmpty()) {
			impl.UpdeteProduct(pdto);
        	response.sendRedirect(request.getContextPath() + "/Vista/Producto");
        	 
		 }else {
			 var ID = Integer.parseInt(request.getParameter("id"));
			 request.setAttribute("erroresR", errores);
			 p = impl.BusquedaPorId(ID);
			request.setAttribute("producto", p);
			request.setAttribute("cate", cateImpl.findAll());
			request.getRequestDispatcher("/WEB-INF/views/productos/EditarProducto.jsp").forward(request, response);
		
		 }
	
		
	}

}
