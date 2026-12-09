package br.com.mfap.sgpd.grupo.action;

import java.util.HashMap;
import java.util.List;
import java.util.Set;
import javax.ejb.Local;

import br.com.mfap.sgpd.grupopermissao.model.GrupoPermissao;
import br.com.mfap.sgpd.menu.model.Menu;
import br.com.mfap.sgpd.grupo.model.Grupo;

@Local
public interface GrupoAction {
	public HashMap getHmFilter();
	public void setHmFilter(HashMap hmFilter);
	
	public boolean isEditable();
	public void setEditable(boolean editable);
	
	public List<Grupo> getAll();

	public List<GrupoPermissao> getPermissoes();
	public void setPermissoes(List<GrupoPermissao> permissoes);
	
	/**** NOVO - INICIO ****/
	public boolean getPermissoesEditando();
	public void setPermissoesEditando(boolean lPermissoes);

	public List<Menu> getListaDisponiveis();
	public void setListaDisponiveis(List<Menu> listaDisponiveis);

	public Set<Menu> getListaSelecionados();
	public void setListaSelecionados(Set<Menu> listaDisponiveis);
	/**** NOVO - FIM ****/

	public void find();
	public void select();
	public String view();
	public String add();
	public String edit();
	public String delete() throws Exception;
	public String cancel();
	public String save() throws Exception;
	
	void destroy();
}
