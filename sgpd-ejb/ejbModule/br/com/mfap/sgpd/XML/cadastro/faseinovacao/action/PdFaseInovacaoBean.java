package br.com.mfap.sgpd.XML.cadastro.faseinovacao.action;

import java.util.HashMap;
import java.util.List;

import br.com.mfap.sgpd.XML.cadastro.faseinovacao.facade.PdFaseInovacaoDAO;
import br.com.mfap.sgpd.XML.cadastro.faseinovacao.model.FaseInovacaoModel;
import br.com.mfap.sgpd.template.GenericAction;

public class PdFaseInovacaoBean implements GenericAction{

	private PdFaseInovacaoDAO facade;
	private List<FaseInovacaoModel> resultList;

	public List<FaseInovacaoModel> getResultList() {
		return resultList;
	}

	public void setResultList(List<FaseInovacaoModel> resultList) {
		this.resultList = resultList;
	}

	public PdFaseInovacaoDAO getFacade() {
		return facade;
	}

	public void setFacade(PdFaseInovacaoDAO facade) {
		this.facade = facade;
	}

	public PdFaseInovacaoBean(){
		facade = new PdFaseInovacaoDAO(new FaseInovacaoModel());
	}

	public void select() {

	}

	public String insert() {
		facade.insert();
		return "pd-faseinovacao-cadastro-find";
	}

	public String add() {
		facade.setSelected(new FaseInovacaoModel());
		return "pd-faseinovacao-cadastro-add";
	}

	public String cancel() {
		facade.clear();
		return "pd-faseinovacao-cadastro-find";
	}

	public String delete() throws Exception {
		facade.delete();
		resultList.clear();
		find();
		return "pd-faseinovacao-cadastro-delete";
	}

	public void destroy() {

	}

	public String edit() {
		return "pd-faseinovacao-cadastro-edit";
	}

	public String update() {
		facade.update();
		return "pd-faseinovacao-cadastro-find";
	}

	public void find() {
		if(resultList!=null){
			resultList.clear();
		}
		facade.setSelected(new FaseInovacaoModel());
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
		return "pd-faseinovacao-cadastro-find";
	}

	public void setEditable(boolean editable) {

	}

	public void setHmFilter(HashMap hmFilter) {
	}

	public String view() {
		return null;
	}

}
