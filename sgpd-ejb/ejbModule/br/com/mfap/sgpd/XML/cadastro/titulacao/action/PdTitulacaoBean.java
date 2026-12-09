package br.com.mfap.sgpd.XML.cadastro.titulacao.action;

import java.util.HashMap;
import java.util.List;

import br.com.mfap.sgpd.XML.cadastro.titulacao.facade.PdTitulacaoDAO;
import br.com.mfap.sgpd.XML.cadastro.titulacao.model.TitulacaoModel;
import br.com.mfap.sgpd.template.GenericAction;

public class PdTitulacaoBean implements GenericAction{
	private PdTitulacaoDAO facade;
	private List<TitulacaoModel> resultList;

	public List<TitulacaoModel> getResultList() {
		return resultList;
	}

	public void setResultList(List<TitulacaoModel> resultList) {
		this.resultList = resultList;
	}

	public PdTitulacaoDAO getFacade() {
		return facade;
	}

	public void setFacade(PdTitulacaoDAO facade) {
		this.facade = facade;
	}

	public PdTitulacaoBean() {
		facade = new PdTitulacaoDAO(new TitulacaoModel());
	}

	public String insert() {
		facade.insert();
		return "pd-titulacao-find";
	}

	public String cancel() {
		facade.clear();
		return "pd-titulacao-find";
	}

	public void destroy() {

	}

	public void find() {
		if(resultList!=null){
			resultList.clear();
		}
		facade.setSelected(new TitulacaoModel());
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
		return "pd-titulacao-find";
	}

	public void select() {

	}

	public void setEditable(boolean editable) {

	}

	public void setHmFilter(HashMap hmFilter) {

	}

	public String add() {
		facade.setSelected(new TitulacaoModel());
		return "pd-titulacao-add";
	}

	public String delete() throws Exception {
		facade.delete();
		resultList.clear();
		find();
		return "pd-titulacao-delete";
	}

	public String edit() {
		return "pd-titulacao-edit";
	}

	public String update() {
		facade.update();
		return "pd-titulacao-find";
	}

	public String view() {
		return null;
	}
}
