package code.figueroa.database;

import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.sql.Connection;
import java.sql.SQLException;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class DBConnectionTest {

	@Test
	@DisplayName("Verificación de conexion a base de datos")
	void pruebaConexion() {
	System.out.println("DB_URL" + System.getenv("BDECO").trim()); //Probando si
		// reconoce la variable de entorno
		//System.out.println(java.sql.DriverManager.getDrivers().hasMoreElements()); // true driver cargado, false, no hay
																					// driver

		try (Connection conn = DBConnection.getInstance()) {

			assertNotNull(conn, "No deberia ser null");

		} catch (SQLException e) {
			
			e.getMessage();
			e.printStackTrace();

		}

	}

}
