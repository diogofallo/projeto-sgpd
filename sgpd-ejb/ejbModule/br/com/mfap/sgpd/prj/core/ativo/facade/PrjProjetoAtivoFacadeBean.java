package br.com.mfap.sgpd.prj.core.ativo.facade;

import java.io.Serializable;
import java.util.List;

import javax.ejb.Stateful;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.PersistenceContextType;

import org.hibernate.CacheMode;
import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.criterion.Restrictions;

import br.com.mfap.sgpd.prj.projeto.model.PrjProjeto;
import br.com.mfap.sgpd.template.GenericFacadeBean;

@Stateful
public class PrjProjetoAtivoFacadeBean extends GenericFacadeBean<PrjProjeto> implements PrjProjetoAtivoFacade {
	@PersistenceContext(type=PersistenceContextType.EXTENDED)
	private EntityManager em;
	
	public PrjProjetoAtivoFacadeBean() {
		super(PrjProjeto.class);
	}
	
	protected EntityManager getEM() {
		return em;
	}
	
	public PrjProjeto findByPk(Object pk) {
		Session session = (Session) em.getDelegate();
		Criteria criteria = session.createCriteria(PrjProjeto.class);
		
		criteria.add(Restrictions.eq("id", pk));
		criteria.setCacheable(false);
		criteria.setCacheMode(CacheMode.IGNORE);
		
		return (PrjProjeto) criteria.uniqueResult();
	}
	
	public List<PrjProjeto> findByNome(String nome) {
		Session session = (Session) em.getDelegate();
		Criteria criteria = session.createCriteria(PrjProjeto.class);
		
		criteria.add(Restrictions.ilike("nome", nome));
		criteria.setResultTransformer(Criteria.DISTINCT_ROOT_ENTITY);
		return criteria.list();
	}

	public List<PrjProjeto> findProjeto(String nome, String titulo) {
		Session session = (Session) em.getDelegate();
		Criteria criteria = session.createCriteria(PrjProjeto.class);
		
		if(nome != null && ! nome.equals(""))
			criteria.add(Restrictions.ilike("nome", "%" + nome + "%"));
		
		if(titulo != null && ! titulo.equals(""))
			criteria.add(Restrictions.ilike("titulo", "%" + titulo + "%"));
		
		criteria.setResultTransformer(Criteria.DISTINCT_ROOT_ENTITY);
		return criteria.list();
	}

}
