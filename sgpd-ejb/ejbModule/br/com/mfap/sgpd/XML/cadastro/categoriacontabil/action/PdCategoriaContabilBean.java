package br.com.mfap.sgpd.XML.cadastro.categoriacontabil.action;

import java.util.HashMap;
import java.util.List;

import br.com.mfap.sgpd.XML.cadastro.categoriacontabil.facade.PdCategoriaContabilDAO;
import br.com.mfap.sgpd.XML.cadastro.categoriacontabil.model.CategoriaContabilModel;

public class PdCategoriaContabilBean {
	private PdCategoriaContabilDAO facade;
	private List<CategoriaContabilModel> resultList;

	public List<CategoriaContabilModel> getResultList() {
		return resultList;
	}

	public void setResultList(List<CategoriaContabilModel> resultList) {
		this.resultList = resultList;
	}

	public PdCategoriaContabilDAO getFacade() {
		return facade;
	}

	public void setFacade(PdCategoriaContabilDAO facade) {
		this.facade = facade;
	}

	public PdCategoriaContabilBean() {
		facade = new PdCategoriaContabilDAO(new CategoriaContabilModel());
	}

	public String insert() {
		facade.insert();
		return "pd-categoriacontabil-find";
	}

	public String cancel() {
		facade.clear();
		return "pd-categoriacontabil-find";
	}

	public void destroy() {

	}

	public void find() {
		if(resultList!=null){
			resultList.clear();
		}
		facade.setSelected(new CategoriaContabilModel());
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
		return "pd-categoriacontabil-find";
	}

	public void select() {

	}

	public void setEditable(boolean editable) {

	}

	public void setHmFilter(HashMap hmFilter) {

	}

	public String add() {
		facade.setSelected(new CategoriaContabilModel());
		return "pd-categoriacontabil-add";
	}

	public String delete() throws Exception {
		facade.delete();
		resultList.clear();
		find();
		return "pd-categoriacontabil-delete";
	}

	public String edit() {
		return "pd-categoriacontabil-edit";
	}

	public String update() {
		facade.update();
		return "pd-categoriacontabil-find";
	}

	public String view() {
		return null;
	}
}
