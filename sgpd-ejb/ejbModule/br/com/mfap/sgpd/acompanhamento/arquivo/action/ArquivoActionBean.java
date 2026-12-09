package br.com.mfap.sgpd.acompanhamento.arquivo.action;

import java.util.Date;
import java.util.HashMap;
import java.util.List;

import javax.ejb.EJB;
import javax.ejb.Remove;
import javax.ejb.Stateful;
import javax.faces.event.ActionEvent;

import org.jboss.seam.ScopeType;
import org.jboss.seam.annotations.Begin;
import org.jboss.seam.annotations.Destroy;
import org.jboss.seam.annotations.In;
import org.jboss.seam.annotations.Name;
import org.jboss.seam.annotations.Out;
import org.jboss.seam.annotations.Scope;
import org.jboss.seam.annotations.datamodel.DataModel;
import org.jboss.seam.annotations.datamodel.DataModelSelection;
import org.jboss.seam.core.FacesMessages;

import br.com.mfap.sgpd.acompanhamento.arquivo.facade.ArquivoFacade;
import br.com.mfap.sgpd.acompanhamento.arquivo.model.Arquivo;
import br.com.mfap.sgpd.util.Utilits;

@Stateful @Name("arquivo") @Scope(ScopeType.CONVERSATION)
public class ArquivoActionBean implements ArquivoAction {
	@EJB
	private ArquivoFacade facade;
	
	private String origem;
	private Integer idOrigem;
	private String viewId;
	
	private boolean editable;
	
	@DataModel("arquivoResultList")
	private List<Arquivo> resultList;
	
	@Out(required=false, scope=ScopeType.CONVERSATION, value="arquivoSelected") @DataModelSelection("arquivoResultList")
	private Arquivo selected;
	
	@In
	private FacesMessages facesMessages;
	
	public ArquivoActionBean() { }
	
	public HashMap getHmFilter() { return null; }
	public void setHmFilter(HashMap hmFilter) { }
	public void find() { }
	
	private void refreshResultList() {
		resultList = facade.findByOrigem(origem, idOrigem);
		selected = null;
	}
	
	@Begin(join=true)
	public void actionSelect(ActionEvent evt) {
		origem = (String) Utilits.findParamByName(evt.getComponent(), "p_origem");
		idOrigem = Integer.parseInt(Utilits.findParamByName(evt.getComponent(), "p_id_origem").toString());
		viewId = (String) Utilits.findParamByName(evt.getComponent(), "p_view_id");
		
		this.refreshResultList();
	}
	
	public boolean isEditable() {
		return editable;
	}
	
	public void setEditable(boolean editable) {
		this.editable = editable;
	}
	
	public String back() {
		return viewId;
	}
	
	public void select() { }
	
	public String view() {
		editable = false;
		return "acomp-arquivos-edit";
	}
	
	public String add() {
		selected = new Arquivo();
		selected.setIdOrigem(idOrigem);
		selected.setOrigem(origem);
		selected.setData(new Date(System.currentTimeMillis()));
		
		editable = true;
		return "acomp-arquivos-edit";
	}
	
	public String edit() {
		editable = true;
		return "acomp-arquivos-edit";
	}
	
	public String delete() throws Exception {
		facade.delete(selected);
		facesMessages.addFromResourceBundle("default.edit.message.deleted");
		refreshResultList();
		
		return "acomp-arquivos-find";
	}
	
	public String cancel() {
		refreshResultList();
		return "acomp-arquivos-find";
	}
	
	public String save() throws Exception {
		if(selected.getId() == null) {
			facade.insert(selected);
			facesMessages.addFromResourceBundle("default.edit.message.inserted");
		} else {
			facade.update(selected);
			facesMessages.addFromResourceBundle("default.edit.message.edited");
		}
		
		refreshResultList();
		return "acomp-arquivos-find";
	}


	@Remove @Destroy
	public void destroy() { }
}
