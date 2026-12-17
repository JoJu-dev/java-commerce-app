package code.figueroa.services.product;

import java.math.BigDecimal;



import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

import code.figueroa.config.qualifier.RepositoryJpa;
import code.figueroa.dto.request.ProductoDTO;
import code.figueroa.models.producto.Producto;
import code.figueroa.repository.product.ProductRepository;
import code.figueroa.validation.stringutils.StringUtils;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class ProductServicesImpl implements ProductServices {

	@Inject
	@RepositoryJpa
	private ProductRepository repo;
	
	@Override
	public List<Producto> listar() {

			return repo.findAll();
	}

	@Override
	public Producto BusquedaPorId(Integer id) {

		if (id < 0 && id > listar().size()) {
			System.out.println("Producto no encontrado");
		}

		return repo.findId(id);
	}
	
	@Override
	public Producto BusquedaPorSKU(String sku) {

		if (sku == null || sku.isBlank()) {
			System.out.println("Producto no encontrado");
		}
	
		return  repo.findSKU(sku);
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
		product.setActivo(true);
		repo.save(product);

	}

	@Override
	public void DeleteProduct(Integer id) {
			
			repo.softDeleteById(id);
			
	}

	@Override
	public void UpdeteProduct(ProductoDTO p) {
			
		Producto product = new Producto();
		System.out.println("Sku recibido del dto en services " + p.getSku() + " " + p.getId());
		product.setSku(StringUtils.letraInicialMayuscula(p.getSku().trim()));
		product.setNombre(StringUtils.letraInicialMayuscula(p.getNombre().trim()));
		product.setDescripcion(StringUtils.letraInicialMayuscula(p.getDescripcion().trim()));
		//BigDecimal precio = new BigDecimal(p.getPrecio());
		product.setPrecio(p.getPrecio());
		product.setStock(p.getStock());
		product.setCategoria(p.getCategoria());
	    product.setId(p.getId());
	    
			
			repo.update(product);
			
	}
	
	@Override
	public void AddStock(String sku, Integer nuevoStock) {
		Producto pSku = BusquedaPorSKU(sku);
		pSku.addStock(nuevoStock);

		repo.addStock(sku, pSku.getStock());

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
		System.out.println("psku " + pSku +" " + " p.getId "+p.getId());
		if (  pSku != null ) {
			errores.put("SKU", "SKU ya existe en la Base de datos");
		}
		
		}

		// Producto descripción sí puede estar vacio (null)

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
			boolean skuExists = isExistsSku(p.getSku(), p.getId());
			if(skuExists) {
			errores.put("SKU", "SKU ya existe en la Base de datos");
			}

		
		}
		
		ValidacionesSimples(p, errores, utils);
		

		return errores;
	}
	
	private boolean isExistsSku(String sku, Integer id) {
		
		for (Producto p : listar()) {
		
			if(p.getSku().equals(sku) && !p.getId().equals(id)) {
				return true;
			}
			
		}
		
		return false;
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
