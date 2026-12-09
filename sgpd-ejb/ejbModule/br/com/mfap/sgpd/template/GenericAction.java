package br.com.mfap.sgpd.template;

import java.util.HashMap;

public interface GenericAction {
	HashMap getHmFilter();
	void setHmFilter(HashMap hmFilter);
	
	boolean isEditable();
	void setEditable(boolean editable);
	
	void find();
	public void select();
	
	public String view();
	public String add();
	public String edit();
	
	public String delete() throws Exception;
	public String cancel();
	public String save() throws Exception;
	
	void destroy();
}
