package br.com.mfap.sgpd.prj.core.ativo.action;

import java.util.HashMap;
import java.util.List;

import javax.ejb.EJB;
import javax.ejb.Remove;
import javax.ejb.Stateful;

import org.jboss.seam.Component;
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

import br.com.mfap.sgpd.XML.gestao.projeto.cadastro.projetobase.action.GestaoProjetoBean;
import br.com.mfap.sgpd.XML.gestao.projeto.cadastro.projetobase.model.GestaoProjetoModel;
import br.com.mfap.sgpd.menu.model.Menu;
import br.com.mfap.sgpd.prj.area.action.PrjAreaAction;
import br.com.mfap.sgpd.prj.beneficio.action.PrjBeneficioAction;
import br.com.mfap.sgpd.prj.core.ativo.facade.PrjProjetoAtivoFacade;
import br.com.mfap.sgpd.prj.projeto.model.PrjProjeto;

@Stateful
@Name("prj.ativoAction") @Scope(ScopeType.CONVERSATION)
public class PrjProjetoAtivoActionBean implements PrjProjetoAtivoAction {
	@EJB
	private PrjProjetoAtivoFacade facade;
	
	@In
	private FacesMessages facesMessages;
	
	@In(required=false, scope=ScopeType.SESSION)
	private Menu menu;
	
	@DataModel(value="prj.ativoAction_projetoList")
	private List<PrjProjeto> projetoList;
	
	@Out(required=false, scope=ScopeType.CONVERSATION, value="prj.ativoAction_projetoSelected") @DataModelSelection("prj.ativoAction_projetoList") 
	private PrjProjeto projetoSelected;
	
	@In(required=false, scope=ScopeType.SESSION, value="prj.ativo") @Out(required=false, scope=ScopeType.SESSION, value="prj.ativo")
	private PrjProjeto ativo;
	
	@Out(required=false, scope=ScopeType.SESSION, value="prj.areaAction")
	private PrjAreaAction areaAction;
	
	@Out(required=false, scope=ScopeType.SESSION, value="prj.beneficioAction")
	private PrjBeneficioAction beneficioAction;
	
	private HashMap hmFilter;
	
	public PrjProjeto getAtivo() {
		return ativo;
	}

	public void setAtivo(PrjProjeto ativo) {
		this.ativo = ativo;
	}

	public PrjProjetoAtivoActionBean() { 
		hmFilter = new HashMap();
	}
	
	public HashMap getHmFilter() { return hmFilter; }
	public void setHmFilter(HashMap hmFilter) { this.hmFilter = hmFilter; }
	
	@Begin(join=true)
	public void find() {
		String nome = (String) hmFilter.get("nome");
		String titulo = (String) hmFilter.get("titulo");
		
		projetoList = facade.findProjeto(nome, titulo);
	}
	
	public void select() { }
	
	@End(beforeRedirect=true)
	public String active() {
		GestaoProjetoBean gestao = (GestaoProjetoBean) Component.getInstance("GestaoProjetoBean");
		if(gestao.getGestaoAtivo()!=null){
			gestao.setIdProjeto(0);
		}
		ativo = projetoSelected;
		
		projetoSelected = null;
		projetoList = null;
		
		areaAction = null;
		beneficioAction = null;
		
		return menu.getAction();
	}
	
	@End
	public void remove() throws Exception {
		if(ativo != null && ativo.getNome().equals(projetoSelected.getNome())) {
			ativo = null;
		}
		
		facade.delete(projetoSelected);
		facesMessages.addFromResourceBundle("default.edit.message.deleted");
	
		projetoSelected = null;
		projetoList = null;
		
		areaAction = null;
		beneficioAction = null;
	}
	
	public String menuPage(){
		return "prj-ativo";
	}
	
	public String editName() throws Exception {
		facade.refresh(projetoSelected);
		return "prj-change_name";
	}
	
	public String cancelEditName() throws Exception {
		facade.refresh(projetoSelected);
		
		return "prj-ativo";
	}
	
	@End
	public String saveEditName() throws Exception {
		if(ativo != null && ativo.getNome().equals(projetoSelected.getNome())) {
			ativo = null;
		}
		
		facade.update(projetoSelected);
		facesMessages.addFromResourceBundle("default.edit.message.edited");
	
		projetoSelected = null;
		projetoList = null;
		
		areaAction = null;
		beneficioAction = null;
		
		return "prj-ativo";
	}
	
	@Destroy @Remove
	public void destroy() { }
}
