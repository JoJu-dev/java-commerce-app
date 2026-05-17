package code.figueroa.repository.rol;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import code.figueroa.models.usuario.Rol;

public class RolRepositoryImpl implements RolRepository{
	
	
	private static String findAllIdRolSQL = "SELECT id_rol, nombre, descripcion FROM rol";
	
	
	private  Connection conn;
	public RolRepositoryImpl(Connection conn) {
		this.conn = conn;
	}
	

	@Override
	public List<Rol> findAll() {
	
		List<Rol> rolList =  new ArrayList<Rol>();
	
		
	 try(
			 PreparedStatement stmt = conn.prepareStatement(findAllIdRolSQL);
			 ResultSet rs = stmt.executeQuery();
		) {
		 
		 while(rs.next()) {
			Rol rol = new Rol();
			 rol.updateIdRol(rs.getInt("id_rol"));
			 rol.updateNombre_rol(rs.getString("nombre"));
			 rol.updateDescripcion(rs.getString("descripcion"));
			 rolList.add(rol);			 
		 }
		 
	} catch (SQLException e) {
			e.printStackTrace();
	}
		
		
		return rolList;
	}

}
