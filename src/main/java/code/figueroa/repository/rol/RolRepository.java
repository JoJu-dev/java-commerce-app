package code.figueroa.repository.rol;

import java.util.List;

import code.figueroa.models.usuario.Rol;

public interface RolRepository {

	List<Rol> findAll();
	
}
