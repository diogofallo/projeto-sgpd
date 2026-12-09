package br.com.mfap.sgpd.lancamento.resumo.facade;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.criterion.Restrictions;

import br.com.mfap.sgpd.prj.cronogramafisico.model.PrjCicloProjeto;
import br.com.mfap.sgpd.prj.cronogramafisico.model.PrjValorRubricaCicloEntidade;
import br.com.mfap.sgpd.prj.entidade.model.PrjProjetoEntidade;
import br.com.mfap.sgpd.prj.rubricaaneel.model.PrjRubricaAneel;

@Stateless
public class ResumoFacadeBean implements ResumoFacade {
	@PersistenceContext
	private EntityManager em;
	
	public PrjValorRubricaCicloEntidade findValorRubricaCicloEntidade(PrjRubricaAneel rubricaAneel, PrjProjetoEntidade projetoEntidade, PrjCicloProjeto cicloProjeto) {
		Session session = (Session) em.getDelegate();
		Criteria criteria = session.createCriteria(PrjValorRubricaCicloEntidade.class);
		
		criteria.add(Restrictions.eq("rubricaAneel", rubricaAneel))
				.add(Restrictions.eq("projetoEntidade", projetoEntidade))
				.add(Restrictions.eq("cicloProjeto", cicloProjeto));
				
		return (PrjValorRubricaCicloEntidade) criteria.uniqueResult();
	}
	
	public Double getValorDistribuicaoHumano(PrjProjetoEntidade projetoEntidade, PrjCicloProjeto prjCicloProjeto) {
		return (Double) em.createQuery("SELECT SUM(d.valor) FROM DistribuicaoRecursoHumano d " +
			"WHERE projetoEntidade = :projetoEntidade AND prjCicloProjeto = :prjCicloProjeto")
				.setParameter("projetoEntidade", projetoEntidade)
				.setParameter("prjCicloProjeto", prjCicloProjeto)
				.getSingleResult();
	}
	
	public Double getValorDistribuicaoFisico(PrjProjetoEntidade projetoEntidade, PrjCicloProjeto prjCicloProjeto, PrjRubricaAneel rubricaAneel) {
		return (Double) em.createQuery("SELECT SUM(d.valor) FROM DistribuicaoRecursoFisicoCusteadora d " +
			"WHERE projetoEntidade = :projetoEntidade AND prjCicloProjeto = :prjCicloProjeto " +
			"AND projetoRecurso.rubricaMenor.rubricaAneel = :rubricaAneel")
				.setParameter("projetoEntidade", projetoEntidade)
				.setParameter("prjCicloProjeto", prjCicloProjeto)
				.setParameter("rubricaAneel", rubricaAneel)
				.getSingleResult();
	}
}
