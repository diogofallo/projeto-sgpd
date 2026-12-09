package br.com.mfap.sgpd.cadastro.contasrol.facade;

import java.util.List;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.criterion.Order;
import org.hibernate.criterion.Restrictions;

import br.com.mfap.sgpd.cadastro.contasrol.model.ContasROL;
import br.com.mfap.sgpd.template.GenericFacadeBean;

@Stateless
public class ContasROLFacadeBean extends GenericFacadeBean<ContasROL> implements ContasROLFacade {
	@PersistenceContext
	private EntityManager em;
	
	public ContasROLFacadeBean() { 
		super(ContasROL.class);
	}
	
	protected EntityManager getEM() {
		return em;
	}
	
}
