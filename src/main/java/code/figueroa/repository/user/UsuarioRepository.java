package code.figueroa.repository.user;

import code.figueroa.models.usuario.Usuario;
import code.figueroa.repository.AbstractRepository;

public interface UsuarioRepository extends AbstractRepository<Usuario>{
	
	Usuario findByEmail(String email);

}
