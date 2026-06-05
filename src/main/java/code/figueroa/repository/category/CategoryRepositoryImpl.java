package code.figueroa.repository.category;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import code.figueroa.models.producto.Categoria;

public class CategoryRepositoryImpl implements CategoryRepository{
	
	private Connection conn;
	
	
	private String findAll = "SELECT id_cate, nombre_cate FROM categoria";
	
	public CategoryRepositoryImpl(Connection conn) {
		this.conn = conn;
	}
	

	@Override
	public List<Categoria> findAll() {
		List<Categoria> cate = new ArrayList<Categoria>();
		
		try(
			PreparedStatement stmt = conn.prepareStatement(findAll);
			ResultSet rs = stmt.executeQuery();
			){
			
			while(rs.next()) {
				Categoria c = new Categoria();
				c.setId(rs.getInt("id_cate"));
				c.setNombre(rs.getString("nombre_cate"));
				cate.add(c);
			}
			
		}catch(SQLException e) {
			e.printStackTrace();
		}
		
		
		return cate;
	}

}
