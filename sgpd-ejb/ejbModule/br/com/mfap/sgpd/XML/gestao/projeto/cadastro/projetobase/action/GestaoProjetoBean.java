package br.com.mfap.sgpd.XML.gestao.projeto.cadastro.projetobase.action;

import java.util.HashMap;
import java.util.List;

import javax.faces.event.PhaseEvent;
import javax.faces.model.SelectItem;

import org.jboss.seam.Component;

import br.com.mfap.sgpd.XML.gestao.projeto.cadastro.projetobase.facade.GestaoProjetoDAO;
import br.com.mfap.sgpd.XML.gestao.projeto.cadastro.projetobase.model.GestaoProjetoModel;
import br.com.mfap.sgpd.menu.model.Menu;
import br.com.mfap.sgpd.prj.core.ativo.action.PrjProjetoAtivoActionBean;
import br.com.mfap.sgpd.prj.projeto.model.PrjProjeto;
import br.com.mfap.sgpd.template.GenericAction;

public class GestaoProjetoBean implements GenericAction {
	private GestaoProjetoDAO facade;
	private List<GestaoProjetoModel> resultList;
	private List<SelectItem> resultListPessoas;
	private boolean btnAtivo;
	private boolean btnExclui;
	private boolean btnEditar;
	private Menu menu;
	private GestaoProjetoModel gestaoAtivo;
	private boolean edit;
	private boolean boolNovo;

	public boolean isBoolNovo() {
		return boolNovo;
	}

	public void setBoolNovo(boolean boolNovo) {
		this.boolNovo = boolNovo;
	}

	public GestaoProjetoModel getGestaoAtivo() {
		return gestaoAtivo;
	}

	public void setGestaoAtivo(GestaoProjetoModel gestaoAtivo) {
		this.gestaoAtivo = gestaoAtivo;
	}

	public boolean isBtnAtivo() {
		return btnAtivo;
	}

	public void setBtnAtivo(boolean btnAtivo) {
		this.btnAtivo = btnAtivo;
	}

	public boolean isBtnExclui() {
		return btnExclui;
	}

	public void setBtnExclui(boolean btnExclui) {
		this.btnExclui = btnExclui;
	}

	public boolean isBtnEditar() {
		return btnEditar;
	}

	public void setBtnEditar(boolean btnEditar) {
		this.btnEditar = btnEditar;
	}

	public List<GestaoProjetoModel> getResultList() {
		return resultList;
	}

	public void setResultList(List<GestaoProjetoModel> resultList) {
		this.resultList = resultList;
	}

	public GestaoProjetoDAO getFacade() {
		return facade;
	}

	public void setFacade(GestaoProjetoDAO facade) {
		this.facade = facade;
	}

	public Menu getMenu() {
		return menu;
	}

	public void setMenu(Menu menu) {
		this.menu = menu;
	}

	public GestaoProjetoBean() {
		menu = (Menu) Component.getInstance("menu");
		facade = new GestaoProjetoDAO(new GestaoProjetoModel());
		resultListPessoas = facade.pessoaList();
	}
	
	public void setIdProjeto(int id){
		gestaoAtivo.setId(id);
	}

	public String active() {
		PrjProjeto prj = (PrjProjeto)Component.getInstance("prj.ativo");
		if(prj!=null){
			prj.setId(0);
		}
		gestaoAtivo = facade.getSelected();
		return menu.getAction();
	}

	public String defineAtivo() {
		return null;
	}

	public String insert() {

		facade.insert();

		return "projeto-gestao-find";
	}

	public String cancel() {
		facade.clear();
		boolNovo=false;
		return "projeto-gestao-find";
	}

	public void find() {
		if (resultList != null) {
			resultList.clear();
		}
		facade.setSelected(new GestaoProjetoModel());
		resultList = facade.listar();
	}

	public HashMap getHmFilter() {
		return null;
	}

	public boolean isEditable() {
		return false;
	}

	public String menuPage() {
		return "projeto-gestao-find";
	}

	public void inicializa(PhaseEvent event) {
		if (event.getPhaseId() == javax.faces.event.PhaseId.RENDER_RESPONSE) {
			if (!event.getFacesContext().getRenderKit()
					.getResponseStateManager().isPostback(
							event.getFacesContext())) {
				resultListPessoas = facade.pessoaList();
			}
		}
	}

	public String save() throws Exception {
		if (edit) {
			if (facade.verificaDuracao() && facade.verificaIgual()) {
				facade.update();
				facade.clear();
				resultList.clear();
				find();
				return "projeto-gestao-find";
			} else {
				return "";
			}
		} else {
			if (facade.verificaDuracao() && facade.verificaIgual()) {
				facade.insert();
				facade.clear();
				resultList.clear();
				find();
				return "projeto-gestao-find";
			} else {
				return "";
			}
		}
	}

	public void select() {

	}

	public void setEditable(boolean editable) {

	}

	public void setHmFilter(HashMap hmFilter) {

	}

	public String add() {
		boolNovo = true;
		edit = false;
		facade.setSelected(new GestaoProjetoModel());
		facade.setProjetoNovo(false);
		return "gestao-projeto-add";
	}

	public String delete() throws Exception {
		facade.delete();
		resultList.clear();
		find();
		return "projeto-gestao-delete";
	}

	public String edit() {
		edit = true;
		return "gestao-projeto-add";
	}

	public String update() {
		facade.update();
		facade.clear();
		resultList.clear();
		find();
		return "projeto-gestao-find";
	}

	public String view() {
		return null;
	}

	public List<SelectItem> getResultListPessoas() {
		return resultListPessoas;
	}

	public void setResultListPessoas(List<SelectItem> resultListPessoas) {
		this.resultListPessoas = resultListPessoas;
	}

	public void destroy() {
		// TODO Auto-generated method stub

	}

	public String novo() {
		boolNovo = true;
		edit = false;
		facade.setSelected(new GestaoProjetoModel());
		facade.setProjetoNovo(false);
		return menu.getAction();
	}

}
