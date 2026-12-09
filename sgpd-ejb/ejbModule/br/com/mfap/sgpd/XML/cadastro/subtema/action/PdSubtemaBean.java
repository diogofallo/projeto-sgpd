package br.com.mfap.sgpd.XML.cadastro.subtema.action;

import java.util.HashMap;
import java.util.List;

import javax.faces.model.SelectItem;

import br.com.mfap.sgpd.XML.cadastro.subtema.facade.PdSubtemaDAO;
import br.com.mfap.sgpd.XML.cadastro.subtema.model.SubtemaModel;
import br.com.mfap.sgpd.template.*;

public class PdSubtemaBean implements GenericAction{
	private PdSubtemaDAO facade;
	private List<SelectItem> resultListTemas;
	private List<SubtemaModel> resultList;

	public List<SelectItem> getResultListTemas() {
		return resultListTemas;
	}

	public void setResultListTemas(List<SelectItem> resultListTemas) {
		this.resultListTemas = resultListTemas;
	}

	public List<SubtemaModel> getResultList() {
		return resultList;
	}

	public void setResultList(List<SubtemaModel> resultList) {
		this.resultList = resultList;
	}
	
	public PdSubtemaDAO getFacade() {
		return facade;
	}

	public void setFacade(PdSubtemaDAO facade) {
		this.facade = facade;
	}

	public PdSubtemaBean() {
		facade = new PdSubtemaDAO(new SubtemaModel());
		
		findTemas();
	}

	public String insert() {
		facade.insert();
		return "pd-subtema-cadastro-find";
	}
	
	public String listarTemas() {

		return "";
	}

	public String listar() {
	
		return "";
	}

	public String add() {
		facade.setSelected(new SubtemaModel());
		return "pd-subtema-cadastro-add";
	}

	public String cancel() {
		facade.clear();
		return "pd-subtema-cadastro-find";
	}

	public String delete() throws Exception {
		facade.delete();
		resultList.clear();
		find();
		return "pd-subtema-cadastro-delete";
	}

	public void destroy() {
		
	}

	public String edit() {
		return "pd-subtema-cadastro-edit";
	}

	public void find() {
		if(resultList!=null){
			resultList.clear();
		}
		facade.setSelected(new SubtemaModel());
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
		return "pd-subtema-cadastro-find";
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
		return "pd-subtema-cadastro-find";
	}
	}
