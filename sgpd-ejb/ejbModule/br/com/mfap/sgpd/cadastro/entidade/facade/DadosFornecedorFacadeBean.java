package br.com.mfap.sgpd.cadastro.entidade.facade;

import java.util.List;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;

import org.hibernate.Criteria;
import org.hibernate.Hibernate;
import org.hibernate.Session;
import org.hibernate.criterion.Disjunction;
import org.hibernate.criterion.Restrictions;
import org.jboss.seam.Component;

import br.com.mfap.sgpd.cadastro.entidade.model.DadosFornecedor;
import br.com.mfap.sgpd.prj.entidade.model.PrjEntidade;
import br.com.mfap.sgpd.prj.entidade.model.PrjTipoEntidade;
import br.com.mfap.sgpd.template.GenericFacadeBean;

@Stateless
public class DadosFornecedorFacadeBean extends GenericFacadeBean<DadosFornecedor> implements DadosFornecedorFacade {
	public DadosFornecedorFacadeBean() {
		super(DadosFornecedor.class);
	}
	
	protected EntityManager getEM() {
		return (EntityManager) Component.getInstance("em");
	}
	
 	public Boolean TemOutro(DadosFornecedor dadosFornecedor) {
		Session session = (Session)this.getEM().getDelegate();
		Criteria criteria = session.createCriteria(DadosFornecedor.class);
		criteria.createAlias("prjEntidade", "prjEntidade");
		
		Disjunction r = Restrictions.disjunction();		
		if(dadosFornecedor.getPrjEntidade().getRazaoSocial() != null && !dadosFornecedor.getPrjEntidade().getRazaoSocial().equals(""))
			r.add(Restrictions.eq("prjEntidade.razaoSocial", dadosFornecedor.getPrjEntidade().getRazaoSocial()));
		
		if (dadosFornecedor.getPrjEntidade().getCnpj() != null) 
			r.add(Restrictions.eq("prjEntidade.cnpj", dadosFornecedor.getPrjEntidade().getCnpj()));
		
		if(dadosFornecedor.getPrjEntidade().getSigla() != null && !dadosFornecedor.getPrjEntidade().getSigla().equals("")) 
			r.add(Restrictions.eq("prjEntidade.sigla", dadosFornecedor.getPrjEntidade().getSigla()));

		criteria.add(r);
		if (criteria.list().isEmpty())
			return (false);
		else
			return (true);
	}
	
	public List<PrjEntidade> findEntidadeByRazaoSocial(String razaoSocial) {
		Session session = (Session) getEM().getDelegate();
		Criteria criteria = session.createCriteria(PrjEntidade.class);
		
		if(razaoSocial != null && ! razaoSocial.equals("")) {
			criteria.add(Restrictions.ilike("razaoSocial", razaoSocial + "%"));
		}
		
		return criteria.list();
	}
	
	public List<PrjEntidade> findEntidadeByRazaoSocialAndCnpj(String razaoSocial, String cnpj) {
		Session session = (Session) getEM().getDelegate();
		Criteria criteria = session.createCriteria(PrjEntidade.class);
		
		if(razaoSocial != null && ! razaoSocial.equals("")) {
			criteria.add(Restrictions.ilike("razaoSocial", razaoSocial + "%"));
		}
		
		if(cnpj != null && ! cnpj.equals("")) {
			criteria.add(Restrictions.ilike("cnpj", cnpj + "%"));
		}
		
		return criteria.list();
	}

	public DadosFornecedor findByEntidade(PrjEntidade prjEntidade) {
		/*return (DadosFornecedor) em.createQuery("SELECT d FROM DadosFornecedor d WHERE d.prjEntidade = :prjEntidade")
			.setParameter("prjEntidade", prjEntidade)
			.getSingleResult();*/
		
		Session session = (Session) getEM().getDelegate();
		Criteria criteria = session.createCriteria(DadosFornecedor.class);
		criteria.add(Restrictions.eq("prjEntidade", prjEntidade));
		
		DadosFornecedor d = (DadosFornecedor) criteria.uniqueResult();
		if(d != null) {
			Hibernate.initialize(d.getContatoFornecedorList());
			Hibernate.initialize(d.getEnderecoFornecedorList());
		}
		
		return d;
	}
	
	public List<PrjTipoEntidade> findAllTipoEntidade() {
		return getEM().createQuery("SELECT t FROM PrjTipoEntidade t ORDER BY t.descricao")
			.getResultList();
	}

	public Boolean TemOutro(PrjEntidade entidadeDados) {
		// TODO Auto-generated method stub
		return null;
	}
}
