package code.figueroa.controllers.servlet.user;

import java.io.IOException;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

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
		Usuario getUser = userImpl.BusquedaPorId(id);
        request.setAttribute("Usuario", getUser);
		request.getRequestDispatcher("/WEB-INF/views/usuarios/Editar.jsp").forward(request, response);
	}

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		
		var id = Integer.parseInt(request.getParameter("id"));
      
		Usuario user = userImpl.BusquedaPorId(id);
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
	
		PersonaDTO perDTO = new PersonaDTO(name,lastName,dateOfBirth);
		UsuarioDTO userDTO = new UsuarioDTO(id, nickName, email, password, confirmPassword, rol,perDTO ); 
		
		UserServices userServices = new UserServicesImpl();
		Map<String, String> errores = userServices.userValidation(userDTO);
		
	if (errores.isEmpty()) {
		
		    userServices.UpdeteUser(userDTO);
			response.sendRedirect(request.getContextPath() + "/Usuario/DatosUsuario");
			

		} else {

			request.setAttribute("Usuario", user);
			request.setAttribute("ErroresUp", errores);
			request.getRequestDispatcher("/WEB-INF/views/usuarios/Editar.jsp").forward(request, response);
			return;
		}

	}
}
