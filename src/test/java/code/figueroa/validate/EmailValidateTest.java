package code.figueroa.validate;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class EmailValidateTest {
	

	@Test
	@DisplayName("Caso de Prueba #1, Validando si email es null")
	void EmailIsNull() {}

	
	@Test
	@DisplayName("Caso de Prueba #2, Validando Formato de email correcto")
	void EmailFormattedTrue() {}
	


	@Test
	@DisplayName("Caso de Prueba #3, Validando Formato de email Incorrecto")
	void EmailFormattedFalse() {}
	

	@Test 
	@DisplayName("Caso Prueba #4, Validando DNS de Correo")
	void EmailDomeinAccept() {}

}
