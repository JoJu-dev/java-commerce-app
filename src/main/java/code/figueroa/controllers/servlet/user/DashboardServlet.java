package code.figueroa.controllers.servlet.user;

import java.io.IOException;

import code.figueroa.listener.NumeroUsuariosListener;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


@WebServlet("/DashboardServlet")
public class DashboardServlet extends HttpServlet {



    public DashboardServlet() {
        super();

    }


	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {


		int numeroUsuarios = NumeroUsuariosListener.obtenerNumeroUsuarios();

			request.setAttribute("nUsuarios", numeroUsuarios);
			request.getRequestDispatcher("/Dashboard.jsp").forward(request, response);

		}

}
