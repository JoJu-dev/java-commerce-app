package code.figueroa.services.product;

import java.sql.Connection;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import code.figueroa.database.DBConnection;
import code.figueroa.models.producto.Producto;
import code.figueroa.models.usuario.Usuario;
import code.figueroa.repository.product.ProductRepository;
import code.figueroa.repository.product.ProductRepositoryImpl;

public class ProductServicesImpl implements ProductServices {

	@Override
	public List<Producto> listar() {
		
		List<Producto> listPro = new ArrayList<Producto>();
		
		try (Connection conn =  DBConnection.getConnection()){
			
			
			ProductRepository impl = new ProductRepositoryImpl(conn);
			
			listPro =  impl.findAll();
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		return listPro;
	}

	@Override
	public Producto BusquedaPorId(Integer id) {
		
		Producto p = new Producto();
		
		if(id < 0 && id > listar().size()) {
			System.out.println("Producto no encontrado");
		}
		
		try (Connection conn = DBConnection.getConnection()){
			
			ProductRepository impl = new ProductRepositoryImpl(conn);
			
			p = impl.findId(id);
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		return p;
	}

	@Override
	public void addProduct(Producto p) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void DeleteProduct(Integer id) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void UpdeteProduct(Producto p) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public Map<String, String> productValidation(Producto p) {
		// TODO Auto-generated method stub
		return null;
	}

}
