package code.figueroa.repository.product;

import java.util.List;

import code.figueroa.config.qualifier.RepositoryJpa;
import code.figueroa.database.JpaUtil;
import code.figueroa.models.producto.Producto;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;

@ApplicationScoped
@RepositoryJpa
public class ProductoRepositoryJpaImpl implements ProductRepository{

	@Inject
    private JpaUtil util;
	
	@Override
	public List<Producto> findAll() {
		EntityManager em = util.beanEntity();
		
		List<Producto> lista = em.createQuery("SELECT p FROM Producto p JOIN FETCH p.categoria WHERE p.activo=:activo",Producto.class)
				.setParameter("activo", true).getResultList();
		
		return lista;
	}

	@Override
	public Producto findId(Integer id) {
		EntityManager em = util.beanEntity();
		Producto p = em.find(Producto.class, id);
		return p;
	}

	@Override
	public void save(Producto t) {
		EntityManager em = util.beanEntity();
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
	public void update(Producto t) {

		EntityManager em = util.beanEntity();

		Producto p = em.find(Producto.class, t.getId());

		if (p != null) {
			t.setActivo(p.getActivo());
			try {
				em.getTransaction().begin();
				em.merge(t);
				em.getTransaction().commit();
			} catch (Exception e) {
				em.getTransaction().rollback();
				e.printStackTrace();
			}
		}
	}

	@Override
	public void softDeleteById(Integer id) {
		

		EntityManager em = util.beanEntity();

		Producto p = em.find(Producto.class,id);

		if (p != null) {
			p.setActivo(false);
			try {
				em.getTransaction().begin();
				em.merge(p);
				em.getTransaction().commit();
			} catch (Exception e) {
				em.getTransaction().rollback();
				e.printStackTrace();
			}
		}
	}

	@Override
	public Producto findSKU(String sku) {
		EntityManager em = util.beanEntity();
		Producto p = em
				.createQuery(
						"SELECT p FROM Producto p JOIN FETCH p.categoria WHERE p.activo=:activo AND p.sku=:sku",
						Producto.class)
				.setParameter("activo", true).setParameter("sku", sku).setMaxResults(1).getSingleResultOrNull();

		return p;
	}

	@Override
	public void addStock(String sku, Integer cantidad) {
		EntityManager em = util.beanEntity();
		Producto p = findSKU(sku);

		if (p != null) {
			p.setActivo(true);
			p.setStock(cantidad);;

			try {
				em.getTransaction().begin();
				em.merge(p);
				em.getTransaction().commit();
			} catch (Exception e) {
				em.getTransaction().rollback();
				e.printStackTrace();
			}

		}
	}

}
