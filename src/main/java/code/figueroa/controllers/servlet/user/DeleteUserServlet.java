package code.figueroa.controllers.servlet.user;

import java.io.IOException;

import code.figueroa.services.user.UserServices;
import code.figueroa.services.user.UserServicesImpl;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


@WebServlet({"/Usuario/Delete","/DeleteUserServlet"})
public class DeleteUserServlet extends HttpServlet {

	private static final long serialVersionUID = 1L;
	private static final UserServices userImpl = new UserServicesImpl();

    public DeleteUserServlet() {
        super();

    }





	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

			var id = Integer.parseInt(request.getParameter("id"));
	    
	        userImpl.DeleteUser(id);
	        response.sendRedirect(request.getContextPath()+ "/Usuario/DatosUsuario");
	}

}
