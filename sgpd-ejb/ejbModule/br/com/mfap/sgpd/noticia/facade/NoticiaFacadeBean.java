package br.com.mfap.sgpd.noticia.facade;

import java.util.Date;
import java.util.List;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.Query;

import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.criterion.Order;
import org.hibernate.criterion.Restrictions;
import org.jboss.seam.Component;

import br.com.mfap.sgpd.noticia.model.Noticia;
import br.com.mfap.sgpd.template.GenericFacadeBean;

@Stateless
public class NoticiaFacadeBean extends GenericFacadeBean<Noticia> implements NoticiaFacade {
	public NoticiaFacadeBean() {
		super(Noticia.class);
	}
	
	protected EntityManager getEM() {
		return (EntityManager) Component.getInstance("em");
	}

	public List<Noticia> findNoticias(String codigo, String titulo, Date dataInicial, Date dataFinal) {
		Session session = (Session) getEM().getDelegate();
		Criteria c = session.createCriteria(Noticia.class).addOrder(Order.asc("dataValidade"));
		
		if(codigo != null)
			c.add(Restrictions.ilike("codigo", codigo + "%"));
		
		if(titulo != null)
			c.add(Restrictions.ilike("titulo", titulo + "%"));
		
		if(dataInicial != null)
			c.add(Restrictions.ge("dataValidade", dataInicial));
		
		if(dataFinal != null)
			c.add(Restrictions.le("dataValidade", dataFinal));
		
		return (List<Noticia>) c.list();
	}
	
	public List<Noticia> findValidas() {
		Query q = getEM().createQuery("SELECT n FROM Noticia n WHERE dataValidade >= :date");
		q.setParameter("date", new Date());
		
		return q.getResultList();
	}
}
