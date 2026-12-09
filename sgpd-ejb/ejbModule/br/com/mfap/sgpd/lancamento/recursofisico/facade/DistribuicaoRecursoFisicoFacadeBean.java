package br.com.mfap.sgpd.lancamento.recursofisico.facade;

import java.util.List;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;

import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.criterion.Restrictions;
import org.jboss.seam.Component;

import br.com.mfap.sgpd.lancamento.recursofisico.model.DistribuicaoRecursoFisico;
import br.com.mfap.sgpd.prj.recurso.model.PrjProjetoRecurso;
import br.com.mfap.sgpd.template.GenericFacadeBean;

@Stateless
public class DistribuicaoRecursoFisicoFacadeBean extends GenericFacadeBean<DistribuicaoRecursoFisico> implements DistribuicaoRecursoFisicoFacade {
	public DistribuicaoRecursoFisicoFacadeBean() {
		super(DistribuicaoRecursoFisico.class);
	}
	
	protected EntityManager getEM() {
		return (EntityManager) Component.getInstance("em");
	}
	
	public List<DistribuicaoRecursoFisico> findDistribuicaoByRecurso(PrjProjetoRecurso recurso) throws Exception {
		Session session = (Session) getEM().getDelegate();
		Criteria criteria = session.createCriteria(DistribuicaoRecursoFisico.class);
		
		if(recurso != null) {
			criteria.add(Restrictions.eq("recurso", recurso));
		}
		
		
		return criteria.list();
	}
}
