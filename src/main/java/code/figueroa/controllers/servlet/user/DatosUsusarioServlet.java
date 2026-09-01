package code.figueroa.controllers.servlet.user;

import java.io.IOException;

import code.figueroa.services.user.UserServices;
import jakarta.inject.Inject;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet({"/Usuario/DatosUsuario", "/DatosUsuario.html"})
public class DatosUsusarioServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;


	@Inject
	UserServices usuarioList;
	
    public DatosUsusarioServlet() {
        super();

    }


	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		request.setAttribute("listaUsuarios",  usuarioList.listar());

		getServletContext().getRequestDispatcher("/WEB-INF/views/usuarios/DatosUsuario.jsp").forward(request, response);

	}



}
