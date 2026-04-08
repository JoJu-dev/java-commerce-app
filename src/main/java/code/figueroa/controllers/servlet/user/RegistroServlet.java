package code.figueroa.controllers.servlet.user;

import java.io.IOException;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import code.figueroa.models.usuario.Rol;
import code.figueroa.models.usuario.Usuario;
import code.figueroa.services.user.UserServices;
import code.figueroa.services.user.UserServicesImpl;
import code.figueroa.validation.EmailValidate;
import code.figueroa.validation.PassValidate;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet({ "/Usuario/Registro", "/RegistroServlet" })
public class RegistroServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	public RegistroServlet() {
		super();

	}

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		getServletContext().getRequestDispatcher("/WEB-INF/views/usuarios/Registro.jsp").forward(request, response);

	}

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		EmailValidate eValidate = new EmailValidate();
		PassValidate pValidate = new PassValidate();
		
		var name = request.getParameter("name");
		var lastName = request.getParameter("lastName");
		var dateOfBirth = request.getParameter("dateOfBirth");
		var nickName = request.getParameter("nickName");
		var email = request.getParameter("email");
		var password = request.getParameter("password");
		var confirmPassword = request.getParameter("confirmPassword");
		var rol = (!(request.getParameter("rol") != null) || !request.getParameter("rol").trim().isEmpty())
				? Integer.parseInt(request.getParameter("rol"))
				: 0;
	
		Map<String, String> errores = new HashMap<>();
		if (name == null || name.isBlank()) {
			errores.put("name", "Agrege nombre");
		}
		if (lastName == null || lastName.isBlank()) {
			errores.put("lastName", "Agrege Apellido");
		}
		if (dateOfBirth == null || dateOfBirth.isBlank()) {
			errores.put("dateOfBirth", "Seleccione fecha de Nacimiento");
		}
		if (nickName == null || nickName.isBlank()) {
			errores.put("nickName", "Agrege un nickName (alias)");
		}
		if (email == null || email.isBlank()) {
			errores.put("email", "Agrege email");
		}else if(!eValidate.EmailIsValidate(email)){
			errores.put("email", "Email no es válido en este sistema");
			
		}else if(eValidate.isExistEmail(email)) {
			errores.put("email", "Email ya existe");
		}
		if (password == null || password.isBlank()) {
			errores.put("password", "Agrege password");
		}else if(!pValidate.PSSWIsValid(password)){
			errores.put("password", "La contraseña no es válida. Debe tener al menos 8 caracteres, incluir una letra mayúscula, una minúscula, un número.");
		}
		if((confirmPassword == null || confirmPassword.isEmpty())) {
			errores.put("confirmPassword", "Agregue Password");
		}else if (!confirmPassword.equals(password)) {
			errores.put("confirmPassword", "password no coincide");
		}else if(!pValidate.PSSWIsValid(confirmPassword)){
			errores.put("confirmPassword", "La contraseña no es válida. Debe tener al menos 8 caracteres, incluir una letra mayúscula, una minúscula, un número.");
		}
		if (rol > 2 && rol <= 0 || rol == 0) {
			errores.put("rol", "Seleccione un rol correctamente");
		}

		rol = switch (rol) {
		case 1 -> rol = 0;
		case 2 -> rol = 1;
		case 3 -> rol = 2;
		default -> rol;
		};
		if (errores.isEmpty()) {
			UserServices userServicesImpl = new UserServicesImpl();
			List<Rol> listRol = userServicesImpl.listRol();
			Rol accessRol = listRol.get(rol);
			LocalDate fechaNacimiento = LocalDate.parse(dateOfBirth);

			Usuario userAdd = new Usuario(name, lastName, fechaNacimiento, nickName, email, password, accessRol);
			
			userServicesImpl.addUsuario(userAdd);

			response.sendRedirect(request.getContextPath() + "/Usuario/DatosUsuario");
		} else {
			request.setAttribute("erroresR", errores);
			request.getRequestDispatcher("/WEB-INF/views/usuarios/Registro.jsp").forward(request, response);

		}

	}

}
