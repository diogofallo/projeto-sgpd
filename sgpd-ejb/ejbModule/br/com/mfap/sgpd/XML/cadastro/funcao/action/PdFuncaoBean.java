package br.com.mfap.sgpd.XML.cadastro.funcao.action;

import java.util.HashMap;
import java.util.List;

import br.com.mfap.sgpd.XML.cadastro.funcao.facade.PdFuncaoDAO;
import br.com.mfap.sgpd.XML.cadastro.funcao.model.FuncaoModel;
import br.com.mfap.sgpd.template.GenericAction;

public class PdFuncaoBean implements GenericAction{
	private PdFuncaoDAO facade;
	private List<FuncaoModel> resultList;

	public List<FuncaoModel> getResultList() {
		return resultList;
	}

	public void setResultList(List<FuncaoModel> resultList) {
		this.resultList = resultList;
	}

	public PdFuncaoDAO getFacade() {
		return facade;
	}

	public void setFacade(PdFuncaoDAO facade) {
		this.facade = facade;
	}

	public PdFuncaoBean() {
		facade = new PdFuncaoDAO(new FuncaoModel());
	}

	public String insert() {
		facade.insert();
		return "pd-funcao-find";
	}

	public String cancel() {
		facade.clear();
		return "pd-funcao-find";
	}

	public void destroy() {

	}

	public void find() {
		if(resultList!=null){
			resultList.clear();
		}
		facade.setSelected(new FuncaoModel());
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
		return "pd-funcao-find";
	}

	public void select() {

	}

	public void setEditable(boolean editable) {

	}

	public void setHmFilter(HashMap hmFilter) {

	}

	public String add() {
		facade.setSelected(new FuncaoModel());
		return "pd-funcao-add";
	}

	public String delete() throws Exception {
		facade.delete();
		resultList.clear();
		find();
		return "pd-funcao-delete";
	}

	public String edit() {
		return "pd-funcao-edit";
	}

	public String update() {
		facade.update();
		return "pd-funcao-find";
	}

	public String view() {
		return null;
	}
}
