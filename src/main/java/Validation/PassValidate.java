package Validation;

import java.util.List;
import java.util.ArrayList;
import java.util.Arrays;

public class PassValidate {

	private static List<String> blackListPassword = Arrays.asList( "123456", "password", "123456789", "12345678", "12345",
    	    "qwerty", "abc123", "password1", "admin", "123123");
	
	
    
    
    public static boolean PSSWIsValid(String p) {
    	
    	return !blackListPssw(p) && contieneCaracteres(p) && contieneDigito(p) && tamanoAceptado(p);
    }
    
    
	public static boolean blackListPssw(String pssw) {
		
		return blackListPassword.contains(pssw);
			
	}
	
	public static boolean contieneCaracteres(String pssw) {

		for (int c = 0; c < pssw.length(); c++) {
			var caracter = pssw.charAt(c);
			if (Character.isLetter(caracter)) {
				return true;
			}
		}

		return false;

	}

	public static boolean contieneDigito(String pssw) {

		for (int c = 0; c < pssw.length(); c++) {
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
