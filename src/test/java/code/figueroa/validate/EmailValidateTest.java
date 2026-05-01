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

import code.figueroa.models.usuario.Usuario;
import code.figueroa.services.user.UserServicesImpl;
import code.figueroa.validation.EmailValidate;

public class EmailValidateTest {
	private static EmailValidate emailValidate = new EmailValidate();

	private static UserServicesImpl userImpl = new UserServicesImpl();

	public static String[] emailList() {
		String[] emails = new String[userImpl.listar().size()];

		for (var u = 0; u < userImpl.listar().size(); u++) {

			emails[u] = userImpl.listar().get(u).getCorreo();

		}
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

	@ParameterizedTest
	@MethodSource("emailList")
	@DisplayName("#5 Validando emails almacenados en lista")
	void testParametrizados(String emails) {

		assertTrue(emailValidate.EmailIsValidate(emails), "Todos los correos deben de ser validos");

	}
	
	
	@Test
	@DisplayName("Caso #6 validando existencia de correo electronico")
	void validandoExistenciaEmail() {
		Usuario user = userImpl.listar().get(1);
		assertTrue(emailValidate.isExistEmail(user.getCorreo()),"Email existe , debería retorna true");
		
	}
	
	
	@Disabled
	@Test
	@DisplayName("Caso de Prueba #5, Validando Formato de email Incorrecto")
	void EmailExeption() {
		IllegalArgumentException ex = assertThrows(
		        IllegalArgumentException.class,
		        () -> emailValidate.EmailIsValidate("prueba@icloud.com")
		    );

		assertEquals("Dominio de email no permitido",ex.getMessage());
		

	}


}
