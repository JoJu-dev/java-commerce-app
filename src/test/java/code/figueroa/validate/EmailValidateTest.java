package code.figueroa.validate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

import code.figueroa.services.user.UserServicesImpl;
import code.figueroa.validation.EmailValidate;

public class EmailValidateTest {
	private static EmailValidate emailValidate = new EmailValidate();

	
	@Test
	@DisplayName("Caso de Prueba #1, Validando si email es null")
	void EmailIsNull() {

		assertFalse(emailValidate.EmailIsValidate(""), "El resultado debe de ser null");
	}

	@Test
	@DisplayName("Caso de Prueba #2, Validando Formato de email correcto")
	void EmailFormattedTrue() {
		assertTrue(emailValidate.EmailIsValidate("prueba@gmail.com"));
	}

	@Test
	@DisplayName("Caso de Prueba #3, Validando Formato de email Incorrecto")
	void EmailFormattedFalse() {
		assertFalse(emailValidate.EmailIsValidate("prueba@icloud.com"));
	}


}
