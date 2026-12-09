package br.com.mfap.sgpd.XML.cadastro.tipoproduto.action;

import java.util.HashMap;
import java.util.List;

import br.com.mfap.sgpd.XML.cadastro.tipoproduto.facade.PdTipoProdutoDAO;
import br.com.mfap.sgpd.XML.cadastro.tipoproduto.model.TipoProdutoModel;
import br.com.mfap.sgpd.template.GenericAction;

public class PdTipoProdutoBean implements GenericAction{
	private PdTipoProdutoDAO facade;
	private List<TipoProdutoModel> resultList;

	public List<TipoProdutoModel> getResultList() {
		return resultList;
	}

	public void setResultList(List<TipoProdutoModel> resultList) {
		this.resultList = resultList;
	}

	public PdTipoProdutoDAO getFacade() {
		return facade;
	}

	public void setFacade(PdTipoProdutoDAO facade) {
		this.facade = facade;
	}

	public PdTipoProdutoBean() {
		facade = new PdTipoProdutoDAO(new TipoProdutoModel());
	}

	public String insert() {
		facade.insert();
		return "pd-tipoproduto-find";
	}

	public String cancel() {
		facade.clear();
		return "pd-tipoproduto-find";
	}

	public void destroy() {

	}

	public void find() {
		if(resultList!=null){
			resultList.clear();
		}
		facade.setSelected(new TipoProdutoModel());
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
		return "pd-tipoproduto-find";
	}

	public void select() {

	}

	public void setEditable(boolean editable) {

	}

	public void setHmFilter(HashMap hmFilter) {

	}

	public String add() {
		facade.setSelected(new TipoProdutoModel());
		return "pd-tipoproduto-add";
	}

	public String delete() throws Exception {
		facade.delete();
		resultList.clear();
		find();
		return "pd-tipoproduto-delete";
	}

	public String edit() {
		return "pd-tipoproduto-edit";
	}

	public String update() {
		facade.update();
		return "pd-tipoproduto-find";
	}

	public String view() {
		return null;
	}
}
