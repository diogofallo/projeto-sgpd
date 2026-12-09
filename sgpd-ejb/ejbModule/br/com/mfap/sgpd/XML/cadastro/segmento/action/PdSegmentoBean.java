package br.com.mfap.sgpd.XML.cadastro.segmento.action;

import java.util.HashMap;
import java.util.List;

import br.com.mfap.sgpd.XML.cadastro.segmento.facade.PdSegmentoDAO;
import br.com.mfap.sgpd.XML.cadastro.segmento.model.SegmentoModel;
import br.com.mfap.sgpd.template.GenericAction;

public class PdSegmentoBean implements GenericAction {
	private PdSegmentoDAO segmento;
	private List<SegmentoModel> lstSegmentoModel;

	public PdSegmentoDAO getSegmento() {
		return segmento;
	}

	public void setSegmento(PdSegmentoDAO segmento) {
		this.segmento = segmento;
	}

	public List<SegmentoModel> getLstSegmentoModel() {
		return lstSegmentoModel;
	}

	public void setLstSegmentoModel(List<SegmentoModel> lstSegmentoModel) {
		this.lstSegmentoModel = lstSegmentoModel;
	}

	public PdSegmentoBean() {
		segmento = new PdSegmentoDAO(new SegmentoModel());
	}

	public void select() {

	}

	public String insert() {
		segmento.insert();
		return "pd-segmento-cadastro-find";
	}

	public String add() {
		segmento.setSelected(new SegmentoModel());
		return "pd-segmento-cadastro-add";
	}

	public String cancel() {
		segmento.clear();
		return "pd-segmento-cadastro-find";
	}

	public String delete() throws Exception {
		segmento.delete();
		lstSegmentoModel.clear();
		find();
		return "pd-segmento-cadastro-delete";
	}

	public void destroy() {

	}

	public String edit() {
		return "pd-segmento-cadastro-edit";
	}

	public String update() {
		segmento.update();
		return "pd-segmento-cadastro-find";
	}

	public void find() {
		if(lstSegmentoModel!=null){
			lstSegmentoModel.clear();
		}
		segmento.setSelected(new SegmentoModel());
		lstSegmentoModel = segmento.listar();
	}

	public HashMap getHmFilter() {
		return null;
	}

	public boolean isEditable() {
		return false;
	}

	public String save() throws Exception {
		segmento.insert();
		segmento.clear();
		lstSegmentoModel.clear();
		find();
		return "pd-segmento-cadastro-find";
	}

	public void setEditable(boolean editable) {

	}

	public void setHmFilter(HashMap hmFilter) {
	}

	public String view() {
		return null;
	}
}
