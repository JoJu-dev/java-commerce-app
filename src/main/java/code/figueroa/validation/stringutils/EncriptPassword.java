package code.figueroa.validation.stringutils;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class EncriptPassword {

	private static final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

	public static String BcryptPassword(String password) {

		return encoder.encode(password);
	}


    public static boolean matches(String passwordInput, String passwordHash) {
        return encoder.matches(passwordInput, passwordHash);
    }
}
