package code.figueroa.database;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import code.figueroa.models.producto.Categoria;
import code.figueroa.repository.category.CategoryRepository;
import code.figueroa.repository.category.CategoryRepositoryImpl;

public class CategoryRepositoryImplTestIntegration {
	
	
	private static Connection conn;
	CategoryRepository impl;

	@BeforeEach
	@DisplayName("Se crea coneción general en el inicio de los test")
	void setup() throws SQLException {
		conn = TestDataBaseConfig.getConnectionTest();
		conn.setAutoCommit(false);
	}
/*
	@AfterEach
	@DisplayName("realiza rollback para guardar a la base de datos y cierra Conexión")
	void close() throws SQLException {
		conn.rollback();
		conn.close();
	}

	@Test
	@DisplayName("Test Para verificar Categoría")
	void testFindAllCategory() {
		impl = new CategoryRepositoryImpl(conn);
		List<Categoria> cL = impl.findAll();
		
		assertEquals("Gaming", cL.get(0).getNombre(), "En el indice 0 de la lista esta el nombre Gaming por lo tanto deben de coincidir");
		
		
		
	}
	
*/
}
