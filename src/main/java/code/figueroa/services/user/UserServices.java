package code.figueroa.services.user;

import java.util.List;
import java.util.Optional;

import code.figueroa.models.usuario.Rol;
import code.figueroa.models.usuario.Usuario;

public interface UserServices {

	List<Usuario> listar();

	Optional<Usuario> buscarPorCorreo(String correo);

	Usuario BusquedaPorId(Integer id);
	
	void addUsuario(Usuario usuario);

	void DeleteUser(Integer id);
	
	void UpdeteUser(Usuario u);

	List<Rol> listRol();

	Optional<Rol> buscarRol(int idRol);
}