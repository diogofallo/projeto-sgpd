package br.com.mfap.sgpd.grupopermissao.facade;

import javax.ejb.Stateless;
import javax.ejb.TransactionAttribute;
import javax.ejb.TransactionAttributeType;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import br.com.mfap.sgpd.grupo.model.Grupo;
import br.com.mfap.sgpd.grupopermissao.model.GrupoPermissao;
import br.com.mfap.sgpd.menu.model.Menu;
import br.com.mfap.sgpd.template.GenericFacadeBean;

@Stateless @TransactionAttribute(TransactionAttributeType.REQUIRES_NEW)
public class GrupoPermissaoFacadeBean extends GenericFacadeBean<GrupoPermissao> implements GrupoPermissaoFacade {
	@PersistenceContext
	private EntityManager em;
	
	public GrupoPermissaoFacadeBean() {
		super(GrupoPermissao.class);
	}
	
	
	protected EntityManager getEM() {
		return em;
	}
	
	public GrupoPermissao findGrupoPermissao(Grupo grupo, Menu menu) {
		return (GrupoPermissao) em.createQuery("SELECT gp FROM GrupoPermissao gp WHERE gp.grupo = :grupo AND gp.menu = :menu")
			.setParameter("grupo", grupo)
			.setParameter("menu", menu)
			.getSingleResult();
	}
}
