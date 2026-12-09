package br.com.mfap.sgpd.acompanhamento.etapaprevista.facade;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;

import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.criterion.Restrictions;
import org.jboss.seam.Component;

import br.com.mfap.sgpd.prj.cronogramafisico.model.PrjCronogramaFisico;
import br.com.mfap.sgpd.prj.cronogramafisico.model.PrjEtapaProjeto;
import br.com.mfap.sgpd.template.GenericFacadeBean;

@Stateless
public class EtapaPrevistaFacadeBean extends GenericFacadeBean<PrjCronogramaFisico> implements EtapaPrevistaFacade {
	public EtapaPrevistaFacadeBean() { 
		super(PrjCronogramaFisico.class);
	}
	
	protected EntityManager getEM() {
		return (EntityManager) Component.getInstance("em");
	}
	
	public PrjCronogramaFisico findCronograma(PrjEtapaProjeto etapa, Integer mes) {
		Session session = (Session) this.getEM().getDelegate();
		Criteria criteria = session.createCriteria(PrjCronogramaFisico.class);
		
		return (PrjCronogramaFisico) criteria.add(Restrictions.eq("etapa", etapa))
			.add(Restrictions.eq("mes", mes))
			.uniqueResult();
	}
}
