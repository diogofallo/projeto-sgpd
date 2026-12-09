package br.com.mfap.sgpd.cadastro.entidade.action;

import java.util.ArrayList;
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
import org.jboss.seam.annotations.FlushModeType;
import org.jboss.seam.annotations.In;
import org.jboss.seam.annotations.Name;
import org.jboss.seam.annotations.Out;
import org.jboss.seam.annotations.Scope;
import org.jboss.seam.annotations.datamodel.DataModel;
import org.jboss.seam.annotations.datamodel.DataModelSelection;
import org.jboss.seam.core.FacesMessages;


import br.com.mfap.sgpd.cadastro.entidade.facade.DadosFornecedorFacade;
import br.com.mfap.sgpd.cadastro.entidade.model.ContatoFornecedor;
import br.com.mfap.sgpd.cadastro.entidade.model.DadosFornecedor;
import br.com.mfap.sgpd.cadastro.entidade.model.EnderecoFornecedor;
import br.com.mfap.sgpd.prj.entidade.model.PrjEntidade;
import br.com.mfap.sgpd.prj.entidade.model.PrjTipoEntidade;
import br.com.mfap.sgpd.util.ListOrganizer;


@Stateful @Name("dadosFornecedor") @Scope(ScopeType.CONVERSATION)
public class DadosFornecedorActionBean implements DadosFornecedorAction {
	@EJB
	private DadosFornecedorFacade facade;
	
	@In
	private FacesMessages facesMessages;
	
	@DataModel(value="entidadeResultList")
	private List<PrjEntidade> resultList;
	
	@Out(required=false, scope=ScopeType.CONVERSATION, value="entidadeSelected") @DataModelSelection("entidadeResultList")
	private PrjEntidade entidade;
	
	@In(required=false, scope=ScopeType.CONVERSATION, value="dadosFornecedorSelected") @Out(required=false, scope=ScopeType.CONVERSATION, value="dadosFornecedorSelected")
	private DadosFornecedor selected;
	
	private HashMap hmFilter;
	private boolean editable;
	
	public DadosFornecedorActionBean() {
		hmFilter = new HashMap();
		editable = true;
	}

	public HashMap getHmFilter() { return hmFilter; }
	public void setHmFilter(HashMap hmFilter) { this.hmFilter = hmFilter; }
	
	public boolean isEditable() { return editable; }
	public void setEditable(boolean editable) { this.editable = editable; }
	
	public boolean isEditableEntidade() {
		if(editable && selected != null && selected.getPrjEntidade() != null && 
		selected.getPrjEntidade().getFlag() != null && selected.getPrjEntidade().getFlag().equals("SGPD"))
			return true;
		
		return false;
	}
	
	public List<PrjTipoEntidade> getAllTipoEntidade() {
		return facade.findAllTipoEntidade();
	}

	@Begin(join=true, flushMode=FlushModeType.MANUAL)
	public void find() {
		String razaoSocial = (String) hmFilter.get("razao_social");
		String cnpj = (String) hmFilter.get("cnpj");
		
		resultList = facade.findEntidadeByRazaoSocialAndCnpj(razaoSocial,cnpj);
		entidade = null;
		selected = null;
	}
	
	public void select() { }
	
	public String view() {
		selected = facade.findByEntidade(entidade);
		if(selected == null) {
			selected = new DadosFornecedor();
			selected.setPrjEntidade(entidade);
		}
		
		editable = false;
		return "cad-dados_fornecedor-edit";
	}
	
	public String edit() {
		selected = facade.findByEntidade(entidade);
		if(selected == null) {
			selected = new DadosFornecedor();
			selected.setPrjEntidade(entidade);
		}
		
		editable = true;
		return "cad-dados_fornecedor-edit";
	}
	
	@End
	public String delete() throws Exception {
		facade.delete(facade.findByEntidade(entidade));
		facesMessages.addFromResourceBundle("default.edit.message.deleted");
		clearView();
		
		return "cad-dados_fornecedor-find";
	}
	
	public String cancel(){
		
		try{
			if(this.selected.getId()!=null){
				
				ListOrganizer.removeNullIds(this.selected.getEnderecoFornecedorList());
				ListOrganizer.removeNullIds(this.selected.getContatoFornecedorList());
				
				facade.refresh(this.selected);
			}
		}
		catch(Exception e){
			e.printStackTrace();
		}
		return "cad-dados_fornecedor-find";
	}
	
	@End
	public String save() throws Exception {
		
		if (facade.TemOutro(selected)) {
		    facesMessages.add(FacesMessage.SEVERITY_ERROR, "Já existe um grupo cadastrado com este Dados");
		    return "";
		}
		if(selected.getId() == null) {
			if(selected.getPrjEntidade().getId() == null)
				selected.getPrjEntidade().setId(selected.getPrjEntidade().getCnpj());
			
			facade.insert(selected);
			facesMessages.addFromResourceBundle("default.edit.message.inserted");
		} else {
			facade.update(selected);
			facesMessages.addFromResourceBundle("default.edit.message.edited");
		}
		
		clearView();
		return "cad-dados_fornecedor-find";
	}

	private void clearView() {
		resultList = null;
		selected = null;
		entidade = null;
		hmFilter = new HashMap();
	}

	@Destroy @Remove
	public void destroy() { }

	@Begin(join=true, flushMode=FlushModeType.MANUAL)
	public String add() {
		PrjEntidade ent = new PrjEntidade();
		ent.setFlag("SGPD");
		
		selected = new DadosFornecedor();
		selected.setPrjEntidade(ent);
		selected.setContatoFornecedorList(new ArrayList<ContatoFornecedor>());
		selected.setEnderecoFornecedorList(new ArrayList<EnderecoFornecedor>());
		
		editable = true;
		return "cad-dados_fornecedor-edit";
	}
}
