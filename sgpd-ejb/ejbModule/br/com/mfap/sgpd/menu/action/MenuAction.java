package br.com.mfap.sgpd.menu.action;

import java.util.List;

import javax.ejb.Local;
import javax.faces.event.ActionEvent;

import br.com.mfap.sgpd.grupopermissao.model.GrupoPermissao;
import br.com.mfap.sgpd.menu.model.Menu;

@Local
public interface MenuAction {
	public List<Menu> getAll();
	public void getCompleteMenu();
	
	Menu getParentSelected();
	public GrupoPermissao getPermissao();
	
	public void actionSelectMenu(ActionEvent e);
	public void actionDeselectMenu();
	
	String selectMenu();
	
	public String navigate();
	
	public void destroy();
}
