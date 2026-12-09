package br.com.mfap.sgpd.cadastro.materialapoio.action;

import java.util.Date;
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

import br.com.mfap.sgpd.cadastro.materialapoio.facade.MaterialApoioFacade;
import br.com.mfap.sgpd.cadastro.materialapoio.model.MaterialApoio;
import br.com.mfap.sgpd.usuario.model.Usuario;

@Stateful @Name("materialApoio") @Scope(ScopeType.CONVERSATION)
public class MaterialApoioActionBean implements MaterialApoioAction {
	@EJB
	private MaterialApoioFacade facade;
	
	@In
	private FacesMessages facesMessages;
	
	@In(required=false, scope=ScopeType.SESSION)
	private Usuario usuario;
	
	@DataModel(value="materialApoioResultList")
	private List<MaterialApoio> resultList;
	
	@Out(required=false, scope=ScopeType.CONVERSATION, value="materialApoioSelected") @DataModelSelection("materialApoioResultList")
	private MaterialApoio selected;
	
	private HashMap hmFilter;
	private boolean editable;
	
	public MaterialApoioActionBean() { 
		hmFilter = new HashMap();
		editable = true;
	}
	
	public HashMap getHmFilter() { return hmFilter; }
	public void setHmFilter(HashMap hmFilter) { this.hmFilter = hmFilter; }
	
	public boolean isEditable() { return editable; }
	public void setEditable(boolean editable) { this.editable = editable; }
	
	@Begin(join=true)
	public void find() {
		String searchDescricao = (String) hmFilter.get("descricao");
		
		resultList = facade.findByDescricao(searchDescricao);
		selected = null;
	}
	
	public void select() { }
	
	public String view() {
		editable = false;
		return "cad-materialapoio-edit";
	}
	
	@Begin(join=true)
	public String add() {
		selected = new MaterialApoio();
		
		selected.setUsuario(usuario);
		selected.setData(new Date(System.currentTimeMillis()));
		
		editable = true;
		return "cad-materialapoio-edit";
	}
	
	public String edit() {
		editable = true;
		return "cad-materialapoio-edit";
	}
	
	@End
	public String delete() throws Exception {
		facade.delete(selected);
		facesMessages.addFromResourceBundle("default.edit.message.deleted");
		clearView();
		
		return "cad-materialapoio-find";
	}
	
	public String cancel() {
		return "cad-materialapoio-find";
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
		return "cad-materialapoio-find";
	}

	private void clearView() {
		resultList = null;
		selected = null;
		hmFilter = new HashMap();
	}

	@Destroy @Remove
	public void destroy() { }
}
