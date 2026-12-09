package br.com.mfap.sgpd.XML.gestao.cadastro.atividades.action;

import java.util.HashMap;
import java.util.List;

import javax.faces.event.PhaseEvent;
import javax.faces.model.SelectItem;

import org.jboss.seam.Component;

import br.com.mfap.sgpd.XML.gestao.cadastro.atividades.facade.GestaoEntidadeAtividadeDAO;
import br.com.mfap.sgpd.XML.gestao.cadastro.atividades.model.EntidadeAtividadeModel;
import br.com.mfap.sgpd.XML.gestao.projeto.cadastro.custoentidade.model.CustoEntidadeModel;
import br.com.mfap.sgpd.XML.gestao.projeto.cadastro.projetobase.action.GestaoProjetoBean;
import br.com.mfap.sgpd.template.GenericAction;

public class GestaoEntidadeAtividadeBean implements GenericAction {
	private GestaoEntidadeAtividadeDAO facade;
	private List<SelectItem> resultListTemas;
	private List<EntidadeAtividadeModel> resultList;
	private int idProjeto;

	public List<SelectItem> getResultListTemas() {
		return resultListTemas;
	}

	public void setResultListTemas(List<SelectItem> resultListTemas) {
		this.resultListTemas = resultListTemas;
	}

	public List<EntidadeAtividadeModel> getResultList() {
		return resultList;
	}

	public void setResultList(List<EntidadeAtividadeModel> resultList) {
		this.resultList = resultList;
	}

	public GestaoEntidadeAtividadeDAO getFacade() {
		return facade;
	}

	public void setFacade(GestaoEntidadeAtividadeDAO facade) {
		this.facade = facade;
	}

	public GestaoEntidadeAtividadeBean() {
		GestaoProjetoBean prj = (GestaoProjetoBean) Component
				.getInstance("GestaoProjetoBean");
		if ((prj == null) || (prj.getGestaoAtivo().getId() == 0))
			idProjeto = 0;
		else
			idProjeto = prj.getGestaoAtivo().getId();
		facade = new GestaoEntidadeAtividadeDAO(new EntidadeAtividadeModel());
		facade.setIdProjeto(idProjeto);
		findTemas();
		find();
	}

	public String insert() {
		if (verificaIgual(facade.getSelected(), resultList)
				&& verificaValor(facade.getSelected())) {
			facade.insert(idProjeto);
		}
		return "gestao-atividades-find";
	}

	public String listarTemas() {

		return "";
	}

	public String listar() {

		return "";
	}

	public String add() {
		facade.setSelected(new EntidadeAtividadeModel());
		return "gestao-atividades-add";
	}

	public String cancel() {
		facade.clear();
		return "gestao-atividades-find";
	}

	public String delete() throws Exception {
		facade.delete();
		resultList.clear();
		find();
		return "gestao-atividades-delete";
	}

	public void destroy() {

	}

	public String edit() {
		return "gestao-atividades-edit";
	}

	public void find() {
		if (resultList != null) {
			resultList.clear();
		}
		facade.setSelected(new EntidadeAtividadeModel());
		resultList = facade.listar(idProjeto);
		facade.setSelected(new EntidadeAtividadeModel());
	}

	public void findTemas() {
		resultListTemas = facade.atividadeList();
	}

	public HashMap getHmFilter() {

		return null;
	}

	public boolean isEditable() {
		return false;
	}

	public String save() throws Exception {
		if (verificaValor(facade.getSelected())) {
			facade.insert(idProjeto);
			facade.clear();
			resultList.clear();
			find();
		}
		return null;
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
		return "gestao-atividades-find";
	}

	public void inicializa(PhaseEvent event) {
		if (event.getPhaseId() == javax.faces.event.PhaseId.RENDER_RESPONSE) {
			if (!event.getFacesContext().getRenderKit()
					.getResponseStateManager().isPostback(
							event.getFacesContext())) {
				find();
			}
		}
	}

	public boolean verificaIgual(EntidadeAtividadeModel modelo,
			List<EntidadeAtividadeModel> custoEntidade) {
		for (EntidadeAtividadeModel item : custoEntidade) {
			if (item != null) {
				if ((modelo.getTipoAtividade()== item.getTipoAtividade())
						&& (modelo.getCodigo().equals(item.getCodigo()))) {
					enove.Util
							.addMessageInfo("Este custo já foi definido para esta entidade");
					return false;
				}
			}
		}
		return true;
	}

	public boolean verificaValor(EntidadeAtividadeModel modelo) {
		if (modelo.getValor() <= 0.0) {
			enove.Util.addMessageInfo("Digite o valor");
			return false;
		}
		return true;
	}
}
