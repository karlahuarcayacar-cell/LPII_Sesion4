package org.cibertec.controlador;

import java.io.Serializable;
import java.util.List;

import org.cibertec.model.Categoria;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.TypedQuery;
import util.JPAUtil;

public class CategoriaJpaController implements Serializable{
	
	private static final long serialVersionUID = 1L;
	
	private EntityManagerFactory emf;
	
	public CategoriaJpaController() {
		this.emf = JPAUtil.getEntityManagerFactory();
	}
	
	public CategoriaJpaController(EntityManagerFactory emf) {
		this.emf = emf;
	}

	
	public EntityManager getEntityManager() {
		return emf.createEntityManager();
	}
	
	public List<Categoria> findAllCategoria(){
		EntityManager em = getEntityManager();
		try {
			TypedQuery<Categoria> q = em.createQuery("SELECT e FROM Categoria e",Categoria.class);
			return q.getResultList();
		}
		finally {
			em.close();
		}
	}
}
