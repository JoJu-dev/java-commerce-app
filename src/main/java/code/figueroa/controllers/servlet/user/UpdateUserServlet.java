package code.figueroa.controllers.servlet.user;

import java.io.IOException;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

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

@WebServlet({ "/Usuario/Actualizar", "/UpdateUserServlet" })
public class UpdateUserServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private static final UserServices userImpl = new UserServicesImpl();

	public UpdateUserServlet() {
		super();
	}

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		var id = Integer.parseInt(request.getParameter("id"));

		Optional<Usuario> getUser = userImpl.BusquedaPorId(id);
		if (getUser.isPresent()) {
			request.setAttribute("Usuario", getUser.get());
		}

		request.getRequestDispatcher("/WEB-INF/views/usuarios/Editar.jsp").forward(request, response);
		System.out.println("Sesion de usuario creada en el post de editar" + getUser.isPresent());

	}

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		EmailValidate eValidate = new EmailValidate();
		PassValidate pValidate = new PassValidate();
		var accion = request.getParameter("accion");

		var id = Integer.parseInt(request.getParameter("id"));

		Optional<Usuario> getUser = userImpl.BusquedaPorId(id);

		Usuario user = getUser.get();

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

		UserServices userServicesImpl = new UserServicesImpl();
		List<Rol> listRol = userServicesImpl.listRol();

		if (name == null || name.isBlank()) {
			errores.put("name", "Campo Nombre no puede estar vacio");
		}
		if (lastName == null || lastName.isBlank()) {
			errores.put("lastName", "Ingrese Apellido");
		}
		if (dateOfBirth == null || dateOfBirth.isBlank()) {
			errores.put("dateOfBirth", "Seleccione fecha de Nacimiento");
		}
		if (nickName == null || nickName.isBlank()) {
			errores.put("nickName", "Agrege un nickName (alias)");
		}
		if (email == null || email.isBlank()) {
			errores.put("email", "Ingrese email");
		} else if (!eValidate.EmailIsValidate(email)) {
			errores.put("email", "Email no es válido en este sistema");

		} else if (eValidate.isExistEmail(email) && (id != getUser.get().getId()) ) {
			errores.put("email", "Email ya existe");
		}
		if (password == null || password.isBlank()) {
			errores.put("password", "Agrege password");
		} else if (!pValidate.PSSWIsValid(password)) {
			errores.put("password",
					"La contraseña no es válida. Debe tener al menos 8 caracteres, incluir una letra mayúscula, una minúscula, un número.");
		}
		if (confirmPassword == null || confirmPassword.isEmpty()) {
			errores.put("confirmPassword", "Agregue Password");
		} else if (!confirmPassword.equals(password)) {
			errores.put("confirmPassword", "password no coincide");
		} else if (!pValidate.PSSWIsValid(confirmPassword)) {
			errores.put("password",
					"La contraseña no es válida. Debe tener al menos 8 caracteres, incluir una letra mayúscula, una minúscula, un número.");
		}
		if (rol > 3 || rol <= 0) {
			errores.put("rol", "Agrege un rol correctamente");
		}

		if (errores.isEmpty()) {

			if (user.getNombre().equalsIgnoreCase(name)) {
				user.updateNombre(user.getNombre());
			} else {
				user.updateNombre(name);
			}

			if (user.getApellido().equals(lastName)) {
				user.updateApellido(user.getApellido());
			} else {
				user.updateApellido(lastName);
			}
			LocalDate fechaNacimiento = LocalDate.parse(dateOfBirth);
			if (user.getFechaNacimiento().equals(fechaNacimiento)) {
				user.updatefechaNacimeitno(user.getFechaNacimiento());
			} else {
				user.updatefechaNacimeitno(fechaNacimiento);
			}
			if (user.getNickName().equals(nickName)) {
				user.updateNickName(user.getNickName());
			} else {
				user.updateNickName(nickName);
			}
			if (user.getCorreo().equals(email)) {

				user.updateCorreo(user.getCorreo());
			} else {
				user.updateCorreo(email);
			}

			if (user.getPassword().equals(password)) {
				user.updatePassword(user.getPassword());
			} else {
				user.updatePassword(password);
			}

			rol = switch (rol) {
			case 1 -> rol = 0;
			case 2 -> rol = 1;
			case 3 -> rol = 2;
			default -> rol;
			};
			Rol accessRol = listRol.get(rol);

			if (user.getRol().equals(accessRol)) {
				user.updateRol(user.getRol());
			} else {
				user.updateRol(accessRol);
			}

			response.sendRedirect(request.getContextPath() + "/Usuario/DatosUsuario");

		} else {

			request.setAttribute("Usuario", getUser.get());
			request.setAttribute("ErroresUp", errores);
			request.getRequestDispatcher("/WEB-INF/views/usuarios/Editar.jsp").forward(request, response);
			return;
		}

	}
}
