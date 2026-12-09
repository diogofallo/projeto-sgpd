package br.com.mfap.sgpd.acompanhamento.titularizacao.facade;

import java.util.List;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.criterion.Restrictions;
import org.jboss.seam.Component;

import br.com.mfap.sgpd.acompanhamento.titularizacao.model.PrjTituloCapacitacao;
import br.com.mfap.sgpd.acompanhamento.titularizacao.model.Titularizacao;
import br.com.mfap.sgpd.prj.cronogramafisico.model.PrjCicloProjeto;
import br.com.mfap.sgpd.prj.entidade.model.PrjEntidade;
import br.com.mfap.sgpd.prj.pessoa.model.PrjPessoa;
import br.com.mfap.sgpd.prj.projeto.model.PrjProjeto;
import br.com.mfap.sgpd.template.GenericFacadeBean;

@Stateless
public class TitularizacaoFacadeBean extends GenericFacadeBean<Titularizacao> implements TitularizacaoFacade {
	
	@PersistenceContext
	private EntityManager em;
	
	protected EntityManager getEM() {
		return (EntityManager) Component.getInstance("em");
	}
	
	public TitularizacaoFacadeBean() {
		super(Titularizacao.class);
	}
	
	public List<Titularizacao> findByCiclo(PrjCicloProjeto prjCicloProjeto) {
		Session session = (Session) this.getEM().getDelegate();
		Criteria criteria = session.createCriteria(Titularizacao.class);
		
		criteria.add(Restrictions.eq("prjCicloProjeto", prjCicloProjeto));
		
		return criteria.list();	
	}
	
	public List<PrjTituloCapacitacao> findAllTitulo() {
		return em.createQuery("SELECT c FROM PrjTituloCapacitacao c ORDER BY c.descricao")
		 .getResultList();
	}	
	
	public List<PrjPessoa> findAllParticipante(PrjProjeto projeto) {
		 return em.createQuery("SELECT a FROM PrjPessoa a, PrjProjetoParticipante b		" +
							   "WHERE  a  = b.pessoa and 								" +
							   "b.projeto = :projeto ORDER BY a.nome")
		.setParameter("projeto", projeto)
		.getResultList();
	}
	
	public List<PrjEntidade> findAllEntidade() {
		return em.createQuery("SELECT a FROM PrjEntidade a	" +
							  "WHERE  a.ensino = 'S' ORDER BY a.sigla")
		.getResultList();
	}

}
