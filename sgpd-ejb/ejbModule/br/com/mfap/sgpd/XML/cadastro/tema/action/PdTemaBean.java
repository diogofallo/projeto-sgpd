package br.com.mfap.sgpd.XML.cadastro.tema.action;

import java.util.HashMap;
import java.util.List;

import br.com.mfap.sgpd.XML.cadastro.tema.facade.PdTemaDAO;
import br.com.mfap.sgpd.XML.cadastro.tema.model.TemaModel;
import br.com.mfap.sgpd.template.GenericAction;

public class PdTemaBean implements GenericAction {
	private PdTemaDAO facade;
	private List<TemaModel> resultList;

	public List<TemaModel> getResultList() {
		return resultList;
	}

	public void setResultList(List<TemaModel> resultList) {
		this.resultList = resultList;
	}

	public PdTemaDAO getFacade() {
		return facade;
	}

	public void setFacade(PdTemaDAO facade) {
		this.facade = facade;
	}

	public PdTemaBean() {
		facade = new PdTemaDAO(new TemaModel());
	}

	public String insert() {
		facade.insert();
		return "pd-tema-cadastro-find";
	}

	public String cancel() {
		facade.clear();
		return "pd-tema-cadastro-find";
	}

	public void destroy() {

	}

	public void find() {
		if(resultList!=null){
			resultList.clear();
		}
		facade.setSelected(new TemaModel());
		resultList = facade.listar();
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
		return "pd-tema-cadastro-find";
	}

	public void select() {

	}

	public void setEditable(boolean editable) {

	}

	public void setHmFilter(HashMap hmFilter) {

	}

	public String add() {
		facade.setSelected(new TemaModel());
		return "pd-tema-cadastro-add";
	}

	public String delete() throws Exception {
		facade.delete();
		resultList.clear();
		find();
		return "pd-tema-cadastro-delete";
	}

	public String edit() {
		return "pd-tema-cadastro-edit";
	}

	public String update() {
		facade.update();
		return "pd-tema-cadastro-find";
	}

	public String view() {
		return null;
	}
}
