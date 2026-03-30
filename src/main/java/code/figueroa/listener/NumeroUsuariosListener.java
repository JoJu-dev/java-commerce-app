package code.figueroa.listener;

import jakarta.servlet.annotation.WebListener;
import jakarta.servlet.http.HttpSessionEvent;
import jakarta.servlet.http.HttpSessionListener;

@WebListener
public class NumeroUsuariosListener implements HttpSessionListener {

	private static int numeroUsuariosOnline = 0;

	@Override
	public void sessionCreated(HttpSessionEvent se) {

		NumeroUsuariosListener.numeroUsuariosOnline++;
	}

	@Override
	public void sessionDestroyed(HttpSessionEvent se) {
		NumeroUsuariosListener.numeroUsuariosOnline--;
	}

	public static int obtenerNumeroUsuarios() {
		return numeroUsuariosOnline;
	}

}
