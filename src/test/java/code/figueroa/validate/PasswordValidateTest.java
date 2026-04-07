package code.figueroa.validate;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import Validation.PassValidate;

public class PasswordValidateTest {
	
	@Test
	@DisplayName("#1 Probando validez de la contraseña")
	void passIsValid() {
		var password = "Pru3b@1.";
		
		assertFalse(PassValidate.blackListPssw(password), "Deveria de ser false");
		assertTrue(PassValidate.contieneCaracteres(password), "si contiene carácteres");
		assertTrue(PassValidate.contieneDigito(password), "contiene números");
		assertTrue(PassValidate.tamanoAceptado(password), "tamano aceptado");
		
	}
	
	@Test
	@DisplayName("#2 Probando contraseña que no cumple las reglas")
	void passIsNotValid() {
		var password = "abc123458";
		
		assertFalse(PassValidate.blackListPssw(password), "Deveria de ser false");// sera true solo cuando contrasela contenga la contrasena
		assertTrue(PassValidate.contieneCaracteres(password), "si contiene carácteres");
		assertTrue(PassValidate.contieneDigito(password), "contiene números");
		assertTrue(PassValidate.tamanoAceptado(password), "tamano aceptado");
		
	}
	
	@Test
	@DisplayName("#3 Probando funcion final de contraseña")
	void probandoFuncionIsValid() {
		var password = "Pru3b@1.";
		
		assertTrue(PassValidate.PSSWIsValid(password), "deberia de pasar este Password");
		
	}

}
