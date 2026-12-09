package br.com.mfap.sgpd.usuario.action;

import java.util.HashMap;

import javax.ejb.Local;

@Local
public interface UsuarioAction {
	public HashMap getHmFilter();
	public void setHmFilter(HashMap hmFilter);
	
	public boolean isEditable();
	public void setEditable(boolean editable);
	
	String getOldPass();
	void setOldPass(String oldPass);

	String getNewPass();
	void setNewPass(String newPass);

	String getRepeatPass();
	void setRepeatPass(String repeatPass);
	
	public void find();
	public void select();
	public String view();
	public String add();
	public String edit();
	public String delete() throws Exception;
	public String cancel();
	public String save() throws Exception;
	
	String changePass();
	String savePass() throws Exception;
	String cancelPass();
	
	void destroy();
}
