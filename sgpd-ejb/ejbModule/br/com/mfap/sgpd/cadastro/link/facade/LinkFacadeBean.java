package br.com.mfap.sgpd.cadastro.link.facade;

import java.util.List;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.criterion.Order;
import org.hibernate.criterion.Restrictions;

import br.com.mfap.sgpd.cadastro.categorialink.model.CategoriaLink;
import br.com.mfap.sgpd.cadastro.link.model.Link;
import br.com.mfap.sgpd.template.GenericFacadeBean;

@Stateless
public class LinkFacadeBean extends GenericFacadeBean<Link> implements LinkFacade {
	@PersistenceContext
	private EntityManager em;
	
	public LinkFacadeBean() { 
		super(Link.class);
	}
	
	protected EntityManager getEM() {
		return em;
	}
	
	public List<Link> findByTituloAndCategoria(String titulo, CategoriaLink categoria) {
		Session session = (Session) em.getDelegate();
		Criteria criteria = session.createCriteria(Link.class);
		
		if(titulo != null && ! titulo.equals(""))
			criteria.add(Restrictions.ilike("titulo", titulo + "%"));
		
		criteria.createAlias("categoriaLink", "cat");
		if(categoria != null)
			criteria.add(Restrictions.eq("categoriaLink", categoria));
		
		criteria.addOrder(Order.asc("cat.descricao"));
		criteria.addOrder(Order.asc("titulo"));
		return criteria.list();
	}
}
