package br.com.mfap.sgpd.cadastro.classecontabil.facade;

import java.util.List;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.criterion.Order;
import org.hibernate.criterion.Restrictions;

import br.com.mfap.sgpd.cadastro.classecontabil.model.Aplicacao;
import br.com.mfap.sgpd.cadastro.classecontabil.model.ClasseContabil;
import br.com.mfap.sgpd.prj.rubricaaneel.model.PrjRubricaMenor;
import br.com.mfap.sgpd.template.GenericFacadeBean;

@Stateless
public class ClasseContabilFacadeBean extends GenericFacadeBean<ClasseContabil> implements ClasseContabilFacade {
	@PersistenceContext
	private EntityManager em;
	
	public ClasseContabilFacadeBean() {
		super(ClasseContabil.class);
	}
	
	protected EntityManager getEM() {
		return em;
	}
	
	public List<ClasseContabil> findByRubricaAndDescricao(String descricao, PrjRubricaMenor rubricaMenor) {
		Session session = (Session) em.getDelegate();
		Criteria criteria = session.createCriteria(ClasseContabil.class);
		
		if(rubricaMenor != null)
			criteria.add(Restrictions.eq("rubricaMenor", rubricaMenor));
		
		if(descricao != null && !descricao.equals(""))
			criteria.add(Restrictions.ilike("descricao", descricao + "%"));
		
		criteria.addOrder(Order.asc("numero"));
		
		return (List<ClasseContabil>) criteria.list();
	}
	
	public List<Aplicacao> findAllAplicacao() {
		return em.createQuery("SELECT a FROM Aplicacao a ORDER BY a.descricao")
			.getResultList();
	}
}
