package br.com.mfap.sgpd.acompanhamento.lancamentofiscal.facade;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;

import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.criterion.Restrictions;
import org.jboss.seam.Component;

import br.com.mfap.sgpd.acompanhamento.lancamentofiscal.model.LancamentoFiscal;

import br.com.mfap.sgpd.prj.cronogramafisico.model.PrjCicloProjeto;
import br.com.mfap.sgpd.prj.rubricaaneel.model.PrjRubricaMenor;
import br.com.mfap.sgpd.template.GenericFacadeBean;

@Stateless
public class LancamentoFiscalFacadeBean extends GenericFacadeBean<LancamentoFiscal> implements LancamentoFiscalFacade {
	public LancamentoFiscalFacadeBean() {
		super(LancamentoFiscal.class);
	}
	
	protected EntityManager getEM() {
		return (EntityManager) Component.getInstance("em");
	}
	
	public LancamentoFiscal findLancamentoFiscal(PrjRubricaMenor rubricaMenor, PrjCicloProjeto prjCicloProjeto, Integer mes) {
		Session session = (Session) this.getEM().getDelegate();
		Criteria criteria = session.createCriteria(LancamentoFiscal.class);
		
		criteria.add(Restrictions.eq("rubricaMenor", rubricaMenor))
			.add(Restrictions.eq("prjCicloProjeto", prjCicloProjeto))
			.add(Restrictions.eq("mes", mes));
		
		return (LancamentoFiscal) criteria.uniqueResult();
	}
}
