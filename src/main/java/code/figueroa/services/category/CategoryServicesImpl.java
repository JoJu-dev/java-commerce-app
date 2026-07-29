package code.figueroa.services.category;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import code.figueroa.database.DBConnection;
import code.figueroa.models.producto.Categoria;
import code.figueroa.repository.category.CategoryRepository;
import code.figueroa.repository.category.CategoryRepositoryImpl;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class CategoryServicesImpl implements CategoryServices {

	@Override
	public List<Categoria> findAll() {
		List<Categoria> cList = new ArrayList<Categoria>();
		try(Connection conn = DBConnection.getConnection()){
			
			CategoryRepository Impl = new CategoryRepositoryImpl(conn);
			cList = Impl.findAll();
			
		}catch(SQLException e) {
			e.printStackTrace();
		}
		
		return cList;
	}

}
