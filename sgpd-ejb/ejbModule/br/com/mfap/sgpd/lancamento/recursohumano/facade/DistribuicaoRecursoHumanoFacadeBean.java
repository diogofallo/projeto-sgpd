package br.com.mfap.sgpd.lancamento.recursohumano.facade;

import java.util.List;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;

import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.criterion.Order;
import org.hibernate.criterion.Restrictions;
import org.jboss.seam.Component;

import br.com.mfap.sgpd.lancamento.recursohumano.model.DistribuicaoRecursoHumano;
import br.com.mfap.sgpd.prj.cronogramafisico.model.PrjCicloProjeto;
import br.com.mfap.sgpd.prj.entidade.model.PrjProjetoEntidade;
import br.com.mfap.sgpd.prj.participante.model.PrjProjetoParticipante;
import br.com.mfap.sgpd.prj.recurso.model.PrjProjetoRecurso;
import br.com.mfap.sgpd.template.GenericFacadeBean;

@Stateless
public class DistribuicaoRecursoHumanoFacadeBean extends GenericFacadeBean<DistribuicaoRecursoHumano> implements DistribuicaoRecursoHumanoFacade {
	public DistribuicaoRecursoHumanoFacadeBean() {
		super(DistribuicaoRecursoHumano.class);
	}
	
	protected EntityManager getEM() {
		return (EntityManager) Component.getInstance("em");
	}

	public List<PrjProjetoParticipante> findParticipanteByEntidade(PrjProjetoEntidade projetoEntidade) {
		Session session = (Session) this.getEM().getDelegate();
		Criteria criteria = session.createCriteria(PrjProjetoParticipante.class);
		
		criteria.add(Restrictions.eq("projeto", projetoEntidade.getProjeto()))
			.createAlias("pessoa", "p")
			.add(Restrictions.eq("entidadeEmpregadora", projetoEntidade.getEntidade()))
			.addOrder(Order.asc("p.nome"));
		
		return criteria.list();
	}
	
	public DistribuicaoRecursoHumano findByAk(PrjProjetoEntidade pe, PrjProjetoParticipante pp, PrjCicloProjeto c) {
		Session session = (Session) this.getEM().getDelegate();
		Criteria criteria = session.createCriteria(DistribuicaoRecursoHumano.class);
		
		criteria.add(Restrictions.eq("projetoEntidade", pe))
			.add(Restrictions.eq("participante", pp))
			.add(Restrictions.eq("prjCicloProjeto", c));
			
		return (DistribuicaoRecursoHumano) criteria.uniqueResult();
	}
}
