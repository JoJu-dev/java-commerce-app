package code.figueroa.services.user;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import code.figueroa.dto.request.UsuarioDTO;
import code.figueroa.models.usuario.Rol;
import code.figueroa.models.usuario.Usuario;

public interface UserServices {

	List<Usuario> listar();

	Optional<Usuario> buscarPorCorreo(String correo);

	Usuario BusquedaPorId(Integer id);
	
	void addUsuario(Usuario usuario);

	void DeleteUser(Integer id);
	
	void UpdeteUser(UsuarioDTO dto);

	Map<String, String> userValidation(Integer id, UsuarioDTO dto);
	
	
	List<Rol> listRol();

	Optional<Rol> buscarRol(int idRol);
}