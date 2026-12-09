package br.com.mfap.sgpd.lancamento.entidadeprojeto.action;

import java.util.HashMap;
import java.util.List;

import javax.ejb.EJB;
import javax.ejb.Remove;
import javax.ejb.Stateful;
import javax.faces.component.UIParameter;
import javax.faces.event.ActionEvent;

import org.jboss.seam.ScopeType;
import org.jboss.seam.annotations.Begin;
import org.jboss.seam.annotations.Destroy;
import org.jboss.seam.annotations.End;
import org.jboss.seam.annotations.Factory;
import org.jboss.seam.annotations.FlushModeType;
import org.jboss.seam.annotations.In;
import org.jboss.seam.annotations.Name;
import org.jboss.seam.annotations.Out;
import org.jboss.seam.annotations.Scope;
import org.jboss.seam.annotations.datamodel.DataModel;
import org.jboss.seam.annotations.datamodel.DataModelSelection;
import org.jboss.seam.core.FacesMessages;

import br.com.mfap.sgpd.lancamento.entidadeprojeto.facade.EntidadeProjetoFacade;
import br.com.mfap.sgpd.prj.entidade.model.PrjEntidade;
import br.com.mfap.sgpd.prj.entidade.model.PrjFuncaoEntidade;
import br.com.mfap.sgpd.prj.entidade.model.PrjProjetoEntidade;
import br.com.mfap.sgpd.prj.projeto.model.PrjProjeto;

@Stateful @Name("entidadeProjeto") @Scope(ScopeType.CONVERSATION)
public class EntidadeProjetoActionBean implements EntidadeProjetoAction {
	@EJB
	private EntidadeProjetoFacade facade;
	
	@In
	private FacesMessages facesMessages;
	
	@In(required=false, scope=ScopeType.SESSION, value="prj.ativo")
	private PrjProjeto ativo;
	
	@DataModel(value="entidadeProjetoResultList")
	private List<PrjProjetoEntidade> resultList;
	
	@Out(required=false, scope=ScopeType.CONVERSATION, value="entidadeProjetoSelected") @DataModelSelection("entidadeProjetoResultList")
	private PrjProjetoEntidade selected;
	
	private HashMap hmLov;
	
	private List<PrjEntidade> entidadeLovList;

	private boolean editable;
	
	public EntidadeProjetoActionBean() { 
		hmLov = new HashMap();
	}
	
	public List<PrjProjetoEntidade> getAllPrj() {
		return facade.findProjetoEntidadeByProjetoAndFlag(ativo, "PRJ");
	}
	
	public List<PrjFuncaoEntidade> getAllFuncaoEntidade() {
		return facade.findAllFuncaoEntidade();
	}
	
	public List<PrjEntidade> getEntidadeLovList() { return entidadeLovList; }
	
	public HashMap getHmLov() { return hmLov; }
	public void setHmLov(HashMap hmLov) { this.hmLov = hmLov; }
	
	public boolean isEditable() { return editable; }

	@Begin(join=true, flushMode=FlushModeType.MANUAL)
	@Factory("entidadeProjetoResultList")
	public void findAll() {
		resultList = facade.findProjetoEntidadeByProjetoAndFlag(ativo, null);
	}
	
	public String add() {
		selected = new PrjProjetoEntidade();
		selected.setFlag("SGPD");
		selected.setProjeto(ativo);
		
		editable = true;
		
		return "cad-entidades-edit";
	}
	
	public String edit() {
		editable = true;
		return "cad-entidades-edit";
	}
	
	public String view() {
		editable = false;
		return "cad-entidades-edit";
	}
	
	@End
	public String delete() throws Exception {
		ativo.getProjetoEntidadeList().remove(selected);
		facade.delete(selected);
		
		resultList = null;
		selected = null;
		
		facesMessages.addFromResourceBundle("default.edit.message.deleted");
		
		return "";
	}
	
	public void select() { }
	
	public void selectEntidade(ActionEvent evt) {
		UIParameter param = (UIParameter) evt.getComponent().getChildren().get(0);
		Object id = param.getValue().toString();
		for(PrjEntidade e : entidadeLovList) {
			if(e.getId().equals(id)) {
				selected.setEntidade(e);
				break;
			}
		}
	}
	
	public void resetLov() {
		entidadeLovList = null;
	}
	
	public void find() {
		String razaoSocial = (String) hmLov.get("razao_social");
		String cnpj = (String) hmLov.get("cnpj");
		
		if(cnpj != null)
			cnpj = cnpj.replace(".", "").replace("-", "").replace("/", "");
		
		entidadeLovList = facade.findEntidadePossibleByRazaoSocialAndCnpj(ativo, razaoSocial, cnpj);
	}
	
	@End
	public String save() throws Exception {
		ativo.getProjetoEntidadeList().add(selected);
		facade.insert(selected);
		
		resultList = null;
		selected = null;
		
		facesMessages.addFromResourceBundle("default.edit.message.inserted");
		
		return "cad-entidades-find";
	}
	
	public String cancel() {
		resultList = null;
		selected = null;
		return "cad-entidades-find";
	}
	
	@Remove @Destroy
	public void destroy() { }
}
