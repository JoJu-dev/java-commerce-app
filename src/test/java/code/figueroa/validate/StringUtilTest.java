package code.figueroa.validate;

import static org.junit.jupiter.api.Assertions.assertEquals;


import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import code.figueroa.validation.stringutils.StringUtils;

public class StringUtilTest {

	@Nested
	class TestlettraInicialMayuscula{
		
		@Test
		@DisplayName("Convirtiendo letra inicial a mayúscula con todas las letras de entrada en minúscula")
		void converInitialUppercasiWithLowercase() {
			
			var nombre = "jose";
			
			assertEquals("Jose", StringUtils.letraInicialMayuscula(nombre),"test debe de convertir letra inicial a mayúscula");					
		}
		
		@Test
		@DisplayName("Convirtiendo letra inicial a mayúscula con todas las letras de entrada en mayúscula")
		void converInitialUppercasiWithUppercase() {
			
			var nombre = "JOSÉ";
			
			assertEquals("José", StringUtils.letraInicialMayuscula(nombre),"test debe de convertir solo letra inicial a mayúscula");		
		}
		
		
		@Test
		@DisplayName("Convirtiendo cadena con mayúsculas y minúsculas en una cadena con inicial Mayúscula")
		void converLetterLower_UpperInitialUppercase() {
			
			var nombre = "jOSé";
			
			assertEquals("José", StringUtils.letraInicialMayuscula(nombre),"test debe de convertir solo letra inicial a mayúscula");		
		}
	}
	
	
}
