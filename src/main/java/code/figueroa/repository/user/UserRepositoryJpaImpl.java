package code.figueroa.repository.user;

import java.util.List;

import code.figueroa.config.qualifier.RepositoryJpa;
import code.figueroa.database.JpaUtil;
import code.figueroa.models.usuario.Usuario;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;

@RepositoryJpa
@ApplicationScoped
public class UserRepositoryJpaImpl implements UsuarioRepository {

	@Inject
	private JpaUtil util;

	
	@Override
	public List<Usuario> findAll() {
		EntityManager em = util.getEntityManager();

		List<Usuario> list = em
				.createQuery("SELECT u FROM Usuario u JOIN FETCH u.rol WHERE u.activo=:activo", Usuario.class)
				.setParameter("activo", true).getResultList();

		return list;
	}

	@Override
	public Usuario findId(Integer id) {
		EntityManager em = util.getEntityManager();
		Usuario usuarioId = em.find(Usuario.class, id);
		return usuarioId;
	}

	@Override
	public void save(Usuario t) {
		EntityManager em = util.getEntityManager();

		try {
            em.getTransaction().begin();
			em.persist(t);
            em.getTransaction().commit();
		} catch (Exception e) {
			em.getTransaction().rollback();
			e.printStackTrace();
		}
	}

	@Override
	public void update(Usuario t) {
		System.out.println("Método Update");
		EntityManager em = util.getEntityManager();
		
		Usuario us = em.find(Usuario.class, t.getId());
        t.updateActivo(us.getActivo());
		try {
			
			em.getTransaction().begin();
			em.merge(t);
			em.getTransaction().commit();
			
		} catch (Exception e) {
			em.getTransaction().rollback();
			e.printStackTrace();
		}
	}

	@Override
	public void softDeleteById(Integer id) {
		System.out.println("MÉTODO SOFTDELETE");
		EntityManager em = util.getEntityManager();
		
		Usuario user = findId(id);
		if(user != null) {
			user.updateActivo(false);
			
			try {
				em.getTransaction().begin();
				em.merge(user);
				em.getTransaction().commit();
			} catch (Exception e) {
				em.getTransaction().rollback();
				e.printStackTrace();
			}
			
		}


	}

	@Override
	public Usuario findByEmail(String email) {
		EntityManager em = util.getEntityManager();
		Usuario gmailUser = null;
				
		try {
			gmailUser = em
					.createQuery("SELECT u FROM Usuario u JOIN FETCH u.rol WHERE u.activo =:activo AND  u.correo =:correo",
							Usuario.class)
					.setParameter("activo", true).setParameter("correo", email).getSingleResult();
			
		} catch (NoResultException e) {
			gmailUser = null;
		}
		return gmailUser;
	}

}
