package br.com.mfap.sgpd.XML.gestao.projeto.cadastro.entidade.action;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

import javax.faces.event.PhaseEvent;
import javax.faces.model.SelectItem;

import org.jboss.seam.Component;

import br.com.mfap.sgpd.XML.gestao.projeto.cadastro.entidade.facade.GestaoEntidadeFacade;
import br.com.mfap.sgpd.XML.gestao.projeto.cadastro.projetobase.action.GestaoProjetoBean;
import br.com.mfap.sgpd.XML.projeto.cadastro.entidade.model.ListaEntidade;
import br.com.mfap.sgpd.XML.projeto.cadastro.entidade.model.ListaFuncao;
import br.com.mfap.sgpd.XML.projeto.cadastro.entidade.model.ProjetoEntidade;
import enove.OrdenaSelectItems;

public class GestaoEntidadeBean {
	private List<SelectItem> entidadeList;
	private List<SelectItem> funcaoList;
	private List<ProjetoEntidade> projentList;
	private ProjetoEntidade projentSelected;
	private ListaEntidade entidadeSelected;
	private ListaFuncao funcaoSelected;
	private HashMap mapEntidade;
	private HashMap mapFuncao;
	private String strEntidade;
	private String strFuncao;
	private String status = "";
	private int idprojeto = 121;
	private Integer i = 1;
	private GestaoEntidadeFacade facade;

	public List<SelectItem> getEntidadeList() {
		return entidadeList;
	}

	public void setEntidadeList(List<SelectItem> entidadeList) {
		this.entidadeList = entidadeList;
	}

	public List<SelectItem> getFuncaoList() {
		return funcaoList;
	}

	public void setFuncaoList(List<SelectItem> funcaoList) {
		this.funcaoList = funcaoList;
	}

	public List<ProjetoEntidade> getProjentList() {
		return projentList;
	}

	public void setProjentList(List<ProjetoEntidade> projentList) {
		this.projentList = projentList;
	}

	public ProjetoEntidade getProjentSelected() {
		return projentSelected;
	}

	public void setProjentSelected(ProjetoEntidade projentSelected) {
		this.projentSelected = projentSelected;
	}

	public ListaEntidade getEntidadeSelected() {
		return entidadeSelected;
	}

	public void setEntidadeSelected(ListaEntidade entidadeSelected) {
		this.entidadeSelected = entidadeSelected;
	}

	public ListaFuncao getFuncaoSelected() {
		return funcaoSelected;
	}

	public void setFuncaoSelected(ListaFuncao funcaoSelected) {
		this.funcaoSelected = funcaoSelected;
	}

	public String getStrEntidade() {
		return strEntidade;
	}

	public void setStrEntidade(String strEntidade) {
		this.strEntidade = strEntidade;
	}

	public String getStrFuncao() {
		return strFuncao;
	}

	public void setStrFuncao(String strFuncao) {
		this.strFuncao = strFuncao;
	}

	public void select() {
	}
	

	protected List<SelectItem> mountIdentidade() {
		Iterator it = mapEntidade.keySet().iterator();
		String id;
		List<SelectItem> l = new ArrayList<SelectItem>();
		while (it.hasNext()) {
			id = (String) it.next();
			SelectItem se = new SelectItem(id,
					(String) ((ListaEntidade) mapEntidade.get(id))
							.getRazaosocial());
			l.add(se);
		}
		return l;
	}

	protected void findEntidade(String id) {
		entidadeSelected = (ListaEntidade) mapEntidade.get(id);
	}

	protected List<SelectItem> mountFuncao() {
		Iterator it = mapFuncao.keySet().iterator();
		String id;
		List<SelectItem> l = new ArrayList<SelectItem>();
		while (it.hasNext()) {
			id = (String) it.next();
			SelectItem se = new SelectItem(id,
					(String) ((ListaFuncao) mapFuncao.get(id)).getFuncao());
			l.add(se);
		}
		return l;
	}

	protected void findFuncao(String id) {
		funcaoSelected = (ListaFuncao) mapFuncao.get(id);
	}

	public GestaoEntidadeBean() {
		facade=new GestaoEntidadeFacade(i);
		cancela();
	}

	public String cancela() {
		GestaoProjetoBean prj = (GestaoProjetoBean) Component
				.getInstance("GestaoProjetoBean");
		if ((prj == null) || (prj.getGestaoAtivo().getId() == 0))
			idprojeto = 0;
		else
			idprojeto = prj.getGestaoAtivo().getId();
		
		if(!facade.getStatus().equals("")){
			enove.Util.addMessageInfo(facade.getStatus());
		}
		entidadeSelected = new ListaEntidade();
		funcaoSelected = new ListaFuncao();
		projentSelected = new ProjetoEntidade();
		GestaoEntidadeFacade facade = new GestaoEntidadeFacade(i);
		mapEntidade = facade.entidadeList(idprojeto);
		entidadeList = mountIdentidade();
		mapFuncao = facade.funcaoList();
		funcaoList = mountFuncao();
		projentList = facade.projentList(idprojeto);
		OrdenaSelectItems.ordena(entidadeList);
		OrdenaSelectItems.ordena(funcaoList);
		facade.setStatus("");
		return "projeto_entidade";
	}

	public String insere() {
		findEntidade(strEntidade);
		findFuncao(strFuncao);
		if ((entidadeSelected != null) && (funcaoSelected != null)) {
			if (verificaInclusao()) {
				ProjetoEntidade pe = new ProjetoEntidade();
				pe.setIdfuncao(funcaoSelected.getIdfuncao());
				pe.setIdentidade(entidadeSelected.getIdentidade());
				pe.setFuncao(funcaoSelected.getFuncao());
				pe.setRazaosocial(entidadeSelected.getRazaosocial());
				if(facade.insert(pe, idprojeto)){
					if (entidadeSelected.getStatus() != 1) {
						pe.setStatusentidade(3); // Alterado
					} else {
						pe.setStatusentidade(1); // Novo
					}
					projentList = facade.projentList(idprojeto);
					mapEntidade.remove(strEntidade);
					entidadeList = mountIdentidade();
					OrdenaSelectItems.ordena(entidadeList);
				}
			} else {
				status = "Já existe um entidade proponente.";
			}
		}
		if (status != "") {
			enove.Util.addMessageInfo(status);
		}
		return null;
	}

	public void inicializa(PhaseEvent event) {
		if (event.getPhaseId() == javax.faces.event.PhaseId.RENDER_RESPONSE) {
			if (!event.getFacesContext().getRenderKit()
					.getResponseStateManager().isPostback(
							event.getFacesContext())) {
				cancela();
			}
		}
	}

	public String exclue() {
		if (projentSelected != null) {
			facade.delete(projentSelected);
			projentList = facade.projentList(idprojeto);
			int y = 0;
			if (projentSelected.getStatusentidade() == 1) {
				y = 1;// Novo
			} else {
				y = 2;// Excluido
			}
			mapEntidade.put(projentSelected.getIdentidade(), new ListaEntidade(
					projentSelected.getIdentidade(), projentSelected
							.getRazaosocial(), y));
			entidadeList = mountIdentidade();
			OrdenaSelectItems.ordena(entidadeList);
			projentSelected.setId(0);
		}
		return "";
	}

	
	
	public boolean verificaInclusao() {
		// O motivo de estar sendo comparado com 6 é por motivo de o id da proponente na tabela prj_funcao ser 6
		if (funcaoSelected.getIdfuncao().equals("6")) {
			for (int x = 0; x < projentList.size(); x++) {
				if (projentList.get(x).getIdfuncao().equals("6")) {
					return false;
				}
			}
		}
		return true;
	}

	public String grava() {
		enove.Util.addMessageInfo("Dados gravados");
		return null;
	}
}
