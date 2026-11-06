package code.figueroa.repository.product;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import javax.sql.DataSource;

import code.figueroa.config.qualifier.RepositoryJdbc;
import code.figueroa.models.producto.Categoria;
import code.figueroa.models.producto.Producto;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@RepositoryJdbc
@ApplicationScoped
public class ProductRepositoryImpl implements ProductRepository {

	@Inject
	private DataSource dataSource;

	private static String productList = "SELECT id_produ, sku, nombre_produ, p.descripcion as descripcion_produ, p.precio as precio,"
			+ " p.stock as stock, p.activo as activo, c.id_cate as id_cate ,"
			+ " c.nombre_cate as nombre_cate, c.descripcion_cate as descripcion_cate"
			+ " FROM producto p JOIN categoria c on p.id_categoria = c.id_cate";
	
	private static String productID = "SELECT id_produ, sku, nombre_produ, p.descripcion as descripcion_produ, p.precio as precio,"
			+ " p.stock as stock, p.activo as activo, c.id_cate as id_cate ,"
			+ " c.nombre_cate as nombre_cate, c.descripcion_cate as descripcion_cate"
			+ " FROM producto p JOIN categoria c on p.id_categoria = c.id_cate where id_produ = ?";
	
	private static String prodcutSKU = "SELECT id_produ, sku, nombre_produ, p.descripcion as descripcion_produ, p.precio as precio,"
			+ " p.stock as stock, p.activo as activo ,c.id_cate as id_cate ,c.nombre_cate as nombre_cate, c.descripcion_cate as descripcion_cate"
			+ " FROM producto p JOIN categoria c on p.id_categoria = c.id_cate WHERE sku = ?";
	
	private static String productSave = "INSERT INTO producto (sku, nombre_produ, descripcion, precio, stock, id_categoria, activo)"
			+ "VALUES (?,?, ? ,? ,?,?, ? )";
	
	private static String productUpdate = "UPDATE producto SET sku = ?, nombre_produ = ?, descripcion = ?, precio = ?, stock = ?, id_categoria = ?"
			+ "WHERE id_produ = ?";
	
	private static String addProductStock = "UPDATE producto SET stock = ? where sku = ?";
	
	private static String deleteSoft = "UPDATE producto SET activo = 0 WHERE id_produ = ?";
	
	
	@Override
	public List<Producto> findAll() {
		List<Producto> listProduct = new ArrayList<Producto>();

		try (Connection conn = dataSource.getConnection();
				PreparedStatement stmt = conn.prepareStatement(productList);
				ResultSet rs = stmt.executeQuery();) {

			while (rs.next()) {
				Producto prod = createProduct(rs);
				listProduct.add(prod);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return listProduct;
	}


	@Override
	public Producto findId(Integer id) {
		Producto p = null;
		try (Connection conn = dataSource.getConnection(); 
			 PreparedStatement stmt = conn.prepareStatement(productID);) {
			stmt.setInt(1, id);

			try (ResultSet rs = stmt.executeQuery()) {
				if (rs.next()) {
					p = createProduct(rs);
				}
			} catch (Exception e) {
				e.printStackTrace();
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return p;
	}

	@Override
	public Producto findSKU(String sku) {
		Producto p = null;

		try (Connection conn = dataSource.getConnection(); 
			 PreparedStatement stmt = conn.prepareStatement(prodcutSKU)) {
			stmt.setString(1, sku);

			try (ResultSet rs = stmt.executeQuery()) {

				if (rs.next()) {
					p = createProduct(rs);
				}

			} catch (Exception e) {
				e.printStackTrace();
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return p;
	}

	@Override
	public void save(Producto p) {

		try (Connection conn = dataSource.getConnection();
			 PreparedStatement stmt = conn.prepareStatement(productSave, Statement.RETURN_GENERATED_KEYS);) {

			saveProd(p, stmt);
			stmt.executeUpdate();
			returnGenerateID(p, stmt);

		} catch (SQLException e) {

		}

	}
	
	@Override
	public void update(Producto p) {

		try (Connection conn = dataSource.getConnection(); 
			 PreparedStatement stmt = conn.prepareStatement(productUpdate)

		) {
			stmt.setString(1, p.getSku());
			stmt.setString(2, p.getNombre());
			stmt.setString(3, p.getDescripcion());
			stmt.setBigDecimal(4, p.getPrecio());// Se guarda como BigDecimal
			stmt.setInt(5, p.getStock());
			stmt.setInt(6, p.getCategoria().getId());
			stmt.setInt(7, p.getId());
			stmt.executeUpdate();

		} catch (Exception e) {
			e.printStackTrace();
		}

	}
	
	@Override
	public void addStock(String sku, Integer cantidad) {
		try (Connection conn = dataSource.getConnection();
			 PreparedStatement stmt = conn.prepareStatement(addProductStock)) {
			stmt.setInt(1, cantidad);
			stmt.setString(2, sku);
			stmt.executeUpdate();

		} catch (Exception e) {
			e.printStackTrace();
		}
	
	}
	

	@Override
	public void softDeleteById(Integer id) {

		try (Connection conn = dataSource.getConnection();
			 PreparedStatement stmt = conn.prepareStatement(deleteSoft)) {
			stmt.setInt(1, id);
			stmt.executeUpdate();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	private Producto createProduct(ResultSet rs) throws SQLException {
		Producto prod = new Producto();
		prod.setId(rs.getInt("id_produ"));
		prod.setSku(rs.getString("sku"));
		prod.setNombre(rs.getString("nombre_produ"));
		prod.setDescripcion(rs.getString("descripcion_produ"));
		prod.setPrecio(rs.getBigDecimal("precio"));
		prod.setStock(rs.getInt("stock"));
		prod.setActivo(rs.getBoolean("activo"));
		Categoria cate = new Categoria();
		cate.setId(rs.getInt("id_cate"));
		cate.setNombre(rs.getString("nombre_cate"));
		cate.setDescripcion(rs.getString("descripcion_cate"));
		prod.setCategoria(cate);
		return prod;
	}

	private void saveProd(Producto p, PreparedStatement stmt) throws SQLException {
		stmt.setString(1, p.getSku());
		stmt.setString(2, p.getNombre());
		stmt.setString(3, p.getDescripcion());
		stmt.setBigDecimal(4, p.getPrecio());//Se guarda como BigDecimal
		stmt.setInt(5,p.getStock());
		stmt.setBoolean(6, p.getActivo());
		stmt.setInt(7,p.getCategoria().getId());
	}
	
	private void returnGenerateID(Producto p, PreparedStatement stmt) throws SQLException {
		ResultSet rs = stmt.getGeneratedKeys();
		if(rs.next()) {
			p.setId(rs.getInt(1));
		}
	}






}
