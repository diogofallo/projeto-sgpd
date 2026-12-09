package br.com.mfap.sgpd.usuario.action;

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

import br.com.mfap.sgpd.idioma.model.Idioma;
import br.com.mfap.sgpd.usuario.facade.UsuarioFacade;
import br.com.mfap.sgpd.usuario.model.Usuario;
import br.com.mfap.sgpd.util.Crypto;

@Stateful
@Name("usuarioAction") @Scope(ScopeType.CONVERSATION)
public class UsuarioActionBean implements UsuarioAction {
	@EJB
	private UsuarioFacade facade;
	
	@In
	private FacesMessages facesMessages;
	
	@DataModel
	private List<Usuario> usuarioList;
	
	@Out(required=false, scope=ScopeType.CONVERSATION) @DataModelSelection("usuarioList")
	private Usuario usuarioSelected;
	
	private HashMap hmFilter;
	private boolean editable;
	
	private String oldPass;
	private String newPass;
	private String repeatPass;
	
	public UsuarioActionBean() { 
		hmFilter = new HashMap();
		editable = true;
	}
	
	public HashMap getHmFilter() { return hmFilter; }
	public void setHmFilter(HashMap hmFilter) { this.hmFilter = hmFilter; }
	
	public boolean isEditable() { return editable; }
	public void setEditable(boolean editable) { this.editable = editable; }
	
	public String getOldPass() { return oldPass; }
	public void setOldPass(String oldPass) { this.oldPass = oldPass; }

	public String getNewPass() { return newPass; }
	public void setNewPass(String newPass) { this.newPass = newPass; }

	public String getRepeatPass() { return repeatPass;}
	public void setRepeatPass(String repeatPass) { this.repeatPass = repeatPass; }

	@Begin(join=true)
	public void find() {
		String searchNome = (String) hmFilter.get("nome");
		String searchUsername = (String) hmFilter.get("username");
		
		usuarioList = facade.findByNomeAndUsername(searchNome, searchUsername);
		usuarioSelected = null;
	}
	
	public void select() { }
	
	public String view() {
		editable = false;
		return "adm-usuario-edit";
	}
	
	@Begin(join=true)
	public String add() {
		usuarioSelected = new Usuario();		
		Idioma idm = new Idioma();
		idm.setId(1);
		usuarioSelected.setIdioma(idm);
		editable = true;
		return "adm-usuario-edit";
	}
	
	public String edit() {
		editable = true;
		return "adm-usuario-edit";
	}
	
	@End
	public String delete() throws Exception {
		facade.delete(usuarioSelected);
		facesMessages.addFromResourceBundle("usuario.edit.message.deleted", usuarioSelected.getNome());
		clearView();
		
		return "adm-usuario";
	}
	
	public String cancel() {
		return "adm-usuario";
	}
	
	
	@End
	public String save() throws Exception {
		if(usuarioSelected.getId() == null) {
			facade.insert(usuarioSelected);
			facesMessages.addFromResourceBundle("usuario.edit.message.inserted", usuarioSelected.getNome());
		} else {
			facade.update(usuarioSelected);
			facesMessages.addFromResourceBundle("usuario.edit.message.edited", usuarioSelected.getNome());
		}
		
		clearView();
		return "adm-usuario";
	}

	public void clearView() {
		usuarioList = null;
		usuarioSelected = null;
		hmFilter = new HashMap();
	}
	
	@Destroy @Remove
	public void destroy() { }
	
	public String changePass() {
		return "adm-usuario-change_pass";
	}
	
	public String savePass() throws Exception {
		String p = Crypto.toMD5(oldPass);
		
		if(p.equals(usuarioSelected.getPassword())) {
			if(newPass.equals(repeatPass)) {
				usuarioSelected.setPassword(newPass);
				facade.update(usuarioSelected);
				
				facesMessages.addFromResourceBundle("profile.change_pass.success");
				return cancelPass();
			} else {
				facesMessages.addFromResourceBundle("profile.wrong_repeat");
			}
		} else {
			facesMessages.addFromResourceBundle("profile.wrong_pass");
		}
		
		
		return "";
	}
	
	public String cancelPass() {
		oldPass = "";
		newPass = "";
		repeatPass = "";
		
		return "adm-usuario-edit";
	}
}
