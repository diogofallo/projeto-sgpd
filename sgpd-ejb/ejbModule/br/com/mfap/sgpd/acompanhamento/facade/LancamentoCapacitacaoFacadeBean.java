package br.com.mfap.sgpd.acompanhamento.facade;

import java.util.List;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;

import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.criterion.Restrictions;
import org.jboss.seam.Component;

import br.com.mfap.sgpd.acompanhamento.capacitacao.model.LancamentoCapacitacao;
import br.com.mfap.sgpd.acompanhamento.capacitacao.model.TipoCapacitacao;
import br.com.mfap.sgpd.prj.cronogramafisico.model.PrjCicloProjeto;
import br.com.mfap.sgpd.template.GenericFacadeBean;

@Stateless
public class LancamentoCapacitacaoFacadeBean extends GenericFacadeBean<LancamentoCapacitacao> implements LancamentoCapacitacaoFacade {
	public LancamentoCapacitacaoFacadeBean() {
		super(LancamentoCapacitacao.class);
	}
	
	protected EntityManager getEM() {
		return (EntityManager) Component.getInstance("em");
	}
	
	public List<TipoCapacitacao> findAllTipoCapacitacao() {
		return this.getEM().createQuery("SELECT tc FROM TipoCapacitacao tc ORDER BY descricao").getResultList();
	}
	
	public LancamentoCapacitacao findLancamentoCapacitacao(PrjCicloProjeto prjCicloProjeto, Integer mes, TipoCapacitacao tipoCapacitacao) {
		Session session = (Session) this.getEM().getDelegate();
		Criteria criteria = session.createCriteria(LancamentoCapacitacao.class);
		
		return (LancamentoCapacitacao) criteria.add(Restrictions.eq("prjCicloProjeto", prjCicloProjeto))
			.add(Restrictions.eq("mes", mes))
			.add(Restrictions.eq("tipoCapacitacao", tipoCapacitacao))
			.uniqueResult();
	}
}
