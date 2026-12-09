package br.com.mfap.sgpd.menu.action;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.ejb.EJB;
import javax.ejb.Remove;
import javax.ejb.Stateful;
import javax.faces.component.UIParameter;
import javax.faces.context.FacesContext;
import javax.faces.event.ActionEvent;
import javax.persistence.EntityManager;

import org.jboss.seam.Component;
import org.jboss.seam.ScopeType;
import org.jboss.seam.annotations.Destroy;
import org.jboss.seam.annotations.Factory;
import org.jboss.seam.annotations.In;
import org.jboss.seam.annotations.Name;
import org.jboss.seam.annotations.Out;
import org.jboss.seam.annotations.Scope;
import org.jboss.seam.core.Conversation;

import enove.Util;

import br.com.mfap.sgpd.cadastro.materialapoio.facade.MaterialApoioFacade;
import br.com.mfap.sgpd.cadastro.materialapoio.model.MaterialApoio;
import br.com.mfap.sgpd.grupopermissao.model.GrupoPermissao;
import br.com.mfap.sgpd.menu.facade.MenuFacade;
import br.com.mfap.sgpd.menu.model.Menu;
import br.com.mfap.sgpd.prj.core.ativo.facade.PrjProjetoAtivoFacade;
import br.com.mfap.sgpd.prj.projeto.model.PrjProjeto;
import br.com.mfap.sgpd.usuario.model.Usuario;

@Stateful
@Name("menuAction")
@Scope(ScopeType.SESSION)
public class MenuActionBean implements MenuAction {
	@EJB
	private MenuFacade facade;
	
	@EJB
	private MaterialApoioFacade materiaApoioFacade;
	
	@EJB
	private PrjProjetoAtivoFacade projetoAtivoFacade;
	
	@In(required=false, scope=ScopeType.SESSION, value="prj.ativo") @Out(required=false, scope=ScopeType.SESSION, value="prj.ativo")
	private PrjProjeto projeto;
	
	@In(required=false, scope=ScopeType.SESSION) @Out(required=false, scope=ScopeType.SESSION)
	private Menu menu;
	
	@In(required=false, scope=ScopeType.SESSION)
	private Usuario usuario;
	
	@In(required=false, scope=ScopeType.SESSION) @Out(required=false, scope=ScopeType.SESSION)
	private List<Menu> completeMenu;
	
	public List<Menu> getAll() {
		return facade.findAll();
	}
	
	@Factory("completeMenu")
	public void getCompleteMenu() {
		if(completeMenu == null) {
			completeMenu = facade.findParents(usuario);
			for(Menu m : completeMenu) {
				setChildren(m);
			}
		}
	}
	
	private void setChildren(Menu m) {
		if(m.getNome().equals("INFORMACOES")) {
			List<MaterialApoio> l = materiaApoioFacade.findAll();
			if(m.getChildrenList() == null)
				m.setChildrenList(new ArrayList<Menu>());
			
			for(MaterialApoio ma : l) {
				Menu menu = new Menu();
				menu.setMenuPai(m);
				menu.setNome("MATERIAL_APOIO_" + ma.getId());
				menu.setMaterialApoio(ma);
				
				m.getChildrenList().add(menu);
			}
			
			
		} else {
			m.setChildrenList(facade.findChildrens(usuario, m));
			if(m.getChildrenList() != null && m.getChildrenList().size() > 0) {
				for(Menu mn : m.getChildrenList()) {
					setChildren(mn);
				}
			}
		}
	}
	
	public GrupoPermissao getPermissao() {
		if(usuario != null) {
			for(GrupoPermissao gp : usuario.getGrupo().getPermissaoList()) {
				if(gp.getMenu().equals(menu)) {
					return gp;
				}
			}
		}
		
		return null;
	}
	
	public void actionSelectMenu(ActionEvent e) {
		UIParameter pMenu = (UIParameter) e.getComponent().findComponent("menu");
		menu = (Menu) pMenu.getValue();
	}
	
	public String selectMenu() {
		
		String nome = null;
		Map<String, String> map = FacesContext.getCurrentInstance().getExternalContext().getRequestParameterMap();
		for(String s : map.keySet()) {
			if(s.contains("p_menu_sel")) {
				nome = map.get(s);
				break;
			}
		}
		
		for(Menu m : getAll()) {
			if(m.getNome().equals(nome)) {
				menu = m;
				Conversation.instance().end(true);
				
				if(projeto != null) {
					try {
						projeto = projetoAtivoFacade.findByPk(projeto.getId());
						projetoAtivoFacade.refresh(projeto);
					} catch (Exception e) {
						e.printStackTrace();
					}
				}
				return menu.getAction();
			}
		}
		return null;
	}
	
	public void actionDeselectMenu() {
		menu = null;
	}
	
	public String navigate() {
		return menu.getAction();
	}
	
	@Destroy @Remove
	public void destroy() {}

	public Menu getParentSelected() {
		if(menu != null) {
			Menu m = menu;
			while(m.getMenuPai() != null) {
				m = m.getMenuPai();
			}
	
			return m;
		}
		
		return null;
	}
}
