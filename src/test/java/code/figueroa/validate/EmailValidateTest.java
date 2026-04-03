package code.figueroa.validate;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Arrays;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

import Validation.EmailValidate;
import code.figueroa.services.user.UserServicesImpl;

public class EmailValidateTest {
	private static EmailValidate emailValidate = new EmailValidate();

	private static UserServicesImpl userImpl = new UserServicesImpl();

	public static String[] emailList() {
		String[] emails = new String[userImpl.listar().size()];

		for (var u = 0; u < userImpl.listar().size(); u++) {

			emails[u] = userImpl.listar().get(u).getCorreo();

		}
		//System.out.println(Arrays.toString(emails));
		return emails;
	}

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

	@Test
	@DisplayName("Caso Prueba #4, Validando DNS de Correo existente")
	void EmailDomeinIsAccept() {
		assertTrue(EmailValidate.dominioIsValid("correo@gmail.com"), "El email de caso #4 debe de ser true");
	}

	@Test
	@DisplayName("Caso Prueba #5, Validando DNS de Correo Inexistente")
	void EmailDomeNotAccept() {
		assertFalse(EmailValidate.dominioIsValid("correo@empresa.com"), "El email de caso #5 debe de ser false");
	}

	@ParameterizedTest
	@MethodSource("emailList")
	@DisplayName("#5 Validando emails almacenados en lista")
	void testParametrizados(String emails) {

		assertTrue(emailValidate.EmailIsValidate(emails), "Todos los correos deben de ser validos");

	}

}
