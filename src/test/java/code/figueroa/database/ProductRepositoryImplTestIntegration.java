package code.figueroa.database;

import java.sql.Connection;
import java.sql.SQLException;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;

public class ProductRepositoryImplTestIntegration {

	private static Connection conn;

	@BeforeEach
	@DisplayName("Se crea coneción general en el inicio de los test")
	void setup() throws SQLException {
		conn = TestDataBaseConfig.getConnectionTest();
		conn.setAutoCommit(false);
	}

	@AfterEach
	@DisplayName("realiza rollback para guardar a la base de datos y cierra Conexión")
	void close() throws SQLException {
		conn.rollback();
		conn.close();
	}

}
