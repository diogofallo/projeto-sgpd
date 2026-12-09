package br.com.mfap.sgpd.cadastro.centrocusto.facade;

import java.util.List;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.criterion.Order;
import org.hibernate.criterion.Restrictions;

import br.com.mfap.sgpd.cadastro.centrocusto.model.CentroCusto;
import br.com.mfap.sgpd.cadastro.centrocusto.model.TipoCentroCusto;
import br.com.mfap.sgpd.template.GenericFacadeBean;

@Stateless
public class CentroCustoFacadeBean extends GenericFacadeBean<CentroCusto> implements CentroCustoFacade {
	@PersistenceContext
	private EntityManager em;
	
	public CentroCustoFacadeBean() {
		super(CentroCusto.class);
	}
	
	protected EntityManager getEM() {
		return em;
	}
	
	public List<CentroCusto> findByDescricaoAndTipo(String descricao, TipoCentroCusto tipoCentroCusto) {
		Session session = (Session) em.getDelegate();
		Criteria criteria = session.createCriteria(CentroCusto.class);
		
		if(descricao != null && ! descricao.equals(""))
			criteria.add(Restrictions.ilike("descricao", descricao + "%"));
		
		if(tipoCentroCusto != null)
			criteria.add(Restrictions.eq("tipoCentroCusto", tipoCentroCusto));
		
		criteria.addOrder(Order.asc("numero"));
		
		return (List<CentroCusto>) criteria.list();
	}
	
	public List<TipoCentroCusto> findAllTipo() {
		return em.createQuery("SELECT t FROM TipoCentroCusto t ORDER BY t.descricao")
			.getResultList();
	}
	
	public List<CentroCusto> findDespesa() {
		Session session = (Session) em.getDelegate();
		Criteria criteria = session.createCriteria(CentroCusto.class);
		
		criteria.add(Restrictions.eq("tipoCentroCusto.id", 2));
		criteria.addOrder(Order.asc("numero"));
		
		return (List<CentroCusto>) criteria.list();
	}
	
	public List<CentroCusto> findInvestimento() {
		Session session = (Session) em.getDelegate();
		Criteria criteria = session.createCriteria(CentroCusto.class);
		
		criteria.add(Restrictions.eq("tipoCentroCusto.id", 1));
		criteria.addOrder(Order.asc("numero"));
		
		return (List<CentroCusto>) criteria.list();
	}
}
