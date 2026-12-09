package br.com.mfap.sgpd.acompanhamento.publicacao.facade;

import java.util.List;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;

import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.criterion.Restrictions;
import org.jboss.seam.Component;

import br.com.mfap.sgpd.acompanhamento.publicacao.model.Publicacao;
import br.com.mfap.sgpd.prj.cronogramafisico.model.PrjCicloProjeto;
import br.com.mfap.sgpd.template.GenericFacadeBean;

@Stateless
public class PublicacaoFacadeBean extends GenericFacadeBean<Publicacao> implements PublicacaoFacade {
	public PublicacaoFacadeBean() {
		super(Publicacao.class);
	}
	
	protected EntityManager getEM() {
		return (EntityManager) Component.getInstance("em");
	}
	
	public List<Publicacao> findByCicloAndMes(PrjCicloProjeto prjCicloProjeto, Integer mes) {
		Session session = (Session) this.getEM().getDelegate();
		Criteria criteria = session.createCriteria(Publicacao.class);
		
		criteria.add(Restrictions.eq("prjCicloProjeto", prjCicloProjeto))
			.add(Restrictions.eq("mes", mes));
		
		return criteria.list();
			
	}
}
