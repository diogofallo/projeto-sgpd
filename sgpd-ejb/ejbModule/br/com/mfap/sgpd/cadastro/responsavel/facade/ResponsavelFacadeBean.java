package br.com.mfap.sgpd.cadastro.responsavel.facade;

import java.util.List;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import br.com.mfap.sgpd.cadastro.responsavel.model.Responsavel;
import br.com.mfap.sgpd.template.GenericFacadeBean;

@Stateless
public class ResponsavelFacadeBean extends GenericFacadeBean<Responsavel> implements ResponsavelFacade {
	@PersistenceContext
	private EntityManager em;
	
	public ResponsavelFacadeBean() {
		super(Responsavel.class);
	}
	
	protected EntityManager getEM() {
		return em;
	}

	public List<Responsavel> findByNome(String nome) {
		return em.createQuery("SELECT r FROM Responsavel r WHERE UPPER(r.nome) LIKE UPPER(:nome) ORDER BY r.nome")
			.setParameter("nome","%"+ nome + "%")
			.getResultList();
	}
}
