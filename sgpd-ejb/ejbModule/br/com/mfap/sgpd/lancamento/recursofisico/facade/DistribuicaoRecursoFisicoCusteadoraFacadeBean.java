package br.com.mfap.sgpd.lancamento.recursofisico.facade;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;

import org.hibernate.Session;
import org.hibernate.criterion.Restrictions;
import org.jboss.seam.Component;

import br.com.mfap.sgpd.lancamento.recursofisico.model.DistribuicaoRecursoFisicoCusteadora;
import br.com.mfap.sgpd.prj.cronogramafisico.model.PrjCicloProjeto;
import br.com.mfap.sgpd.prj.entidade.model.PrjProjetoEntidade;
import br.com.mfap.sgpd.prj.recurso.model.PrjProjetoRecurso;
import br.com.mfap.sgpd.template.GenericFacadeBean;

@Stateless
public class DistribuicaoRecursoFisicoCusteadoraFacadeBean extends GenericFacadeBean<DistribuicaoRecursoFisicoCusteadora> implements DistribuicaoRecursoFisicoCusteadoraFacade {
	public DistribuicaoRecursoFisicoCusteadoraFacadeBean() {
		super(DistribuicaoRecursoFisicoCusteadora.class);
	}
	
	protected EntityManager getEM() {
		return (EntityManager) Component.getInstance("em");
	}

	public DistribuicaoRecursoFisicoCusteadora findDistribuicao(PrjProjetoRecurso projetoRecurso, PrjProjetoEntidade projetoEntidade, PrjCicloProjeto prjCicloProjeto) {
		Session session = (Session) this.getEM().getDelegate();
		return (DistribuicaoRecursoFisicoCusteadora) session.createCriteria(DistribuicaoRecursoFisicoCusteadora.class)
				.add(Restrictions.eq("projetoRecurso", projetoRecurso))
				.add(Restrictions.eq("projetoEntidade", projetoEntidade))
				.add(Restrictions.eq("prjCicloProjeto", prjCicloProjeto))
			.uniqueResult();
	}
}
