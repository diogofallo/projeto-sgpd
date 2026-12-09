package br.com.mfap.sgpd.cadastro.categorialink.action;

import java.util.HashMap;
import java.util.List;

import javax.ejb.EJB;
import javax.ejb.Remove;
import javax.ejb.Stateful;
import javax.faces.application.FacesMessage;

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

import br.com.mfap.sgpd.cadastro.categorialink.facade.CategoriaLinkFacade;
import br.com.mfap.sgpd.cadastro.categorialink.model.CategoriaLink;

@Stateful @Name("categoriaLink") @Scope(ScopeType.CONVERSATION)
public class CategoriaLinkActionBean implements CategoriaLinkAction {
	@EJB
	private CategoriaLinkFacade facade;
	
	@In
	private FacesMessages facesMessages;
	
	@DataModel(value="categoriaLinkResultList")
	private List<CategoriaLink> resultList;
	
	@Out(required=false, scope=ScopeType.CONVERSATION, value="categoriaLinkSelected") @DataModelSelection("categoriaLinkResultList")
	private CategoriaLink selected;
	
	private HashMap hmFilter;
	private boolean editable;
	
	public CategoriaLinkActionBean() { 
		hmFilter = new HashMap();
		editable = true;
	}
	
	public HashMap getHmFilter() { return hmFilter; }
	public void setHmFilter(HashMap hmFilter) { this.hmFilter = hmFilter; }
	
	public boolean isEditable() { return editable; }
	public void setEditable(boolean editable) { this.editable = editable; }
	
	public List<CategoriaLink> getAll() {
		return facade.findAll();
	}
	
	@Begin(join=true)
	public void find() {
		String searchDescricao = (String) hmFilter.get("descricao");
		
		resultList = facade.findByDescricao(searchDescricao);
		selected = null;
	}
	
	public void select() { }
	
	public String view() {
		editable = false;
		return "cad-categorialink-edit";
	}
	
	@Begin(join=true)
	public String add() {
		selected = new CategoriaLink();
		
		editable = true;
		return "cad-categorialink-edit";
	}
	
	public String edit() {
		editable = true;
		return "cad-categorialink-edit";
	}
	
	@End
	public String delete() throws Exception {
		if (facade.CategoriaTemSites(selected)) {
			facesMessages.add(FacesMessage.SEVERITY_ERROR, "Esta categoria possui sites associados e não pode ser excluida");
			return "";
		}
		facade.delete(selected);
		facesMessages.addFromResourceBundle("default.edit.message.deleted");
		clearView();
		
		return "cad-categorialink-find";
	}
	
	public String cancel() {
		return "cad-categorialink-find";
	}
	
	
	@End
	public String save() throws Exception {
		if(selected.getId() == null) {
			facade.insert(selected);
			facesMessages.addFromResourceBundle("default.edit.message.inserted");
		} else {
			facade.update(selected);
			facesMessages.addFromResourceBundle("default.edit.message.edited");
		}
		
		clearView();
		return "cad-categorialink-find";
	}

	private void clearView() {
		resultList = null;
		selected = null;
		hmFilter = new HashMap();
	}

	@Destroy @Remove
	public void destroy() { }
}
