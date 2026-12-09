package br.com.mfap.sgpd.grupo.facade;

import java.util.List;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import org.jboss.seam.Component;

import br.com.mfap.sgpd.grupo.model.Grupo;
import br.com.mfap.sgpd.grupopermissao.model.GrupoPermissao;
import br.com.mfap.sgpd.template.GenericFacadeBean;

@Stateless
public class GrupoFacadeBean extends GenericFacadeBean<Grupo> implements GrupoFacade {
	@PersistenceContext
	private EntityManager em;
	
	public GrupoFacadeBean() { 
		super(Grupo.class);
	}
	
	//protected EntityManager getEM() {
	//	return em;
	//}
	
	protected EntityManager getEM() {
		return (EntityManager) Component.getInstance("em");
	}
	
	public List<Grupo> findByName(String name) {
		Query q = em.createQuery("SELECT g FROM Grupo g WHERE UPPER(nome) LIKE UPPER(:nome)");
		q.setParameter("nome","%" + name + "%");
		
		return (List<Grupo>) q.getResultList();		
	}

	public void update(Grupo bean) {
		Query q = em.createQuery("SELECT gp FROM GrupoPermissao gp WHERE gp.grupo = :grupo");
		q.setParameter("grupo", bean);
		
		try {
			List l = q.getResultList();
			for(Object o : l) {
				em.remove(o);
			}
			em.flush();
		} catch(Exception e) { }
		
		for(GrupoPermissao gp : bean.getPermissaoList()) {
			gp.setId(null);
			em.persist(gp);
		}
		em.flush();
		
		bean = em.merge(bean);
	}
	
	@Override
	public void insert(Grupo bean) {
		for(GrupoPermissao gp : bean.getPermissaoList()) {
			gp.setId(null);
			em.persist(gp);
		}
		//em.flush();
		
		em.persist(bean);
	}
}
