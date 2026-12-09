package br.com.mfap.sgpd.lancamento.participanteprojeto.facade;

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
import br.com.mfap.sgpd.prj.entidade.model.PrjProjetoEntidade;
import br.com.mfap.sgpd.prj.participante.model.PrjCategoriaParticipante;
import br.com.mfap.sgpd.prj.participante.model.PrjFuncaoParticipante;
import br.com.mfap.sgpd.prj.participante.model.PrjProjetoParticipante;
import br.com.mfap.sgpd.prj.pessoa.model.PrjPessoa;
import br.com.mfap.sgpd.prj.projeto.model.PrjProjeto;
import br.com.mfap.sgpd.template.GenericFacadeBean;

@Stateless
public class ParticipanteProjetoFacadeBean extends GenericFacadeBean<PrjProjetoParticipante> implements ParticipanteProjetoFacade {
	public ParticipanteProjetoFacadeBean() {
		super(PrjProjetoParticipante.class);
	}
	
	protected EntityManager getEM() {
		return (EntityManager) Component.getInstance("em");
	}
	
	public List<PrjProjetoParticipante> findProjetoParticipanteByProjetoAndFlag(PrjProjeto projeto, String flag) {
		Session session = (Session) this.getEM().getDelegate();
		Criteria criteria = session.createCriteria(PrjProjetoParticipante.class);
		
		criteria.add(Restrictions.eq("projeto", projeto));
		if(flag != null && ! flag.equals(""))
			criteria.add(Restrictions.ilike("flag", flag));
		
		return criteria.list();
	}
	
	public List<PrjProjetoParticipante> findProjetoParticipanteNotNullPessoa(PrjProjeto projeto) {
		Session session = (Session) this.getEM().getDelegate();
		Criteria criteria = session.createCriteria(PrjProjetoParticipante.class);
		
		criteria.add(Restrictions.eq("projeto", projeto));
		criteria.add(Restrictions.isNotNull("pessoa"));
		
		return criteria.list();
	}

	/*public List<PrjPessoa> findPessoaPossible(PrjProjeto projeto, String nome, String cpf) {
		List lPessoa = new ArrayList();
		for(PrjProjetoParticipante p : projeto.getProjetoParticipanteList())
			if(p.getPessoa() != null)
				lPessoa.add(p.getPessoa().getId());
		
		List lEntidade = new ArrayList();
		for(PrjProjetoEntidade e : projeto.getProjetoEntidadeList())
			lEntidade.add(e.getEntidade().getId());
		
		
		Session session = (Session) this.getEM().getDelegate();
		Criteria criteria = session.createCriteria(PrjPessoa.class);
		
		criteria.createAlias("participanteSgpd", "partSgpd")
			.createAlias("partSgpd.participanteSgpdEntidadeList", "partSgpdEntidade")
			.createAlias("partSgpdEntidade.prjEntidade", "entidade")
			.add(Restrictions.in("entidade.id", lEntidade))
			.add(Restrictions.not(Restrictions.in("id", lPessoa)));
		
		if(nome != null && ! nome.equals(""))
			criteria.add(Restrictions.ilike("nome", nome + "%"));
		
		if(cpf != null && ! cpf.equals(""))
			criteria.add(Restrictions.ilike("cpf", cpf + "%"));
		
		criteria.setResultTransformer(Criteria.DISTINCT_ROOT_ENTITY);
		return criteria.list();
	}*/
	
	public List<PrjPessoa> findPessoaPossible(PrjProjeto projeto, String nome, String cpf) {
		List lPessoa = new ArrayList();
		for(PrjProjetoParticipante p : projeto.getProjetoParticipanteList())
			if(p.getPessoa() != null)
				lPessoa.add(p.getPessoa().getId());
		
		Session session = (Session) this.getEM().getDelegate();
		Criteria criteria = session.createCriteria(PrjPessoa.class);
		
		criteria.add(Restrictions.not(Restrictions.in("id", lPessoa)));
		
		if(nome != null && ! nome.equals(""))
			criteria.add(Restrictions.ilike("nome", nome + "%"));
		
		if(cpf != null && ! cpf.equals(""))
			criteria.add(Restrictions.ilike("cpf", cpf + "%"));
		
		criteria.setResultTransformer(Criteria.DISTINCT_ROOT_ENTITY);
		return criteria.list();
	}
	
	/*public List<PrjEntidade> findEntidadePossibleByPessoa(PrjPessoa pessoa, PrjProjeto ativo) {
		List l = new ArrayList();
		for(PrjProjetoEntidade e : ativo.getProjetoEntidadeList())
			l.add(e.getEntidade().getId());
			
		Session session = (Session) this.getEM().getDelegate();
		Criteria criteria = session.createCriteria(PrjEntidade.class);
		
		criteria.createAlias("participanteSgpdEntidadeList", "partSgpdEntidade")
			.createAlias("partSgpdEntidade.participanteSgpd", "partSgpd")
			.add(Restrictions.eq("partSgpd.prjPessoa", pessoa))
			.add(Restrictions.in("id", l));
		
		return criteria.list();
	}*/
	
	public List<PrjEntidade> findEntidadePossibleByPessoa(PrjPessoa pessoa, PrjProjeto ativo) {
		List l = new ArrayList();
		for(PrjProjetoEntidade e : ativo.getProjetoEntidadeList())
			l.add(e.getEntidade().getId());
			
		Session session = (Session) this.getEM().getDelegate();
		Criteria criteria = session.createCriteria(PrjEntidade.class);
		
		criteria.add(Restrictions.in("id", l));
		
		return criteria.list();
	}
	
	public List<PrjFuncaoParticipante> findAllFuncaoParticipante() {
		Session session = (Session) this.getEM().getDelegate();
		return session.createCriteria(PrjFuncaoParticipante.class)
			.addOrder(Order.asc("descricao"))
			.list();
	}
	
	public List<PrjCategoriaParticipante> findAllCategoriaParticipante() {
		Session session = (Session) this.getEM().getDelegate();
		return session.createCriteria(PrjCategoriaParticipante.class)
			.addOrder(Order.asc("descricao"))
			.list();
	}
}
