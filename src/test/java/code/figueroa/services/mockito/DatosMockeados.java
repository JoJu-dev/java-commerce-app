package code.figueroa.services.mockito;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

import code.figueroa.models.usuario.Rol;
import code.figueroa.models.usuario.Usuario;

public class DatosMockeados {
    public final static List<Rol> listRol= Arrays.asList (new Rol(1,"Admin","Usuario Administrador"),new Rol(1,"Usuario","Usuario cliente"));
    
	public final static List<Usuario> listUser = Arrays.asList(
			new Usuario(1,"juanita","felix", LocalDate.of(1999,8,14),"juana","juana@gmai.com","Ju123456",listRol.get(0)),
			new Usuario(2,"junito","limon", LocalDate.of(1995,8,26),"juanin","juan@gmai.com","Ju123456",listRol.get(0)),
			new Usuario(3,"juanita","felix", LocalDate.of(1999,8,14),"juana","juana@gmai.com","Ju123456",listRol.get(0)),
			new Usuario(4,"junito","limon", LocalDate.of(1995,8,26),"juanin","juan@gmai.com","Ju123456",listRol.get(0)),
			new Usuario(5,"juanita","felix", LocalDate.of(1999,8,14),"juana","juana@gmai.com","Ju123456",listRol.get(0))
			);
	
}
