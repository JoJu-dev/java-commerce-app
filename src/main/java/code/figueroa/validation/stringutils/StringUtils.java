package code.figueroa.validation.stringutils;

public class StringUtils {
	
	
	
	public String stringValid(String name,String text) {
		
		if(text == null || text.isBlank()) {
			return "Campo " + name + " No puede estar vacio";
		}
		
		return null;
	}
	
	public static String letraInicialMayuscula(String cadena) {
		
		StringBuilder sb = new StringBuilder();
		String inicial = cadena.substring(0, 1);
		sb.append(cadena.toLowerCase());
		sb.replace(0, 1, inicial.toUpperCase());
		
		return sb.toString();
	}

}
