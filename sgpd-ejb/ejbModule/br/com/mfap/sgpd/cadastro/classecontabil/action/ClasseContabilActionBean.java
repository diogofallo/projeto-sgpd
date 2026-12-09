package br.com.mfap.sgpd.cadastro.classecontabil.action;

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

import br.com.mfap.sgpd.cadastro.classecontabil.facade.ClasseContabilFacade;
import br.com.mfap.sgpd.cadastro.classecontabil.model.Aplicacao;
import br.com.mfap.sgpd.cadastro.classecontabil.model.ClasseContabil;
import br.com.mfap.sgpd.prj.rubricaaneel.model.PrjRubricaMenor;

@Stateful @Name("classeContabil") @Scope(ScopeType.CONVERSATION)
public class ClasseContabilActionBean implements ClasseContabilAction {
	@EJB
	private ClasseContabilFacade facade;
	
	@In
	private FacesMessages facesMessages;
	
	@DataModel(value="classeContabilResultList")
	private List<ClasseContabil> resultList;
	
	@Out(required=false, scope=ScopeType.CONVERSATION, value="classeContabilSelected") @DataModelSelection("classeContabilResultList")
	private ClasseContabil selected;
	
	private HashMap hmFilter;
	private boolean editable;
	
	public ClasseContabilActionBean() { 
		hmFilter = new HashMap();
		editable = true;
	}
	
	public HashMap getHmFilter() { return hmFilter; }
	public void setHmFilter(HashMap hmFilter) { this.hmFilter = hmFilter; }
	
	public boolean isEditable() { return editable; }
	public void setEditable(boolean editable) { this.editable = editable; }
	
	public List<Aplicacao> getAllAplicacao() {
		return facade.findAllAplicacao();
	}

	@Begin(join=true)
	public void find() {
		PrjRubricaMenor rubricaAneel = (PrjRubricaMenor) hmFilter.get("rubrica");
		String descricao = (String) hmFilter.get("descricao");
		
		resultList = facade.findByRubricaAndDescricao(descricao, rubricaAneel);
		selected = null;
	}
	
	public void select() { }
	
	public String view() {
		editable = false;
		return "cad-classecontabil-edit";
	}
	
	@Begin(join=true)
	public String add() {
		selected = new ClasseContabil();
		
		editable = true;
		return "cad-classecontabil-edit";
	}
	
	public String edit() {
		editable = true;
		return "cad-classecontabil-edit";
	}
	
	@End
	public String delete() throws Exception {
		facade.delete(selected);
		facesMessages.addFromResourceBundle("default.edit.message.deleted");
		clearView();
		
		return "cad-classecontabil-find";
	}
	
	public String cancel() {
		return "cad-classecontabil-find";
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
		return "cad-classecontabil-find";
	}

	private void clearView() {
		resultList = null;
		selected = null;
		hmFilter = new HashMap();
	}

	@Destroy @Remove
	public void destroy() { }
}
