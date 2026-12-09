package br.com.mfap.sgpd.lancamento.entidadeprojeto.facade;

import java.util.ArrayList;
import java.util.List;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;

import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.criterion.Order;
import org.hibernate.criterion.Restrictions;
import org.jboss.seam.Component;

import br.com.mfap.sgpd.prj.entidade.model.PrjEntidade;
import br.com.mfap.sgpd.prj.entidade.model.PrjFuncaoEntidade;
import br.com.mfap.sgpd.prj.entidade.model.PrjProjetoEntidade;
import br.com.mfap.sgpd.prj.projeto.model.PrjProjeto;
import br.com.mfap.sgpd.template.GenericFacadeBean;

@Stateless
public class EntidadeProjetoFacadeBean extends GenericFacadeBean<PrjProjetoEntidade> implements EntidadeProjetoFacade {
	public EntidadeProjetoFacadeBean() {
		super(PrjProjetoEntidade.class);
	}
	
	protected EntityManager getEM() {
		return (EntityManager) Component.getInstance("em");
	}
	
	public List<PrjProjetoEntidade> findProjetoEntidadeByProjetoAndFlag(PrjProjeto projeto, String flag) {
		Session session = (Session) this.getEM().getDelegate();
		Criteria criteria = session.createCriteria(PrjProjetoEntidade.class);
		
		criteria.add(Restrictions.eq("projeto", projeto));
		if(flag != null && ! flag.equals(""))
			criteria.add(Restrictions.ilike("flag", flag));
		
		return criteria.list();
	}
	
	public List<PrjEntidade> findEntidadePossibleByRazaoSocialAndCnpj(PrjProjeto projeto, String razaoSocial, String cnpj) {
		List l = new ArrayList();
		for(PrjProjetoEntidade pe : projeto.getProjetoEntidadeList()) {
			l.add(pe.getEntidade().getId());
		}
		
		Session session = (Session) this.getEM().getDelegate();
		Criteria criteria = session.createCriteria(PrjEntidade.class);
		
		if(razaoSocial != null && ! razaoSocial.equals(""))
			criteria.add(Restrictions.ilike("razaoSocial", razaoSocial + "%"));
		
		if(cnpj != null && ! cnpj.equals(""))
			criteria.add(Restrictions.ilike("cnpj", cnpj + "%"));
		
		criteria.add(Restrictions.not(Restrictions.in("id", l)));
		
		return criteria.list();
	}

	public List<PrjFuncaoEntidade> findAllFuncaoEntidade() {
		Session session = (Session) this.getEM().getDelegate();
		return session.createCriteria(PrjFuncaoEntidade.class)
			.addOrder(Order.asc("descricao"))
			.list();
	}
}
