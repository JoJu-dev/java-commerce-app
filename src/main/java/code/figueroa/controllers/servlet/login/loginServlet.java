package code.figueroa.controllers.servlet.login;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

import code.figueroa.dto.request.SessionDTO;
import code.figueroa.models.usuario.Usuario;
import code.figueroa.services.login.LoginServices;
import code.figueroa.services.login.LoginServicesImpl;
import code.figueroa.services.user.UserServices;
import code.figueroa.services.user.UserServicesImpl;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

/**
 * Servlet implementation class loginServlet
 */
@WebServlet({ "/login", "/loginServlet.html", "/panel" })
public class loginServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		var user = request.getParameter("email");
		var password = request.getParameter("password");

		LoginServicesImpl credenciales = new LoginServicesImpl();
		Map<String, String> errores = credenciales.ValidacionCredencialesParaLogin(user, password);

		if (errores.isEmpty()) {

			UserServices usuarioServices = new UserServicesImpl();
			Optional<Usuario> usuarioCapturado = usuarioServices.buscarPorCorreo(user);

			if (usuarioCapturado.isPresent()) {

				Usuario usuario = usuarioCapturado.get();
				SessionDTO dto = new SessionDTO(usuario.getId(), usuario.getNombre(), usuario.getApellido(),
						usuario.getCorreo(), usuario.getRol());

				HttpSession session = request.getSession();
				session.setAttribute("usuario", dto);// Guarda atributo en la session de usuario.
				
				if(usuario.getRol().Nombre().equals("Administrador")) {
				response.sendRedirect(request.getContextPath() + "/DashboardServlet");// Se realiza una nueva petición.
				}
				else {
					response.sendRedirect(request.getContextPath() + "/listaProductos.jsp");
				}
			}
		} else {

			request.setAttribute("errores", errores);// Guarda el atributo solo durante la peticion actual
			request.getRequestDispatcher("login.jsp").forward(request, response);// solicitud intermamente dentro del

		}

	}

}
