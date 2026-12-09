package br.com.mfap.sgpd.grupo.action;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Set;

import javax.ejb.EJB;
import javax.ejb.Remove;
import javax.ejb.Stateful;

import org.jboss.seam.ScopeType;
import org.jboss.seam.annotations.Begin;
import org.jboss.seam.annotations.Destroy;
import org.jboss.seam.annotations.End;
import org.jboss.seam.annotations.In;
import org.jboss.seam.annotations.Name;
import org.jboss.seam.annotations.Out;
import org.jboss.seam.annotations.Scope;
import org.jboss.seam.annotations.datamodel.DataModel;
import org.jboss.seam.annotations.datamodel.DataModelSelection;
import org.jboss.seam.core.FacesMessages;

import br.com.mfap.sgpd.grupo.facade.GrupoFacade;
import br.com.mfap.sgpd.grupo.model.Grupo;
import br.com.mfap.sgpd.grupopermissao.facade.GrupoPermissaoFacade;
import br.com.mfap.sgpd.grupopermissao.model.GrupoPermissao;
import br.com.mfap.sgpd.menu.facade.MenuFacade;
import br.com.mfap.sgpd.menu.model.Menu;

@Stateful
@Name("grupoAction") @Scope(ScopeType.CONVERSATION)
public class GrupoActionBean implements GrupoAction {
	@EJB private GrupoFacade facade;
	@EJB private MenuFacade menuFacade;
	@EJB private GrupoPermissaoFacade grupoPermissaoFacade;
	
	@In
	private FacesMessages facesMessages;
	
	@DataModel
	private List<Grupo> grupoList;	
	@Out(required=false, scope=ScopeType.CONVERSATION) @DataModelSelection("grupoList")
	private Grupo grupoSelected;
	
	private HashMap hmFilter;
	private boolean editable;
	
	public List<Grupo> getAll() {
		return facade.findAll(); 
	}

	/**** NOVO - INICIO ****/
	private boolean lPermissoes;
	public boolean getPermissoesEditando() { return lPermissoes; }
	public void setPermissoesEditando(boolean lPermissoes) { this.lPermissoes = lPermissoes; }
	
	private List<Menu> listaDisponiveis;
	public List<Menu> getListaDisponiveis() {
		lPermissoes = false;
		if (listaDisponiveis == null) {
			listaDisponiveis = menuFacade.findAll();
			if ((grupoSelected != null) && (grupoSelected.getId() != null)) {
				List<Menu>listaAtual = menuFacade.findByGrupo(grupoSelected);
				for(Menu md : listaDisponiveis) {
					md.setSelecionado(false);
					for(Menu ms : listaAtual) {
						if (md.getId() == ms.getId()) {
							md.setSelecionado(true);
							break;
						}						
					}				
				}			
				listaAtual = null;
			} else {
				for(Menu md : listaDisponiveis) {
					md.setSelecionado(false);
				}							
			}
		}
		permissaoList = null;
		return listaDisponiveis; 
	}
	public void setListaDisponiveis(List<Menu> listaDisponiveis) { this.listaDisponiveis = listaDisponiveis; }
	
	private Set<Menu> listaSelecionados;
	public Set<Menu> getListaSelecionados() { return listaSelecionados; }
	public void setListaSelecionados(Set<Menu> listaDisponiveis) { this.listaSelecionados = listaSelecionados; }

	private List<GrupoPermissao> permissaoList;
	public List<GrupoPermissao> getPermissoes() {
		lPermissoes = true;
		if (listaDisponiveis == null) getListaDisponiveis();
		permissaoList = new ArrayList<GrupoPermissao>();
		GrupoPermissao gp;
		for(Menu m : listaDisponiveis) {
			if ((m != null) && (m.getSelecionado())) {
				try {
					gp = grupoPermissaoFacade.findGrupoPermissao(grupoSelected, m);
				} catch(Exception e) {
					gp = new GrupoPermissao();
					gp.setMenu(m);
					gp.setGrupo(grupoSelected);
					if(m.getMenuPai() == null) {
						gp.setBAlterar(true);
						gp.setBInserir(true);
						gp.setBRemover(true);
						gp.setBVisualizar(true);
					}
				}		
				permissaoList.add(gp);
			}
		}
		gp = null;
		return permissaoList;
	}	
	public void setPermissoes(List<GrupoPermissao> permissoes) { permissaoList = permissoes; }
	/**** NOVO - FIM ****/

	public GrupoActionBean() { 
		hmFilter = new HashMap();
		editable = true;
	}
	
	public HashMap getHmFilter() { return hmFilter; }
	public void setHmFilter(HashMap hmFilter) { this.hmFilter = hmFilter; }
	
	public boolean isEditable() { return editable; }
	public void setEditable(boolean editable) { this.editable = editable; }
	
	@Begin(join=true)
	public void find() {
		String searchNome = (String) hmFilter.get("nome");		
		grupoList = facade.findByName(searchNome);
		grupoSelected = null;
	}
	
	public void select() { 
		listaDisponiveis = null;
	}
	
	public String view() {
		editable = false;
		return "adm-grupos-edit";
	}
	
	@Begin(join=true)
	public String add() {
		grupoSelected = new Grupo();		
		editable = true;
		return "adm-grupos-edit";
	}
	
	public String edit() {
		editable = true;
		return "adm-grupos-edit";
	}
	
	@End
	public String delete() throws Exception {
		facade.delete(grupoSelected);
		facesMessages.addFromResourceBundle("grupo.edit.message.deleted", grupoSelected.getNome());
		clearView();
		
		return "adm-grupos";
	}
	
	public String cancel() {
		listaDisponiveis = null;
		return "adm-grupos";
	}
	
	@End
	public String save() throws Exception {
	
		grupoSelected.setPermissaoList(permissaoList);
		if(grupoSelected.getId() == null) {
			facade.insert(grupoSelected);
			facesMessages.addFromResourceBundle("grupo.edit.message.inserted", grupoSelected.getNome());
		} else {
			facade.update(grupoSelected);
			facesMessages.addFromResourceBundle("grupo.edit.message.edited", grupoSelected.getNome());
		}
		clearView();
		return "adm-grupos";
	}

	public void clearView() {
		grupoList = null;
		grupoSelected = null;
		hmFilter = new HashMap();
	}
	
	@Destroy @Remove
	public void destroy() { }
}
