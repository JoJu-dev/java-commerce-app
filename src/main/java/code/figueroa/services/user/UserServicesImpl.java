package code.figueroa.services.user;

import code.figueroa.validation.stringutils.StringUtils;

import java.sql.Connection;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import code.figueroa.database.DBConnection;
import code.figueroa.models.usuario.Rol;
import code.figueroa.models.usuario.Usuario;
import code.figueroa.repository.user.UserRepositoryImpl;

public class UserServicesImpl implements UserServices {

	private List<Rol> listRols = new ArrayList<>();
	{
		listRols.add(new Rol(1, "Administrador", "Usuario Administrador"));
		listRols.add(new Rol(2, "Cliente", "Usuario comprador"));
		listRols.add(new Rol(3, "User", "Usuario vendedor"));

	}
	private Rol rolAdmin = listRols.get(0);
	private Rol rolCliente = listRols.get(1);
	private Rol rolUser = listRols.get(2);

	public static List<Usuario> UserList = new ArrayList<>();
	{
		if (UserList.isEmpty()) {
			UserList.add(new Usuario(1, "Pepito", "Alcantara", LocalDate.of(1998, 4, 30), "Pepi", "pepi@gmail.com",
					"pepi123", rolAdmin));
			UserList.add(new Usuario(2, "Luis", "Manzanares", LocalDate.of(1986, 2, 3), "Wicho", "luis@gmail.com",
					"luis123", rolCliente));
			UserList.add(new Usuario(3, "Parito", "Cantara", LocalDate.of(1998, 4, 30), "Paparito", "parito@gmail.com",
					"parito123", rolUser));

		}
	}
	
	
   // private static Connection connection = DBConnection.getInstance();
	//private static UserRepositoryImpl userRepositoryImpl = new UserRepositoryImpl(connection);

	@Override
	public List<Usuario> listar() {
             
		List<Usuario> listUser = new ArrayList<Usuario>();
		try(
				Connection conn = DBConnection.getConnection()
				) {
			
			UserRepositoryImpl userRepositoryImpl = new UserRepositoryImpl(conn);
			listUser =  userRepositoryImpl.findAll();

			
		} catch (SQLException e) {
			 e.printStackTrace();
		}
	
		return listUser;
	}

	@Override
	public Optional<Usuario> buscarPorCorreo(String correo) {
			Usuario user= null;
		try ( Connection connection = DBConnection.getConnection()){
			
			UserRepositoryImpl userRepositoryImpl = new UserRepositoryImpl(connection);
			user = userRepositoryImpl.findByEmail(correo);
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		 System.out.println("Imprime en user Repo : " + user);
		return  Optional.ofNullable(user); //listar().stream().filter(co -> co.getCorreo().equals(correo)).findAny();
	}

	@Override
	public Usuario BusquedaPorId(Integer id) {
		Usuario user = new Usuario();
		try (Connection conn = DBConnection.getConnection()){
			
			UserRepositoryImpl userRepo = new UserRepositoryImpl(conn);
			user = userRepo.findId(id);
			
		} catch (SQLException e) {
		   e.printStackTrace();
		}
		
		return user;//userRepositoryImpl.findId(id);

	}

	@Override
	public void addUsuario(Usuario usuario) {

		usuario.updateNombre(StringUtils.letraInicialMayuscula(usuario.getNombre()).trim());
		usuario.updateApellido(StringUtils.letraInicialMayuscula(usuario.getApellido()).trim());
		usuario.updateNickName(StringUtils.letraInicialMayuscula(usuario.getNickName().trim()));
		usuario.updateCorreo(usuario.getCorreo().toLowerCase().trim());

		try (Connection conn = DBConnection.getConnection()){
			
			UserRepositoryImpl userRepo = new UserRepositoryImpl(conn);
			
			userRepo.save(usuario);
			
		} catch (SQLException e) {
			  e.printStackTrace();
		}
	}

	@Override
	public void DeleteUser(Integer id) {
		//Usuario user = BusquedaPorId(id);

		try (Connection conn  = DBConnection.getConnection()) {
			
			UserRepositoryImpl userRepo = new UserRepositoryImpl(conn);
			userRepo.softDeleteById(id);
			
		} catch (SQLException e) {
			  e.printStackTrace();
		}
	}

	
	@Override
	public void UpdeteUser(Usuario u) {
		try(Connection conn = DBConnection.getConnection()){
			
			UserRepositoryImpl userRepo = new UserRepositoryImpl(conn);
			
			userRepo.update(u);
			
		} catch (SQLException e) {
			  e.printStackTrace();
		}
		
	}
	
	@Override
	public List<Rol> listRol() {
		return this.listRols;
	}

	@Override
	public Optional<Rol> buscarRol(int idRol) {
		return listRols.stream().filter(rol -> rol.IdRol() == idRol).findAny();
	}

	

}
