package br.com.mfap.sgpd.noticia.action;

import java.util.HashMap;
import java.util.List;

import javax.ejb.Local;
import javax.faces.event.ActionEvent;

import br.com.mfap.sgpd.noticia.model.Noticia;

@Local
public interface NoticiaAction {
	public List<Noticia> getNoticiasValidas();
	
	public HashMap getHmFilter();
	public void setHmFilter(HashMap hmFilter);
	
	public boolean isEditable();
	public void setEditable(boolean editable);
	
	public void find();
	public void select();
	public String view();
	public String add();
	public String edit();
	public String delete() throws Exception;
	public String cancel();
	public String save() throws Exception;
	
	void actionRemoveFile(ActionEvent evt);
	
	void destroy();
}
