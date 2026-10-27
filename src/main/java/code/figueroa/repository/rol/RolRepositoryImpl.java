package code.figueroa.repository.rol;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import javax.sql.DataSource;

import code.figueroa.config.qualifier.RepositoryJdbc;
import code.figueroa.config.qualifier.RepositoryJpa;
import code.figueroa.models.usuario.Rol;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
@RepositoryJdbc
@ApplicationScoped
public class RolRepositoryImpl implements RolRepository{
	
	@Inject
	private DataSource dataSource;
	
	private static String findAllIdRolSQL = "SELECT id_rol, nombre, descripcion FROM rol";	
	

	@Override
	public List<Rol> findAll() {
	
		List<Rol> rolList =  new ArrayList<Rol>();
	
		
		try (Connection conn = dataSource.getConnection();
				PreparedStatement stmt = conn.prepareStatement(findAllIdRolSQL);
				ResultSet rs = stmt.executeQuery();) {

			while (rs.next()) {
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
