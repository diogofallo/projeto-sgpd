package br.com.mfap.sgpd.menu.facade;

import java.util.List;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.Query;

import org.jboss.seam.Component;

import br.com.mfap.sgpd.grupo.model.Grupo;
import br.com.mfap.sgpd.menu.model.Menu;
import br.com.mfap.sgpd.template.GenericFacadeBean;
import br.com.mfap.sgpd.usuario.model.Usuario;

@Stateless
public class MenuFacadeBean extends GenericFacadeBean<Menu> implements MenuFacade {
	public MenuFacadeBean() {
		super(Menu.class);
	}

	protected EntityManager getEM() {
		return (EntityManager) Component.getInstance("em");
	}

	public List<Menu> findParents(Usuario usuario) {
		Query q = this.getEM().createQuery(
				"SELECT p.menu FROM Usuario u,    " +
				"IN (u.grupo.permissaoList) p     " +
				"WHERE p.menu.menuPai IS NULL AND " +
				"      u = :user  AND             " +
				"      (p.inserir = 'S' OR        " +
				"       p.alterar = 'S' OR        " +
				"       p.remover = 'S' OR        " +
				"       p.visualizar = 'S')       " +
				"ORDER BY p.menu.ordem            ");
		
		q.setParameter("user", usuario);
		return q.getResultList();
	}
	
	public List<Menu> findChildrens(Usuario usuario, Menu menu) {
		Query q = this.getEM().createQuery("" +
				"SELECT p.menu FROM Usuario u, " +
				"IN (u.grupo.permissaoList) p " +
				"WHERE p.menu.menuPai = :menu " +
					"AND u = :user " +
					"AND (p.inserir = 'S' OR p.alterar = 'S' OR p.remover = 'S' OR p.visualizar = 'S') " +
				"ORDER BY p.menu.ordem");
		
		q.setParameter("menu", menu);
		q.setParameter("user", usuario);
		return q.getResultList();
	}
	
	public List<Menu> findAll() {
		return this.getEM().createQuery("SELECT m FROM Menu m ORDER BY m.ordem").getResultList();
	}
	
	public List<Menu> findByGrupo(Grupo grupo) {
		Query q = this.getEM().createQuery("SELECT gp.menu FROM Grupo g, " +
				"IN (g.permissaoList) gp " +
				"WHERE g = :grupo " +
				"ORDER BY gp.menu.ordem");
		
		q.setParameter("grupo", grupo);
		List<Menu> l = (List<Menu>)q.getResultList();
		return l;
	}
}
