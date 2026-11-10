package code.figueroa.services.rol;

import java.util.ArrayList;
import java.util.List;


import code.figueroa.config.qualifier.RepositoryJpa;
import code.figueroa.models.usuario.Rol;
import code.figueroa.repository.rol.RolRepository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class RolServicesImpl implements RolServices {
	
	@Inject
	@RepositoryJpa
	private RolRepository repo;
	
	
	@Override
	public List<Rol> listRol() {
		List<Rol> rolList = new ArrayList<Rol>();
		
			rolList = repo.findAll();

		return rolList;
	}

	
	public List<Integer> listaIdRol() {
		
		List<Integer> idRolList = new ArrayList<Integer>();
		for (Rol rol : listRol()) {
			idRolList.add(rol.IdRol());
		}

		return idRolList;
	}

	public boolean isExistRol(Integer id) {
		
		List<Integer> idRolList = listaIdRol();
		
		for (Integer idRol : idRolList) {

			if (idRol.equals(id)) {
				return true;
			}

		}
		
		return false;
	}
	

}
