package br.com.mfap.sgpd.acompanhamento.arquivo.facade;

import java.util.List;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;

import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.criterion.Order;
import org.hibernate.criterion.Restrictions;
import org.jboss.seam.Component;

import br.com.mfap.sgpd.acompanhamento.arquivo.model.Arquivo;
import br.com.mfap.sgpd.template.GenericFacadeBean;

@Stateless
public class ArquivoFacadeBean extends GenericFacadeBean<Arquivo> implements ArquivoFacade {
	public ArquivoFacadeBean() {
		super(Arquivo.class);
	}
	
	protected EntityManager getEM() {
		return (EntityManager) Component.getInstance("em");
	}
	
	public List<Arquivo> findByOrigem(String origem, Integer idOrigem) {
		Session session = (Session) this.getEM().getDelegate();
		Criteria criteria = session.createCriteria(Arquivo.class);
		
		criteria.add(Restrictions.ilike("origem", origem))
			.add(Restrictions.eq("idOrigem", idOrigem));
		
		criteria.addOrder(Order.asc("data"));
		
		return criteria.list();
	}
}
