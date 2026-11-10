package code.figueroa.repository.category;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import javax.sql.DataSource;

import code.figueroa.config.qualifier.RepositoryJdbc;
import code.figueroa.models.producto.Categoria;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
@RepositoryJdbc
public class CategoryRepositoryImpl implements CategoryRepository{
	
	@Inject
	private DataSource dataSource;
	
	private String findAll = "SELECT id_cate, nombre_cate FROM categoria";
	
	@Override
	public List<Categoria> findAll() {
		List<Categoria> cate = new ArrayList<Categoria>();
		
		try(Connection conn = dataSource.getConnection();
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
