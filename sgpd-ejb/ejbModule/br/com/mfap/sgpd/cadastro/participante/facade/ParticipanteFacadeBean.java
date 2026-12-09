package br.com.mfap.sgpd.cadastro.participante.facade;

import java.util.List;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;

import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.criterion.Restrictions;
import org.jboss.seam.Component;

import br.com.mfap.sgpd.cadastro.participante.model.ParticipanteSgpd;
import br.com.mfap.sgpd.prj.pessoa.model.PrjPessoa;
import br.com.mfap.sgpd.template.GenericFacadeBean;

@Stateless
public class ParticipanteFacadeBean extends GenericFacadeBean<ParticipanteSgpd> implements ParticipanteFacade {
	public ParticipanteFacadeBean() {
		super(ParticipanteSgpd.class);
	}
	
	protected EntityManager getEM() {
		return (EntityManager) Component.getInstance("em");
	}
	
	public List<PrjPessoa> findPessoaByNomeAndCpf(String nome, String cpf) {
		Session session = (Session) this.getEM().getDelegate();
		Criteria criteria = session.createCriteria(PrjPessoa.class);
		
		if(nome != null && !nome.equals("")) 
			criteria.add(Restrictions.ilike("nome", nome + "%"));
		
		if(cpf != null && !cpf.equals("")) 
			criteria.add(Restrictions.ilike("cpf", cpf + "%"));
		
		return criteria.list();
	}
	
	public ParticipanteSgpd findByPessoa(PrjPessoa prjPessoa) {
		Session session = (Session) this.getEM().getDelegate();
		Criteria criteria = session.createCriteria(ParticipanteSgpd.class);
		
		criteria.add(Restrictions.eq("prjPessoa", prjPessoa));
		return (ParticipanteSgpd) criteria.uniqueResult();
	}
}
