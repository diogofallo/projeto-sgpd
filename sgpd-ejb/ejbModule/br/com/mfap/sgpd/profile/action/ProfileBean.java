package br.com.mfap.sgpd.profile.action;

import javax.ejb.EJB;
import javax.ejb.Stateless;

import org.jboss.seam.ScopeType;
import org.jboss.seam.annotations.In;
import org.jboss.seam.annotations.Name;
import org.jboss.seam.annotations.Out;
import org.jboss.seam.core.FacesMessages;

import br.com.mfap.sgpd.usuario.facade.UsuarioFacade;
import br.com.mfap.sgpd.usuario.model.Usuario;
import br.com.mfap.sgpd.util.Crypto;

@Stateless @Name("profile")
public class ProfileBean implements Profile {
	@EJB
	private UsuarioFacade facade;
	
	@In(required=false, scope=ScopeType.SESSION) @Out(required=false, scope=ScopeType.SESSION)
	private Usuario usuario;
	
	@In
	private FacesMessages facesMessages;
	
	private String oldPass;
	private String newPass;
	private String repeatPass;
	
	public String getOldPass() { return oldPass; }
	public void setOldPass(String oldPass) { this.oldPass = oldPass; }

	public String getNewPass() { return newPass; }
	public void setNewPass(String newPass) { this.newPass = newPass; }

	public String getRepeatPass() { return repeatPass;}
	public void setRepeatPass(String repeatPass) { this.repeatPass = repeatPass; }

	public String save() throws Exception {
		facade.update(usuario);
		facesMessages.addFromResourceBundle("usuario.edit.message.edited", usuario.getNome());
		
		return "home";
	}

	public String changePass() {
		return "profile-change_pass";
	}
	
	public String cancel() {
		return "home";
	}
	
	public String savePass() throws Exception {
		String p = Crypto.toMD5(oldPass);
		
		if(p.equals(usuario.getPassword())) {
			if(newPass.equals(repeatPass)) {
				usuario.setPassword(newPass);
				facade.update(usuario);
				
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
		
		return "profile";
	}
}
