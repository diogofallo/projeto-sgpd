package br.com.mfap.sgpd.XML.gestao.cadastro.tipoatividade.action;

import java.util.HashMap;
import java.util.List;

import javax.faces.model.SelectItem;

import br.com.mfap.sgpd.XML.gestao.cadastro.tipoatividade.facade.GestaoTipoAtividadeDAO;
import br.com.mfap.sgpd.XML.gestao.cadastro.tipoatividade.model.TipoAtividadeModel;

public class GestaoTipoAtividadeBean {

	private GestaoTipoAtividadeDAO facade;
	private List<SelectItem> resultListTemas;
	private List<TipoAtividadeModel> resultList;

	public List<SelectItem> getResultListAtividades() {
		return resultListTemas;
	}

	public void setResultListAtividades(List<SelectItem> resultListAtividades) {
		this.resultListTemas = resultListAtividades;
	}

	public List<TipoAtividadeModel> getResultList() {
		return resultList;
	}

	public void setResultList(List<TipoAtividadeModel> resultList) {
		this.resultList = resultList;
	}
	
	public GestaoTipoAtividadeDAO getFacade() {
		return facade;
	}

	public void setFacade(GestaoTipoAtividadeDAO facade) {
		this.facade = facade;
	}

	public GestaoTipoAtividadeBean() {
		facade = new GestaoTipoAtividadeDAO(new TipoAtividadeModel());
		
		findTemas();
	}

	public String insert() {
		facade.insert();
		return "gestao-atividade-find";
	}
	
	public String listarTemas() {

		return "";
	}

	public String listar() {
	
		return "";
	}

	public String add() {
		facade.setSelected(new TipoAtividadeModel());
		return "gestao-atividade-add";
	}

	public String cancel() {
		facade.clear();
		return "gestao-atividade-find";
	}

	public String delete() throws Exception {
		facade.delete();
		resultList.clear();
		find();
		return "gestao-atividade-delete";
	}

	public void destroy() {
		
	}

	public String edit() {
		return "gestao-atividade-edit";
	}

	public void find() {
		if(resultList!=null){
			resultList.clear();
		}
		facade.setSelected(new TipoAtividadeModel());
		resultList = facade.listar();
	}
	
	public void findTemas(){
		//resultListTemas=facade.listarTemas();
		resultListTemas = facade.temaList();
	}

	public HashMap getHmFilter() {

		return null;
	}

	public boolean isEditable() {
		return false;
	}

	public String save() throws Exception {
		facade.insert();
		facade.clear();
		resultList.clear();
		find();
		return "gestao-atividade-find";
	}

	public void select() {
		
	}

	public void setEditable(boolean editable) {
		
	}

	public void setHmFilter(HashMap hmFilter) {
		
	}

	public String view() {
		return null;
	}
	
	public String update() {
		facade.update();
		return "gestao-atividade-find";
	}
}
