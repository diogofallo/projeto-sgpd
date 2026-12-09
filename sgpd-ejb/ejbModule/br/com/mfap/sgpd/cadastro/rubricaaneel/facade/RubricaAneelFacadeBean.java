package br.com.mfap.sgpd.cadastro.rubricaaneel.facade;

import java.util.List;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import br.com.mfap.sgpd.prj.rubricaaneel.model.PrjRubricaAneel;
import br.com.mfap.sgpd.prj.rubricaaneel.model.PrjRubricaMenor;
import br.com.mfap.sgpd.template.GenericFacadeBean;

@Stateless
public class RubricaAneelFacadeBean extends GenericFacadeBean<PrjRubricaMenor> implements RubricaAneelFacade {
	@PersistenceContext
	private EntityManager em;
	
	public RubricaAneelFacadeBean() {
		super(PrjRubricaMenor.class);
	}
	
	protected EntityManager getEM() {
		return em;
	}
	
	public List<PrjRubricaMenor> findAll() {
		return em.createQuery("SELECT r FROM PrjRubricaMenor r ORDER BY r.ordem")
			.getResultList();
	}

	public List<PrjRubricaMenor> findByDescricao(String descricao) {
		return em.createQuery("SELECT r FROM PrjRubricaMenor r WHERE UPPER(r.descricao) LIKE UPPER(:descricao) ORDER BY r.ordem")
			.setParameter("descricao","%" + descricao + "%")
			.getResultList();
	}
	
	public List<PrjRubricaAneel> findAllRubricaAneel() {
		return em.createQuery("SELECT r FROM PrjRubricaAneel r ORDER BY r.ordem")
			.getResultList();
	}
	
	public List<PrjRubricaMenor> findRubricaByTipo(String tipo) {
		return em.createQuery("SELECT r FROM PrjRubricaMenor r WHERE r.rubricaAneel.tipoRecurso = :tipo")
			.setParameter("tipo", tipo)
			.getResultList();
	}
}
