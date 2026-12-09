package br.com.mfap.sgpd.profile.action;

import javax.ejb.Local;

@Local
public interface Profile {
	public String getOldPass();
	public void setOldPass(String oldPass);

	public String getNewPass();
	public void setNewPass(String newPass);

	public String getRepeatPass();
	public void setRepeatPass(String repeatPass);
	
	public String save() throws Exception;
	public String cancel();
	public String changePass();
	
	public String savePass() throws Exception;
	public String cancelPass();
}
