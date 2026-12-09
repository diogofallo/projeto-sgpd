package br.com.mfap.sgpd.cadastro.grupoprojeto.action;

import java.util.Date;
import java.util.HashMap;
import java.util.List;

import javax.ejb.EJB;
import javax.ejb.Remove;
import javax.ejb.Stateful;
import javax.faces.application.FacesMessage;
import javax.persistence.EntityManager;
import javax.persistence.Query;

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

import br.com.mfap.sgpd.cadastro.categorialink.model.CategoriaLink;
import br.com.mfap.sgpd.cadastro.grupoprojeto.facade.ProjetoFacade;
import br.com.mfap.sgpd.cadastro.grupoprojeto.facade.ProjetoFacadeBean;
import br.com.mfap.sgpd.cadastro.grupoprojeto.model.Projeto;
import br.com.mfap.sgpd.cadastro.grupoprojeto.model.ProjetoPrjProjeto;
import br.com.mfap.sgpd.cadastro.ordem.model.Ordem;
import br.com.mfap.sgpd.prj.projeto.model.PrjProjeto;
import br.com.mfap.sgpd.usuario.model.Usuario;
import br.com.mfap.sgpd.util.ListOrganizer;

@Stateful @Name("projeto") @Scope(ScopeType.CONVERSATION)
public class ProjetoActionBean implements ProjetoAction {
	@EJB
	ProjetoFacade projetoFacade;
	
	@DataModel("projetoResultList")
	private List<Projeto> resultList;
	
	@Out(required=false, scope=ScopeType.CONVERSATION, value="projetoSelected")
	@DataModelSelection("projetoResultList")
	private Projeto selected;
	
	@In
	private FacesMessages facesMessages;
	
	@In(scope=ScopeType.SESSION)
	private Usuario usuario;
	
	private HashMap hmFilter;
	private boolean editable;
	private List<PrjProjeto> allPrjProjeto;
	private List<PrjProjeto> allPrjProjetoFromGroup;
	private List<PrjProjeto> beforeAllPrjProjetoFromGroup;
	
	public ProjetoActionBean(){
		this.hmFilter = new HashMap();
		this.editable = true;
	}
	
	@Begin(join=true)
	public String add() {
		this.selected = new Projeto();		
		this.editable = true;
		
		//setting the defaults values
		this.selected.setDataCriacao(new Date(System.currentTimeMillis()));
		this.selected.setUsuario(this.usuario);

		allPrjProjeto = null;
		allPrjProjetoFromGroup = null;
		
		return "cad-grpprojeto-edit";
	}


	@End
	public String delete() throws Exception {
		projetoFacade.delete(selected);
		facesMessages.addFromResourceBundle("default.edit.message.deleted");
		this.clearView();
		
		return "cad-grpprojeto-find";
	}

	@Destroy @Remove
	public void destroy() {
	}

	public String edit() {
		this.editable = true;
		allPrjProjeto = null;
		allPrjProjetoFromGroup = null;
		
		allPrjProjetoFromGroup = this.getAllPrjProjetoFromGroup();
		beforeAllPrjProjetoFromGroup = ListOrganizer.cloneList(allPrjProjetoFromGroup);
		
		return "cad-grpprojeto-edit";
	}

	@Begin(join=true)
	public void find() {
		this.resultList = this.projetoFacade.findByTituloAndDescricao((String)this.hmFilter.get("titulo"), (String)this.hmFilter.get("descricao"));		
	
		selected = null;
	}

	public HashMap getHmFilter() {		
		return this.hmFilter;
	}
	
	public void setHmFilter(HashMap hmFilter) {
		this.hmFilter = hmFilter;		
	}

	public boolean isEditable() {
		return this.editable;
	}
	
	public void setEditable(boolean editable) {
		this.editable = editable;	
	}

	public String save() throws Exception {
		if (projetoFacade.TemOutro(selected)) {
		    facesMessages.add(FacesMessage.SEVERITY_ERROR, "Já existe um grupo cadastrado com este nome");
		    return "";
		}
		Integer id = selected.getId();				
		projetoFacade.save(selected, this.beforeAllPrjProjetoFromGroup, this.allPrjProjetoFromGroup);
		
		if(id == null) {
			facesMessages.addFromResourceBundle("default.edit.message.inserted");
		} else {
			facesMessages.addFromResourceBundle("default.edit.message.edited");
		}
		this.clearView();
		((EntityManager) Component.getInstance("em")).flush();
		return "cad-grpprojeto-find";
	}
	
	@End
	public String cancel() {
		//(beforeRedirect=true)
		//this.reset();
		((EntityManager) Component.getInstance("em")).flush();		
		return "cad-grpprojeto-find";
	}

	
	private void clearView() {
		resultList = null;
		selected = null;
		hmFilter = new HashMap();
	}

	public void select() {	}

	public String view() {
		this.editable = false;
		allPrjProjeto = null;
		allPrjProjetoFromGroup = null;
		return "cad-grpprojeto-edit";
	}

	public List<PrjProjeto> getAllPrjProjeto() {
		if(this.allPrjProjeto == null)
			this.allPrjProjeto = projetoFacade.findAllPrjProjeto(this.selected);
		
		return allPrjProjeto;
	}

	public void setAllPrjProjeto(List<PrjProjeto> allPrjProjeto) {
		this.allPrjProjeto = allPrjProjeto;
	}
	
	public List<PrjProjeto> getAllPrjProjetoFromGroup() {
		if(this.allPrjProjetoFromGroup == null)
			this.allPrjProjetoFromGroup = projetoFacade.findAllPrjProjetoFromGroup(this.selected);
		
		return allPrjProjetoFromGroup;
	}
	
	
	public void setAllPrjProjetoFromGroup(List<PrjProjeto> allPrjProjetoFromGroup) {
		this.allPrjProjetoFromGroup = allPrjProjetoFromGroup;
	}
}
