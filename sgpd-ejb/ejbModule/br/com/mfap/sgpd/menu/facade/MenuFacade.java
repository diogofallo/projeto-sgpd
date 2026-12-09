package br.com.mfap.sgpd.menu.facade;

import java.util.List;

import javax.ejb.Local;

import br.com.mfap.sgpd.grupo.model.Grupo;
import br.com.mfap.sgpd.menu.model.Menu;
import br.com.mfap.sgpd.template.GenericFacade;
import br.com.mfap.sgpd.usuario.model.Usuario;

@Local
public interface MenuFacade extends GenericFacade<Menu> {
	List<Menu> findParents(Usuario usuario);
	List<Menu> findChildrens(Usuario usuario, Menu menu);
	List<Menu> findByGrupo(Grupo grupo);
}
