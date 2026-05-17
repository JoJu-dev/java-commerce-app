package code.figueroa.controllers.servlet.user;

import java.io.IOException;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import code.figueroa.dto.request.PersonaDTO;
import code.figueroa.dto.request.UsuarioDTO;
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
		
	   UserServices servicesImpl = new UserServicesImpl();
	   
	   PersonaDTO perDTO = new PersonaDTO(name,lastName, dateOfBirth);
	   UsuarioDTO userDTO = new UsuarioDTO(nickName,email , password, confirmPassword, rol,perDTO);
	   
		Map<String, String> errores = servicesImpl.userValidation(userDTO);
		if (errores.isEmpty()) {
			
			servicesImpl.addUsuario(userDTO);
			response.sendRedirect(request.getContextPath() + "/Usuario/DatosUsuario");
		
		} else {
			request.setAttribute("erroresR", errores);
			request.getRequestDispatcher("/WEB-INF/views/usuarios/Registro.jsp").forward(request, response);

		}

	}

}
