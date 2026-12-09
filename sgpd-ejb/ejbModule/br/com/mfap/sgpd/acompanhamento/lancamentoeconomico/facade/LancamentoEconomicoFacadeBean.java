package br.com.mfap.sgpd.acompanhamento.lancamentoeconomico.facade;

import java.util.List;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;

import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.criterion.Restrictions;
import org.jboss.seam.Component;

import br.com.mfap.sgpd.acompanhamento.lancamentoeconomico.model.LancamentoRecursoFisico;
import br.com.mfap.sgpd.acompanhamento.lancamentoeconomico.model.LancamentoRecursoHumano;
import br.com.mfap.sgpd.prj.cronogramafisico.model.PrjCicloProjeto;
import br.com.mfap.sgpd.prj.participante.model.PrjProjetoParticipante;
import br.com.mfap.sgpd.prj.recurso.model.PrjProjetoRecurso;
import br.com.mfap.sgpd.template.GenericFacadeBean;

@Stateless
public class LancamentoEconomicoFacadeBean extends GenericFacadeBean implements LancamentoEconomicoFacade {
	public LancamentoEconomicoFacadeBean() {
		super(Object.class);
	}
	
	protected EntityManager getEM() {
		return (EntityManager) Component.getInstance("em");
	}

	public List findAll() {
		throw new RuntimeException("Method not be called");
	}

	public Object findByPk(Object pk) {
		throw new RuntimeException("Method not be called");
	}
	
	// Recursos Humanos
	public LancamentoRecursoHumano findLancamentoRecursoHumano(PrjProjetoParticipante recursoHumano, PrjCicloProjeto prjCicloProjeto, Integer mes) throws Exception {
		Session session = (Session) this.getEM().getDelegate();
		Criteria criteria = session.createCriteria(LancamentoRecursoHumano.class);
		
		criteria.add(Restrictions.eq("recursoHumano", recursoHumano))
				.add(Restrictions.eq("prjCicloProjeto", prjCicloProjeto))
				.add(Restrictions.eq("mes", mes));
		
		return (LancamentoRecursoHumano) criteria.uniqueResult();
	}
	
	// Recursos Fisicos
	public LancamentoRecursoFisico findLancamentoRecursoFisico(PrjProjetoRecurso recursoFisico, PrjCicloProjeto prjCicloProjeto, Integer mes, String tipo) throws Exception {
		Session session = (Session) this.getEM().getDelegate();
		Criteria criteria = session.createCriteria(LancamentoRecursoFisico.class);
		
		criteria.add(Restrictions.eq("recursoFisico", recursoFisico))
				.add(Restrictions.eq("prjCicloProjeto", prjCicloProjeto))
				.add(Restrictions.eq("mes", mes))
				.add(Restrictions.eq("tipo", tipo));
		
		return (LancamentoRecursoFisico) criteria.uniqueResult();
	}
}
