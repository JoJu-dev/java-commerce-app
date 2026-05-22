package code.figueroa.database;

import java.sql.Connection;
import java.sql.SQLException;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;

public class ProductRepositoryImplTestIntegration {

	@BeforeEach
	@DisplayName("Se crea coneción general en el inicio de los test")
	void setup() throws SQLException {
			Connection conn  =  TestDataBaseConfig.getConnectionTest();
			conn.setAutoCommit(false);
	}
	
	
}
