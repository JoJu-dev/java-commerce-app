package code.figueroa.services.mockito;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;


import code.figueroa.models.producto.Categoria;
import code.figueroa.models.producto.Producto;
import code.figueroa.models.usuario.Rol;
import code.figueroa.models.usuario.Usuario;

public class DatosMockeados {
    public final static List<Rol> listRol= Arrays.asList (new Rol(1,"Admin","Usuario Administrador"),new Rol(1,"Usuario","Usuario cliente"));
    
	public final static List<Usuario> listUser = Arrays.asList(
			new Usuario(1,"juanita","felix", LocalDate.of(1999,8,14),"juana","juana@gmail.com","Ju123456",listRol.get(0)),
			new Usuario(2,"junito","limon", LocalDate.of(1995,8,26),"juanin","juan@gmail.com","Ju123456",listRol.get(0)),
			new Usuario(3,"juanita","felix", LocalDate.of(1999,8,14),"juana","felix@gmail.com","Ju123456",listRol.get(0)),
			new Usuario(4,"limon","limon", LocalDate.of(1995,8,26),"limon","limon@gmail.com","Ju123456",listRol.get(0)),
			new Usuario(5,"nita","felix", LocalDate.of(1999,8,14),"nita","nita@gmail.com","Ju123456",listRol.get(0))
			);
	
	
	public final static List<Categoria> listCategory = Arrays.asList(
		    new Categoria(1, "Cate P", "Categoria de prueba"),
		    new Categoria(2, "Cate A", "Categoria de alimentos"),
		    new Categoria(3, "Cate T", "Categoria de tecnologia")
		    );
	
	public final static List<Producto> listProduct = Arrays.asList(
		    new Producto("PRU01", "Producto Prueba", "Descripción del producto 1",
		        new BigDecimal("12.50"), 12, listCategory.get(0)),

		    new Producto("PRU02", "Producto A", "Descripción del producto 2",
		        new BigDecimal("25.99"), 25, listCategory.get(0)),

		    new Producto("ALI01", "Pan Integral", "Pan integral de trigo",
		        new BigDecimal("15.75"), 15, listCategory.get(1)),

		    new Producto("ALI02", "Leche Entera", "Leche entera de 1 litro",
		        new BigDecimal("20.50"), 20, listCategory.get(1)),

		    new Producto("TEC01", "Teclado USB", "Teclado USB para computadora",
		        new BigDecimal("30.99"), 30, listCategory.get(2)),

		    new Producto("TEC02", "Mouse Inalámbrico", "Mouse inalámbrico óptico",
		        new BigDecimal("18.25"), 18, listCategory.get(2))
		);
}
