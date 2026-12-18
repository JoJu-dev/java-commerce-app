package code.figueroa.validation;

import java.util.Optional;

import org.apache.commons.validator.routines.EmailValidator;

import jakarta.enterprise.context.ApplicationScoped;
@ApplicationScoped
public class EmailValidate {
	

	private static String dominiosGmail[] = { "@gmail.com", "@hotmail.com", "@outlook.com", ".com.gt", ".gt" };

	EmailValidator emailValidate = EmailValidator.getInstance();

	
	public boolean validationEmail(String email) {
		
		if (emailValidate.isValid(email) && dominioIsValid(email)) {

			return true;
		}

		
		return false;
	}
	
	
	public boolean EmailIsValidate(String email) {

		if (emailValidate.isValid(email) && dominioIsValid(email)) {

			return true;
		}

		return false;
	}

	private static boolean dominioIsValid(String email) {

		for (var i = 0; i <= dominiosGmail.length - 1; i++) {

			if (email.endsWith(dominiosGmail[i])) {
				return true;
			}
		}
		return false;
	}
	

}
