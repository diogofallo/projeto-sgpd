package br.com.mfap.sgpd.cadastro.ordem.action;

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

import br.com.mfap.sgpd.cadastro.centrocusto.model.TipoCentroCusto;
import br.com.mfap.sgpd.cadastro.ordem.facade.OrdemFacade;
import br.com.mfap.sgpd.cadastro.ordem.model.Ordem;

@Stateful @Name("ordem") @Scope(ScopeType.CONVERSATION)
public class OrdemActionBean implements OrdemAction {
	@EJB
	private OrdemFacade facade;
	
	@In
	private FacesMessages facesMessages;
	
	@DataModel("ordemResultList")
	private List<Ordem> resultList;
	
	@Out(required=false, scope=ScopeType.CONVERSATION, value="ordemSelected") @DataModelSelection("ordemResultList")
	private Ordem selected;
	
	private HashMap hmFilter;
	private boolean editable;
	
	public OrdemActionBean() { 
		hmFilter = new HashMap();
		editable = true;
	}
	
	public HashMap getHmFilter() { return hmFilter; }
	public void setHmFilter(HashMap hmFilter) { this.hmFilter = hmFilter; }
	
	public boolean isEditable() { return editable; }
	public void setEditable(boolean editable) { this.editable = editable; }

	@Begin(join=true)
	public void find() {
		String descricao = (String) hmFilter.get("descricao");
		TipoCentroCusto tipoCentroCusto = (TipoCentroCusto) hmFilter.get("tipoCentroCusto");
		
		resultList = facade.findByDescricaoAndTipo(descricao, tipoCentroCusto);
		selected = null;
	}
	
	public void select() { }
	
	public String view() {
		editable = false;
		return "cad-ordem-edit";
	}
	
	@Begin(join=true)
	public String add() {
		selected = new Ordem();
		
		editable = true;
		return "cad-ordem-edit";
	}
	
	public String edit() {
		editable = true;
		return "cad-ordem-edit";
	}
	
	@End
	public String delete() throws Exception {
		facade.delete(selected);
		facesMessages.addFromResourceBundle("default.edit.message.deleted");
		clearView();
		
		return "cad-ordem-find";
	}
	
	public String cancel() {
		return "cad-ordem-find";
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
		return "cad-ordem-find";
	}

	private void clearView() {
		resultList = null;
		selected = null;
		hmFilter = new HashMap();
	}

	@Destroy @Remove
	public void destroy() { }
}
