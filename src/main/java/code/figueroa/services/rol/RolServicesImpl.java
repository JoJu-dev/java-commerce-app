package code.figueroa.services.rol;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import code.figueroa.database.DBConnection;
import code.figueroa.models.usuario.Rol;
import code.figueroa.repository.rol.RolRepository;
import code.figueroa.repository.rol.RolRepositoryImpl;

public class RolServicesImpl implements RolServices{

	

	
	
	@Override
	public List<Rol> listRol() {
		
		List<Rol> rolList = new ArrayList<Rol>();
		try(Connection conn = DBConnection.getConnection()){
			
			RolRepository rolRepo = new RolRepositoryImpl(conn);
			
			rolList = rolRepo.findAll();
			
			
		}catch (SQLException e) {
			e.printStackTrace();
		}
		
		
		
		
		return rolList;
	}

}
