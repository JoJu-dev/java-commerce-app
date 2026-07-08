package code.figueroa.services.login;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

import code.figueroa.dto.request.SessionDTO;
import code.figueroa.models.usuario.Usuario;
import code.figueroa.services.user.UserServices;
import code.figueroa.services.user.UserServicesImpl;
import code.figueroa.validation.stringutils.StringUtils;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

public class LoginServicesImpl implements LoginServices {

	@Override
	public boolean inicioSession(String correo, String pass) {
		UserServices userService = new UserServicesImpl();
		Optional<Usuario> user = userService.buscarPorCorreo(correo);
		
		if (user.isPresent()) {
			Usuario usuarioEncontrado = user.get();
			
			
			Usuario userCredentials = new Usuario(usuarioEncontrado.getCorreo(), usuarioEncontrado.getPassword());
			
			
			return userCredentials.acceso(correo.trim().toLowerCase(), pass.trim());
		}

		return false;

	}

	@Override
	public SessionDTO getSessionUserName(HttpServletRequest req, String idSession) {
		// OPTIONAL no se utiliza para sesiones http

		HttpSession session = req.getSession();
		SessionDTO sessionName = null;

		if (session != null) {

			sessionName = (SessionDTO) session.getAttribute(idSession);
		}
		return sessionName;
	}

	@Override
	public void outSession(HttpServletRequest req, String idSession) {

		HttpSession session = req.getSession();
		if (session != null) {
			//session.removeAttribute(idSession);
			session.invalidate();
		}

	}
	
	
	public Map<String, String> ValidacionCredencialesParaLogin(String correo, String password){
		Map<String, String> errores = new HashMap<String, String>();

		StringUtils stringUtil = new StringUtils();
		
		var email = stringUtil.stringValid("email", correo);
		var pass = stringUtil.stringValid("password", password);
		
		if(email != null || pass != null  ) {
			errores.put("isTrue", "Campo Usuario o Contraseña deben de contener datos");

		}else {
		
			email = correo;
			pass = password;
		
		boolean login = inicioSession(email, pass);
		
		if(!login) {
			errores.put("isTrue", "Crededenciales incorrectas, vuelva a intentarlo");
		}
		
		}
		
		return errores;
	}

}
