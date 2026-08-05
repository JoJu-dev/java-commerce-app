package code.figueroa.filter.login;

import java.io.IOException;

import code.figueroa.dto.request.SessionDTO;
import code.figueroa.services.login.LoginServices;
import code.figueroa.services.login.LoginServicesImpl;
import jakarta.inject.Inject;
import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebFilter({ "/Usuario/*","/Producto/*","/Vista/*","/Carrito/*","/DashboardServlet", "/FilterSession" }) // Rutas url donde se aplica el filtro 1 - n
public class FilterSession extends HttpFilter implements Filter {// El paquete que se importa es del jakarta.servlet

	@Inject
	LoginServices getSessionLogin;
	
	public FilterSession() {
		super();

	}

	@Override
	public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
			throws IOException, ServletException {
	
		SessionDTO sesionU = getSessionLogin.getSessionUserName((HttpServletRequest) request, "usuario");

		if (sesionU != null) {

	        HttpServletResponse resp = (HttpServletResponse) response;

	        resp.setHeader("Cache-Control","no-cache, no-store, must-revalidate");
	        resp.setHeader("Pragma", "no-cache");
	        resp.setDateHeader("Expires", 0);
			chain.doFilter(request, response);

		} else {
			((HttpServletResponse) response)
					.sendRedirect(((HttpServletRequest) request).getContextPath() + "/login.jsp");
		}

	}
}
