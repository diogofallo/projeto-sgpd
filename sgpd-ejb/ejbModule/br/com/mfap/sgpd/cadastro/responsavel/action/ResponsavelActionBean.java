package br.com.mfap.sgpd.cadastro.responsavel.action;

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

import br.com.mfap.sgpd.cadastro.responsavel.facade.ResponsavelFacade;
import br.com.mfap.sgpd.cadastro.responsavel.model.Responsavel;

@Stateful @Name("responsavel") @Scope(ScopeType.CONVERSATION)
public class ResponsavelActionBean implements ResponsavelAction {
	@EJB
	private ResponsavelFacade facade;
	
	@In
	private FacesMessages facesMessages;
	
	@DataModel(value="responsavelResultList")
	private List<Responsavel> resultList;
	
	@Out(required=false, scope=ScopeType.CONVERSATION, value="responsavelSelected") @DataModelSelection("responsavelResultList")
	private Responsavel selected;
	
	private HashMap hmFilter;
	private boolean editable;
	
	public ResponsavelActionBean() { 
		hmFilter = new HashMap();
		editable = true;
	}
	
	public HashMap getHmFilter() { return hmFilter; }
	public void setHmFilter(HashMap hmFilter) { this.hmFilter = hmFilter; }
	
	public boolean isEditable() { return editable; }
	public void setEditable(boolean editable) { this.editable = editable; }
	
	public List<Responsavel> getAll() {
		return facade.findAll();
	}

	@Begin(join=true)
	public void find() {
		String searchNome = (String) hmFilter.get("nome");
		
		resultList = facade.findByNome(searchNome);
		selected = null;
	}
	
	public void select() { }
	
	public String view() {
		editable = false;
		return "cad-responsavel-edit";
	}
	
	@Begin(join=true)
	public String add() {
		selected = new Responsavel();
		
		editable = true;
		return "cad-responsavel-edit";
	}
	
	public String edit() {
		editable = true;
		return "cad-responsavel-edit";
	}
	
	@End
	public String delete() throws Exception {
		facade.delete(selected);
		facesMessages.addFromResourceBundle("default.edit.message.deleted");
		clearView();
		
		return "cad-responsavel-find";
	}
	
	public String cancel() {
		return "cad-responsavel-find";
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
		return "cad-responsavel-find";
	}

	private void clearView() {
		resultList = null;
		selected = null;
		hmFilter = new HashMap();
	}

	@Destroy @Remove
	public void destroy() { }
}
