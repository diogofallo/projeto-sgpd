package br.com.mfap.sgpd.prj.core.ativo.action;

import java.util.HashMap;

import javax.ejb.Local;

@Local
public interface PrjProjetoAtivoAction {
	HashMap getHmFilter();
	void setHmFilter(HashMap hmFilter);
	
	void find();
	void select();
	String active();
	void remove() throws Exception;
	String menuPage();
	
	String editName() throws Exception;
	String cancelEditName() throws Exception;
	String saveEditName() throws Exception;
	
	void destroy();
}
