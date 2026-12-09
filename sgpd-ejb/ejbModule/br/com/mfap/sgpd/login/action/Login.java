package br.com.mfap.sgpd.login.action;

import java.util.Locale;

import javax.ejb.Local;

@Local
public interface Login {
	public String login();
	public void logout();
	
	public String getUser();
	public void setUser(String user);

	public String getPass();
	public void setPass(String pass);
	
	public boolean isLoggedIn();
	
	public void destroy();
	
	public Locale getLoggedLocale();
}
