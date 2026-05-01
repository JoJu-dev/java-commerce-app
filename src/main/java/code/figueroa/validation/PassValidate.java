package code.figueroa.validation;

import java.util.List;
import java.util.ArrayList;
import java.util.Arrays;

public class PassValidate {

	private static List<String> blackListPassword = Arrays.asList("123456", "password", "123456789", "12345678",
			"12345", "qwerty", "abc123", "password1", "admin", "123123");

	public String validatePsw(String pass) {

		if (PSSWIsValid(pass)) {
			return null;
		}

		return "La contraseña no es válida. Debe tener al menos 8 caracteres, incluir una letra mayúscula, una minúscula, un número.";
	}

	public static boolean PSSWIsValid(String p) {

		return !blackListPssw(p) && contieneCaracteres(p) && contieneDigito(p) && tamanoAceptado(p)
				&& contieneMayusculas(p);
	}

	public static boolean blackListPssw(String pssw) {

		return blackListPassword.contains(pssw);

	}

	public static boolean contieneMayusculas(String pssw) {

		for (var p = 0; p < pssw.length(); ++p) {
			var c = pssw.charAt(p);

			if (Character.isUpperCase(c)) {
				return true;
			}
		}

		return false;
	}

	public static boolean contieneCaracteres(String pssw) {
		for (int c = 0; c < pssw.length(); ++c) {
			var caracter = pssw.charAt(c);
			if (Character.isLetter(caracter)) {
				return true;
			}
		}

		return false;

	}

	public static boolean contieneDigito(String pssw) {

		for (int c = 0; c < pssw.length(); ++c) {
			var caracter = pssw.charAt(c);
			if (Character.isDigit(caracter)) {
				return true;
			}
		}

		return false;

	}

	public static boolean tamanoAceptado(String pssw) {

		return pssw.length() >= 8;
	}

}
