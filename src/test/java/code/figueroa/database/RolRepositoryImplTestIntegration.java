package code.figueroa.database;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import code.figueroa.models.usuario.Rol;
import code.figueroa.repository.rol.RolRepository;
import code.figueroa.repository.rol.RolRepositoryImpl;
import jakarta.validation.constraints.AssertTrue;

public class RolRepositoryImplTestIntegration {
	
	private Connection conTest;
	private static RolRepository rolRepoImpl;
	@BeforeEach
	@DisplayName("Agreganco la conexión a base de datos cada vez que se inicien los test")
	void setup() throws SQLException {
		conTest = TestDataBaseConfig.getConnectionTest();
		conTest.setAutoCommit(false);
	}

	@AfterEach
	@DisplayName("Cerrando la conexión a base de datos y regresando el estado de la DB cada vez que se inicien los test")
	void rollback() throws SQLException {
		conTest.rollback();
		conTest.commit();
	}
	
	@Test
	@DisplayName("Probando Método rolFindAll")
	 void testFindAll() {
		rolRepoImpl = new RolRepositoryImpl(conTest);
		List<Rol> rolList = rolRepoImpl.findAll();
       
		assertTrue(rolList.size() > 0, "La lista de rol debe de ser mayor a 0");
		assertEquals(1, rolList.get(0).IdRol(), "El resultado a evaluar deve coincidir ");
		
	
	}
	
}
