package code.figueroa.validate;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import code.figueroa.validation.PassValidate;
import code.figueroa.validation.stringutils.EncriptPassword;

public class PasswordValidateTest {
	
	
	@Nested
	@DisplayName("ClaseTest validar password")
	class PasswordValidationCharacteristics{
		
		private static String password = "12P123pp";
		
		@Test
		@DisplayName("Test password contiene al menos una letra mayúscula")
		void contieneAlMenosUnaLetraMayuscul() {
			
			assertTrue(PassValidate.contieneMayusculas(password), " Test debe de retornar true, password contiene Mayúsculas");
		}
		
		@Test
		@DisplayName("Test password contiene al menos un carácter")
		void contieneAlMenosUnaLetra() {
			
			assertTrue(PassValidate.contieneCaracteres(password),"test debe retornar true, password contiene un caracter");
		}
		
		@Test
		@DisplayName("Test password contiene al menos una letra mayúscula")
		void contieneAlMenosUnDigito() {
			
			assertTrue(PassValidate.contieneDigito(password), "test debe retornar true, contiene almenos una mayúscula");
		}
		
		@Test
		@DisplayName("Test password contiene longiud de carácteres aceptable")
		void contieneTamanioAceptable() {
			
			assertTrue(PassValidate.tamanoAceptado(password),"test debe retornar true, password contiene una longitud de 8");
		}
		
		@Test
		@DisplayName("Test password no esta en lista Negra")
		void noEstaEnBlackList() {
			
			assertFalse(PassValidate.blackListPssw(password),"test debe de retornar false, password no esta en lista negra");
		}	
		
		@Test
		@DisplayName("Test password cumple con todas las carácteristicas para ser válido")
		void probandoFuncionIsValid() {
			var password = "Pru3b@1.";
			
			assertTrue(PassValidate.PSSWIsValid(password), "password cumple con las especificaciones");
			
		}
		
	}
	
	@Nested
	@DisplayName("TestClass para evaluar el comportamiento de encriptación de password")
	class PasswordEncrypt{
	
		@Test
		@DisplayName("Test verificando encriptación a password ")
		void passwordEncrypt() {
			String password = "Jaim3123456";
			String hash = EncriptPassword.BcryptPassword(password);
		
			assertNotNull(hash, "Debería de encontrar un valor en el hash");
			var x = EncriptPassword.matches("Jaim3123456", hash);
			System.out.println("test : " + EncriptPassword.matches("Jaim3123456", hash) + " x "+ x);
			assertTrue(EncriptPassword.matches("Jaim3123456", hash));
		}
		
		@Test
		@DisplayName("Test verificando comportamiento de igualdad entre password de entrada y password en la BD ")
		void passwordEncryptMatches() {
			String passwordInput = "admin123";
			String passwordBD = "admin123";
			String hash = EncriptPassword.BcryptPassword(passwordInput);
			
			
			assertTrue(EncriptPassword.matches(passwordBD, hash), "Debería de encontrar un valor en el hash");
			
		}
		
	
		@Test
		@DisplayName("Test verificando comportamiento de coincidencia entre password de entrada y password en la BD diferentes ")
		void passwordEncryptMatchesFalse() {
			String passwordInput = "admin123";
			String passwordBD = "admin111";
			String hash = EncriptPassword.BcryptPassword(passwordInput);
			
			
			assertFalse(EncriptPassword.matches(passwordBD, hash), "Debería de dar como resultado false, no coinciden los hash");
			
		}
		
		@Test
		@DisplayName("Test verificando comportamiento de coincidencia entre password sin encriptar y password encryptado ")
		void passwordNoEncrypt() {
			String passwordInput = "admin123";
			String passwordBD = "admin111";
			String hash = EncriptPassword.BcryptPassword(passwordInput);
			
			
			assertFalse(EncriptPassword.matches(passwordBD, hash), "Debería de dar como resultado false, no coinciden los hash");
			
		}
		
		@Test
		@DisplayName("Test verificando comportamiento de encriptación del mispo password dos veces ")
		void twoPasswordEncrypt() {
			String passwordInput = "admin123";
			String hash1 = EncriptPassword.BcryptPassword(passwordInput);
			String hash2 = EncriptPassword.BcryptPassword(passwordInput);
			
			
			assertNotEquals(hash1,hash2);
			
		}
	}
	

}
