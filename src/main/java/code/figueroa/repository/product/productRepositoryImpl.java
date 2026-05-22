package code.figueroa.repository.product;

import java.sql.Connection;
import java.util.List;

import code.figueroa.models.producto.Producto;

public class ProductRepositoryImpl implements ProductRepository {

	private Connection connection;

	public ProductRepositoryImpl(Connection conn) {
		this.connection = conn;

	}

	@Override
	public List<Producto> findAll() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Producto findId(Integer id) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void save(Producto t) {
		// TODO Auto-generated method stub

	}

	@Override
	public void update(Producto t) {
		// TODO Auto-generated method stub

	}

	@Override
	public Producto softDeleteById(Integer id) {
		// TODO Auto-generated method stub
		return null;
	}

}
