package br.com.mfap.sgpd.cadastro.contasrol.action;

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

import br.com.mfap.sgpd.cadastro.contasrol.facade.ContasROLFacade;
import br.com.mfap.sgpd.cadastro.contasrol.model.ContasROL;
import br.com.mfap.sgpd.cadastro.link.model.Link;

@Stateful @Name("contasrol") @Scope(ScopeType.CONVERSATION)
public class ContasROLActionBean implements ContasROLAction {
	@EJB
	private ContasROLFacade facade;
	
	@In
	private FacesMessages facesMessages;
	
	private HashMap hmFilter;
	private boolean editable;
	
	private Link selected;

	public ContasROLActionBean() { 
		hmFilter = new HashMap();
		editable = true;
	}
	
	public HashMap getHmFilter() { return hmFilter; }
	public void setHmFilter(HashMap hmFilter) { this.hmFilter = hmFilter; }
	
	public boolean isEditable() { return editable; }
	public void setEditable(boolean editable) { this.editable = editable; }
	
	@Begin(join=true)
	public void find() {
		selected = null;
	}
	
	public void select() { }
	
	public String view() {
		editable = false;
		return "cad-contasrol-edit";
	}
	
	@Begin(join=true)
	public String add() {
		editable = true;
		return "cad-contasrol-edit";
	}
	
	public String edit() {
		editable = true;
		return "cad-contasrol-edit";
	}
	
	@End
	public String delete() throws Exception {
		//facade.delete(selected);
		facesMessages.addFromResourceBundle("default.edit.message.deleted");
		clearView();
		
		return "cad-contasrol-find";
	}
	
	public String cancel() {
		return "cad-contasrol-find";
	}
	
	
	@End
	public String save() throws Exception {
		if(selected.getId() == null) {
			//facade.insert(selected);
			facesMessages.addFromResourceBundle("default.edit.message.inserted");
		} else {
			//facade.update(selected);
			facesMessages.addFromResourceBundle("default.edit.message.edited");
		}
		
		clearView();
		return "cad-contasrol-find";
	}

	private void clearView() {
		selected = null;
		hmFilter = new HashMap();
	}

	@Destroy @Remove
	public void destroy() { }
}
