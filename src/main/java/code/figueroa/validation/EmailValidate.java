package code.figueroa.validation;

import java.util.Optional;

import org.apache.commons.validator.routines.EmailValidator;

import code.figueroa.models.usuario.Usuario;
import code.figueroa.services.user.UserServices;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class EmailValidate {
	
	@Inject
	UserServices userImpl;

	private static String dominiosGmail[] = { "@gmail.com", "@hotmail.com", "@outlook.com", ".com.gt", ".gt" };

	EmailValidator emailValidate = EmailValidator.getInstance();

	
	public String validationEmail(String email) {
		
		if (emailValidate.isValid(email) && dominioIsValid(email)) {

			return null;
		}

		
		return "Correo no válido intente con un correo diferente";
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
	
	public String existEmail(String email) {
		//UserServices userImpl = new UserServicesImpl();
		
		Optional<Usuario> getEmail = userImpl.buscarPorCorreo(email);
		
		if(getEmail.isPresent()) {
			
			return "Intente con un email diferente";
		}
		
		return null;
	}
	
	
	public boolean isExistEmail(String email) {
		
		//UserServices userImpl = new UserServicesImpl();
		
		Optional<Usuario> getEmail = userImpl.buscarPorCorreo(email);
		
		if(getEmail.isPresent()) {
			return true;
		}
		
		return false;
	}

}
