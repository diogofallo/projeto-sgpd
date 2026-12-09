package br.com.mfap.sgpd.cadastro.link.action;

import java.util.HashMap;
import java.util.List;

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

import br.com.mfap.sgpd.cadastro.categorialink.model.CategoriaLink;
import br.com.mfap.sgpd.cadastro.link.facade.LinkFacade;
import br.com.mfap.sgpd.cadastro.link.model.Link;

@Stateful @Name("link") @Scope(ScopeType.CONVERSATION)
public class LinkActionBean implements LinkAction {
	@EJB
	private LinkFacade facade;
	
	@In
	private FacesMessages facesMessages;
	
	@DataModel(value="linkResultList")
	private List<Link> resultList;
	
	@Out(required=false, scope=ScopeType.CONVERSATION, value="linkSelected") @DataModelSelection("linkResultList")
	private Link selected;
	
	private HashMap hmFilter;
	private boolean editable;
	
	public LinkActionBean() { 
		hmFilter = new HashMap();
		editable = true;
	}
	
	public HashMap getHmFilter() { return hmFilter; }
	public void setHmFilter(HashMap hmFilter) { this.hmFilter = hmFilter; }
	
	public boolean isEditable() { return editable; }
	public void setEditable(boolean editable) { this.editable = editable; }
	
	@Begin(join=true)
	public void find() {
		String titulo = (String) hmFilter.get("titulo");
		CategoriaLink categoria = (CategoriaLink) hmFilter.get("categoria");
		
		resultList = facade.findByTituloAndCategoria(titulo, categoria);
		selected = null;
	}
	
	public void select() { }
	
	public String view() {
		editable = false;
		return "cad-link-edit";
	}
	
	@Begin(join=true)
	public String add() {
		selected = new Link();
		
		editable = true;
		return "cad-link-edit";
	}
	
	public String edit() {
		editable = true;
		return "cad-link-edit";
	}
	
	@End
	public String delete() throws Exception {
		facade.delete(selected);
		facesMessages.addFromResourceBundle("default.edit.message.deleted");
		clearView();
		
		return "cad-link-find";
	}
	
	public String cancel() {
		return "cad-link-find";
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
		return "cad-link-find";
	}

	private void clearView() {
		resultList = null;
		selected = null;
		hmFilter = new HashMap();
	}

	@Destroy @Remove
	public void destroy() { }
}
