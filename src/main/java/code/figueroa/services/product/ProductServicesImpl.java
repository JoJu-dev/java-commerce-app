package code.figueroa.services.product;

import java.math.BigDecimal;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.sql.DataSource;

import code.figueroa.dto.request.ProductoDTO;
import code.figueroa.models.producto.Producto;
import code.figueroa.repository.product.ProductRepository;
import code.figueroa.repository.product.ProductRepositoryImpl;
import code.figueroa.validation.stringutils.StringUtils;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class ProductServicesImpl implements ProductServices {

	@Inject
	private DataSource dataSource;
	
	@Override
	public List<Producto> listar() {

		List<Producto> listPro = new ArrayList<Producto>();

		try (Connection conn = dataSource.getConnection()) {

			ProductRepository impl = new ProductRepositoryImpl(conn);

			listPro = impl.findAll();

		} catch (Exception e) {
			e.printStackTrace();
		}

		return listPro;
	}

	@Override
	public Producto BusquedaPorId(Integer id) {

		Producto p = new Producto();

		if (id < 0 && id > listar().size()) {
			System.out.println("Producto no encontrado");
		}

		try (Connection conn = dataSource.getConnection()) {

			ProductRepository impl = new ProductRepositoryImpl(conn);

			p = impl.findId(id);

		} catch (Exception e) {
			e.printStackTrace();
		}

		return p;
	}
	
	
	public Producto BusquedaPorSKU(String sku) {

		Producto p = new Producto();

		if (sku == null || sku.isBlank()) {
			System.out.println("Producto no encontrado");
		}

		try (Connection conn = dataSource.getConnection()) {

			ProductRepository impl = new ProductRepositoryImpl(conn);

			p = impl.findSKU(sku);

		} catch (Exception e) {
			e.printStackTrace();
		}

		return p;
	}
	

	@Override
	public void addProduct(ProductoDTO p) {
		
		Producto product = new Producto();
		
		product.setSku(StringUtils.letraInicialMayuscula(p.getSku().trim()));
		product.setNombre(StringUtils.letraInicialMayuscula(p.getNombre().trim()));
		product.setDescripcion(StringUtils.letraInicialMayuscula(p.getDescripcion().trim()));
		product.setPrecio(p.getPrecio());
		product.setStock(p.getStock());
		product.setCategoria(p.getCategoria());
		
		try ( Connection conn = dataSource.getConnection()){
			
			ProductRepository Impl = new ProductRepositoryImpl(conn);
			Impl.save(product);
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		

	}

	@Override
	public void DeleteProduct(Integer id) {
		
		try(Connection conn = dataSource.getConnection()){
			
			ProductRepository impl = new ProductRepositoryImpl(conn);
			
			impl.softDeleteById(id);
			
		}catch(SQLException e) {
			e.printStackTrace();
		}

	}

	@Override
	public void UpdeteProduct(ProductoDTO p) {
			
		Producto product = new Producto();
		product.setSku(StringUtils.letraInicialMayuscula(p.getSku().trim()));
		product.setNombre(StringUtils.letraInicialMayuscula(p.getNombre().trim()));
		product.setDescripcion(StringUtils.letraInicialMayuscula(p.getDescripcion().trim()));
		//BigDecimal precio = new BigDecimal(p.getPrecio());
		product.setPrecio(p.getPrecio());
		product.setStock(p.getStock());
		product.setCategoria(p.getCategoria());
	    product.setId(p.getId());
	    
		try ( Connection conn = dataSource.getConnection()){
			
			ProductRepository Impl = new ProductRepositoryImpl(conn);
			Impl.update(product);
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	

	}
	
	@Override
	public void AddStock(String sku, Integer nuevoStock) {

		Producto pSku = BusquedaPorSKU(sku);
		pSku.addStock(nuevoStock);
		
		try(Connection conn = dataSource.getConnection()) {
			
			ProductRepository Impl = new ProductRepositoryImpl(conn);
			Impl.addStock(sku, pSku.getStock());
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		
		

		
	}


	@Override
	public Map<String, String> productValidationSave(ProductoDTO p) {

		Map<String, String> errores = new HashMap<String, String>();
		StringUtils utils = new StringUtils();

		var SKU = utils.stringValid("SKU", p.getSku());
       
		
		if (SKU != null) {
			errores.put("SKU", SKU);
		}else {		 
		Producto pSku = BusquedaPorSKU(p.getSku()); 
		if ( p.getId() != pSku.getId() && (p.getSku().equals(pSku.getSku()))) {
			errores.put("SKU", "SKU ya existe en la Base de datos");
		}
		
		}

		// Producto descriopción si puede estar vacio (null)

		ValidacionesSimples(p, errores, utils);		

		return errores;
	}
	
	@Override
	public Map<String, String> productValidationUpdate(ProductoDTO p) {

		Map<String, String> errores = new HashMap<String, String>();
		StringUtils utils = new StringUtils();

		var SKU = utils.stringValid("SKU", p.getSku());
       
		
		if (SKU != null) {
			errores.put("SKU", SKU);
		}else {		 
		Producto pSku = BusquedaPorId(p.getId()); //De esta forma se puede editar el sku
		if ( p.getId() != pSku.getId() && !(p.getSku().equals(pSku.getSku()))) {
			errores.put("SKU", "SKU ya existe en la Base de datos");
		}
		
		}
		
		ValidacionesSimples(p, errores, utils);
		

		return errores;
	}

	private void ValidacionesSimples(ProductoDTO p, Map<String, String> errores, StringUtils utils) {
		var name = utils.stringValid("name", p.getNombre());

		if (name != null) {
			errores.put("name", name);
		}

		// Producto descriopción si puede estar vacio (null)

		var precio = p.getPrecio();

		// Esta validación se utiliza cuando se agrega producto
		if (precio.compareTo(BigDecimal.ZERO) <= 0) {

			errores.put("precio", "Precio debe de ser mayor a cero");
		}

		var stock = p.getStock();
		// Esta validación se utiliza cuando se agrega producto
		// No se puede agregar un producto con stock 0

		if (stock <= 0) {

			errores.put("stock", "Stock debe de ser mayor a cero");
		}

		var IDcategoria = p.getCategoria().getId();

		if (IDcategoria < 1 ) {
			errores.put("idCategoria", "Seleccione un id para categoría");
		}
	}

	
}
