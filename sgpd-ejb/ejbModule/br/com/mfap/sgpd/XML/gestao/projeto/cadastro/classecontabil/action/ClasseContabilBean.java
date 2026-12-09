package br.com.mfap.sgpd.XML.gestao.projeto.cadastro.classecontabil.action;

import java.util.HashMap;
import java.util.List;

import br.com.mfap.sgpd.XML.gestao.projeto.cadastro.classecontabil.facade.ClasseContabilDAO;
import br.com.mfap.sgpd.XML.gestao.projeto.cadastro.classecontabil.model.ClasseContabilModel;
import br.com.mfap.sgpd.template.GenericAction;

public class ClasseContabilBean implements GenericAction{
	private ClasseContabilDAO facade;
	private List<ClasseContabilModel> resultList;

	public List<ClasseContabilModel> getResultList() {
		return resultList;
	}

	public void setResultList(List<ClasseContabilModel> resultList) {
		this.resultList = resultList;
	}

	public ClasseContabilDAO getFacade() {
		return facade;
	}

	public void setFacade(ClasseContabilDAO facade) {
		this.facade = facade;
	}

	public ClasseContabilBean() {
		facade = new ClasseContabilDAO(new ClasseContabilModel());
	}

	public String insert() {
		facade.insert();
		return "gestao-categoriacontabil-find";
	}

	public String cancel() {
		facade.clear();
		return "gestao-categoriacontabil-find";
	}

	public void destroy() {

	}

	public void find() {
		if(resultList!=null){
			resultList.clear();
		}
		facade.setSelected(new ClasseContabilModel());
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
		return "gestao-categoriacontabil-find";
	}

	public void select() {

	}

	public void setEditable(boolean editable) {

	}

	public void setHmFilter(HashMap hmFilter) {

	}

	public String add() {
		facade.setSelected(new ClasseContabilModel());
		return "gestao-categoriacontabil-add";
	}

	public String delete() throws Exception {
		facade.delete();
		resultList.clear();
		find();
		return "gestao-categoriacontabil-delete";
	}

	public String edit() {
		return "gestao-categoriacontabil-edit";
	}

	public String update() {
		facade.update();
		return "gestao-categoriacontabil-find";
	}

	public String view() {
		return null;
	}
}
