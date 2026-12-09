package br.com.mfap.sgpd.cadastro.categorialink.facade;

import java.util.List;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;

import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.criterion.Order;
import org.hibernate.criterion.Restrictions;
import org.jboss.seam.Component;

import br.com.mfap.sgpd.cadastro.categorialink.model.CategoriaLink;
import br.com.mfap.sgpd.cadastro.link.model.Link;
import br.com.mfap.sgpd.template.GenericFacadeBean;

@Stateless
public class CategoriaLinkFacadeBean extends GenericFacadeBean<CategoriaLink> implements CategoriaLinkFacade {
	public CategoriaLinkFacadeBean() { 
		super(CategoriaLink.class);
	}
	
	protected EntityManager getEM() {
		return (EntityManager) Component.getInstance("em");
	}
	
	public List<CategoriaLink> findByDescricao(String descricao) {
		Session session = (Session) getEM().getDelegate();
		Criteria criteria = session.createCriteria(CategoriaLink.class);
		
		if(descricao != null && ! descricao.equals(""))
			criteria.add(Restrictions.ilike("descricao", descricao + "%"));
		
		criteria.addOrder(Order.asc("descricao"));
		return criteria.list();
	}
	public boolean CategoriaTemSites(CategoriaLink categoria) {
		Session session = (Session) getEM().getDelegate();
		Criteria criteria = session.createCriteria(Link.class);
		
		criteria.createAlias("categoriaLink", "cat");
		if(categoria != null)
			criteria.add(Restrictions.eq("categoriaLink", categoria));
		
		return (criteria.list().size()>0);
	}
	
}
