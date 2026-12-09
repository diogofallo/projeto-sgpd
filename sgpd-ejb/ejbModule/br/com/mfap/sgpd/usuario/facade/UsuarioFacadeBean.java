package br.com.mfap.sgpd.usuario.facade;

import java.util.List;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import br.com.mfap.sgpd.template.GenericFacadeBean;
import br.com.mfap.sgpd.usuario.model.Usuario;

@Stateless
public class UsuarioFacadeBean extends GenericFacadeBean<Usuario> implements UsuarioFacade {
	@PersistenceContext
	private EntityManager em;
	
	public UsuarioFacadeBean() {
		super(Usuario.class);
	}
	
	protected EntityManager getEM() {
		return em;
	}
	
	public List<Usuario> findByNomeAndUsername(String nome, String username) {
		return em.createQuery("SELECT u FROM Usuario u WHERE UPPER(nome) LIKE UPPER(:nome) AND UPPER(username) LIKE UPPER(:username)")
				.setParameter("nome", (nome == null ? "%" : nome + "%"))
				.setParameter("username", (username == null ? "%" : username + "%"))
				.getResultList();
	}
}
