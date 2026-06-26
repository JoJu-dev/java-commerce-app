package code.figueroa.validate;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import code.figueroa.validation.PassValidate;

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
	
	

}
