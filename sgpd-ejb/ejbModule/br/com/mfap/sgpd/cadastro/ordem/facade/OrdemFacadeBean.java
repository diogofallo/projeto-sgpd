package br.com.mfap.sgpd.cadastro.ordem.facade;

import java.util.List;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.criterion.Order;
import org.hibernate.criterion.Restrictions;

import br.com.mfap.sgpd.cadastro.centrocusto.model.TipoCentroCusto;
import br.com.mfap.sgpd.cadastro.ordem.model.Ordem;
import br.com.mfap.sgpd.template.GenericFacadeBean;

@Stateless
public class OrdemFacadeBean extends GenericFacadeBean<Ordem> implements OrdemFacade {
	@PersistenceContext
	private EntityManager em;
	
	public OrdemFacadeBean() {
		super(Ordem.class);
	}
	
	protected EntityManager getEM() {
		return em;
	}
	
	public List<Ordem> findByDescricaoAndTipo(String descricao, TipoCentroCusto tipoCentroCusto) {
		Session session = (Session) em.getDelegate();
		Criteria criteria = session.createCriteria(Ordem.class);
		
		if(descricao != null && ! descricao.equals(""))
			criteria.add(Restrictions.ilike("descricao", descricao + "%"));
		
		if(tipoCentroCusto != null)
			criteria.add(Restrictions.eq("tipoCentroCusto", tipoCentroCusto));
		
		criteria.addOrder(Order.asc("numero"));
		
		return (List<Ordem>) criteria.list();
	}
	
	public List<Ordem> findDespesa() {
		Session session = (Session) em.getDelegate();
		Criteria criteria = session.createCriteria(Ordem.class);
		
		criteria.add(Restrictions.eq("tipoCentroCusto.id", 2));
		criteria.addOrder(Order.asc("numero"));
		
		return (List<Ordem>) criteria.list();
	}
	
	public List<Ordem> findInvestimento() {
		Session session = (Session) em.getDelegate();
		Criteria criteria = session.createCriteria(Ordem.class);
		
		criteria.add(Restrictions.eq("tipoCentroCusto.id", 1));
		criteria.addOrder(Order.asc("numero"));
		
		return (List<Ordem>) criteria.list();
	}
}
