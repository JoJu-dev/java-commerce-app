package code.figueroa.services.user;

import code.figueroa.validation.EmailValidate;
import code.figueroa.validation.PassValidate;
import code.figueroa.validation.stringutils.StringUtils;

import java.sql.Connection;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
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
			 System.out.println("Imprime en user Repo findByEmeail : " + user);
			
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

	@Override
	public Map<String, String> userValidation(Usuario u) {
		
		EmailValidate emailIsValid = new EmailValidate();
		StringUtils stringUtil = new StringUtils();
		PassValidate validatePSSW = new PassValidate();
		
		Map<String, String> errores = new HashMap<String, String>();
		
		String name = stringUtil.stringValid("name",u.getNombre());
		if(name != null) {
			errores.put("name", name);
		}
		
		String lastName = stringUtil.stringValid("lastName",u.getApellido());
		
		if(lastName != null) {
			errores.put("lastName", lastName);
		}
		
		//Campo fecha no se agrega aún aqi hasta que se cree el DTO
		
		
		String nickName = stringUtil.stringValid("nickName", u.getNickName());
		
		if(nickName != null) {
			errores.put("nickName", nickName);
		}
		
		
		String email = stringUtil.stringValid("email",u.getCorreo());
		if(email != null) {
			errores.put("email",email);		
		}
		/*   Esta validación esta pendiente; para completarla se necesita recibir el id pues si el usuario quiere actualizar su correo este si puede hacerlo
		else if(emailIsValid.existEmail(u.getCorreo()) != null) {
			errores.put("email", email);
		}
		*/
		String password = stringUtil.stringValid("password", u.getPassword());
		String passwordValid = validatePSSW.validatePsw(u.getPassword()); 
		if(password != null) {
		
			errores.put("password", password);
		}else if( passwordValid != null) {
			System.out.println("Imprimiendo Password: " + passwordValid);
			errores.put("password", passwordValid);
		}
		
		//falta obtener el campo para vérificar el password este tendria que venir desde el DTO
		//String rol = stringUtil.stringValid("rol","");
		
	/*
	 * Edite el archivo de validaciones, el updateServlet , userServicesImp stringUtils aun no realice ningun request
	 * */
		
		return errores;
	}

	

}
