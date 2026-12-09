package br.com.mfap.sgpd.cadastro.rubricaaneel.action;

import java.util.HashMap;
import java.util.List;

import javax.ejb.EJB;
import javax.ejb.Remove;
import javax.ejb.Stateful;

import org.jboss.seam.ScopeType;
import org.jboss.seam.annotations.Begin;
import org.jboss.seam.annotations.Create;
import org.jboss.seam.annotations.Destroy;
import org.jboss.seam.annotations.End;
import org.jboss.seam.annotations.In;
import org.jboss.seam.annotations.Name;
import org.jboss.seam.annotations.Out;
import org.jboss.seam.annotations.Scope;
import org.jboss.seam.annotations.datamodel.DataModel;
import org.jboss.seam.annotations.datamodel.DataModelSelection;
import org.jboss.seam.core.FacesMessages;

import br.com.mfap.sgpd.cadastro.rubricaaneel.facade.RubricaAneelFacade;
import br.com.mfap.sgpd.prj.rubricaaneel.model.PrjRubricaAneel;
import br.com.mfap.sgpd.prj.rubricaaneel.model.PrjRubricaMenor;

@Stateful @Name("rubricaAneel") @Scope(ScopeType.CONVERSATION)
public class RubricaAneelActionBean implements RubricaAneelAction {
	@EJB
	private RubricaAneelFacade facade;
	
	@In
	private FacesMessages facesMessages;
	
	@DataModel(value="rubricaAneelResultList")
	private List<PrjRubricaMenor> resultList;
	
	@Out(required=false, scope=ScopeType.CONVERSATION, value="rubricaAneelSelected") @DataModelSelection("rubricaAneelResultList")
	private PrjRubricaMenor selected;
	
	private HashMap hmFilter;
	private boolean editable;
	
	public RubricaAneelActionBean() { 
		hmFilter = new HashMap();
		editable = true;
	}
	
	public HashMap getHmFilter() { return hmFilter; }
	public void setHmFilter(HashMap hmFilter) { this.hmFilter = hmFilter; }
	
	public boolean isEditable() { return editable; }
	public void setEditable(boolean editable) { this.editable = editable; }
	
	public List<PrjRubricaMenor> getAll() {
		return facade.findAll();
	}
	
	public List<PrjRubricaAneel> getAllRubricaAneel() {
		return facade.findAllRubricaAneel();
	}
	
	public void begin() {
		resultList = facade.findByDescricao("");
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
		return "cad-rubricaaneel-edit";
	}
	
	@Begin(join=true)
	public String add() {
		selected = new PrjRubricaMenor();
		
		editable = true;
		return "cad-rubricaaneel-edit";
	}
	
	public String edit() {
		editable = true;
		return "cad-rubricaaneel-edit";
	}
	
	@End
	public String delete() throws Exception {
		facade.delete(selected);
		facesMessages.addFromResourceBundle("default.edit.message.deleted");
		clearView();
		
		return "cad-rubricaaneel-find";
	}
	
	public String cancel() {
		return "cad-rubricaaneel-find";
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
		return "cad-rubricaaneel-find";
	}

	private void clearView() {
		resultList = null;
		selected = null;
		hmFilter = new HashMap();
	}

	@Destroy @Remove
	public void destroy() { }
}
