package code.figueroa.repository.user;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

import code.figueroa.database.DBConnection;
import code.figueroa.models.usuario.Usuario;
import code.figueroa.repository.AbstractRepository;

public class UserRepositoryImpl implements UsuarioRepository{
	

	@Override
	public List<Usuario> findAll() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Usuario findId(Integer id) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void save(Usuario t) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void update(Usuario t) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public Usuario softDeleteById(Integer id) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Usuario findByEmail(String email) {
		// TODO Auto-generated method stub
		return null;
	}
	

	 
	
}
