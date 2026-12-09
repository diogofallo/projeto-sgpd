package br.com.mfap.sgpd.XML.gestao.projeto.cadastro.participante.action;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import javax.faces.event.PhaseEvent;
import javax.faces.model.SelectItem;

import org.jboss.seam.Component;

import br.com.mfap.sgpd.XML.gestao.projeto.cadastro.participante.facade.GestaoParticipanteDAO;
import br.com.mfap.sgpd.XML.gestao.projeto.cadastro.projetobase.action.GestaoProjetoBean;
import br.com.mfap.sgpd.XML.projeto.cadastro.participante.model.ListaGeralStr;
import br.com.mfap.sgpd.XML.projeto.cadastro.participante.model.ProjetoParticipante;
import br.com.mfap.sgpd.prj.projeto.model.PrjProjeto;
import enove.OrdenaSelectItems;

public class GestaoParticipanteBean {
	private List<SelectItem> entidadeList;
	private List<SelectItem> participanteList;
	private List<SelectItem> funcaoList;
	private List<SelectItem> tituloList;
	private Map<String, ListaGeralStr> mapEntidade;
	private Map<String, ListaGeralStr> mapParticipante;
	private ListaGeralStr entidadeSelected;
	private ListaGeralStr participanteSelected;
	private List<ProjetoParticipante> projpartList;
	private List<ProjetoParticipante> lstPartDelete;
	private ProjetoParticipante projpartSelected;
	private String strEntidade;
	private String strParticipante;
	private String status = "";
	private int idprojeto = 121;
	private Integer i = 1;
	private String selectEntidade = "select a.id, a.razao_social "
			+ "from prj_entidade a " + "where a.id in (select id_prj_entidade "
			+ "from gestao_projeto_entidade " + "where id_projeto_base = ";
	private String selectParticipante = "select a.id, a.nome "
			+ "from prj_pessoa a "
			+ "where a.id not in (select id_prj_participante "
			+ "from gestao_projeto_participante " + "where id_projeto_base = ";

	public List<SelectItem> getEntidadeList() {
		return entidadeList;
	}

	public void setEntidadeList(List<SelectItem> entidadeList) {
		this.entidadeList = entidadeList;
	}

	public List<SelectItem> getParticipanteList() {
		return participanteList;
	}

	public void setParticipanteList(List<SelectItem> participanteList) {
		this.participanteList = participanteList;
	}

	public List<SelectItem> getFuncaoList() {
		return funcaoList;
	}

	public void setFuncaoList(List<SelectItem> funcaoList) {
		this.funcaoList = funcaoList;
	}

	public List<SelectItem> getTituloList() {
		return tituloList;
	}

	public void setTituloList(List<SelectItem> tituloList) {
		this.tituloList = tituloList;
	}

	public List<ProjetoParticipante> getProjpartList() {
		return projpartList;
	}

	public void setProjpartList(List<ProjetoParticipante> projpartList) {
		this.projpartList = projpartList;
	}

	public String getStrEntidade() {
		return strEntidade;
	}

	public void setStrEntidade(String strEntidade) {
		this.strEntidade = strEntidade;
	}

	public String getStrParticipante() {
		return strParticipante;
	}

	public void setStrParticipante(String strParticipante) {
		this.strParticipante = strParticipante;
	}

	public ProjetoParticipante getProjpartSelected() {
		return projpartSelected;
	}

	public void setProjpartSelected(ProjetoParticipante projpartSelected) {
		this.projpartSelected = projpartSelected;
	}

	protected List<SelectItem> mountItems(Map map) {
		Iterator it = map.keySet().iterator();
		String id;
		List<SelectItem> l = new ArrayList<SelectItem>();
		while (it.hasNext()) {
			id = (String) it.next();
			SelectItem se = new SelectItem(id, (String) ((ListaGeralStr) map
					.get(id)).getDescricao());
			l.add(se);
		}
		return l;
	}

	protected ListaGeralStr findGeral(String id, Map map) {
		return (ListaGeralStr) map.get(id);
	}

	public void select() {
	}

	public GestaoParticipanteBean() {
		cancela();
	}

	public String cancela() {
		GestaoProjetoBean prj = (GestaoProjetoBean) Component
				.getInstance("GestaoProjetoBean");
		if ((prj == null) || (prj.getGestaoAtivo().getId() == 0))
			idprojeto = 0;
		else
			idprojeto = prj.getGestaoAtivo().getId();
		projpartSelected = new ProjetoParticipante();
		GestaoParticipanteDAO facade = new GestaoParticipanteDAO(i);
		projpartList = facade.projpartList(idprojeto);
		mapEntidade = facade.geralListStr(selectEntidade
				+ String.valueOf(idprojeto) + ") order by a.razao_social");
		mapParticipante = facade.geralListStr(selectParticipante
				+ String.valueOf(idprojeto) + ") order by a.nome");
		entidadeList = mountItems(mapEntidade);
		participanteList = mountItems(mapParticipante);
		OrdenaSelectItems.ordena(entidadeList);
		OrdenaSelectItems.ordena(participanteList);
		OrdenaSelectItems.ordena(funcaoList);
		OrdenaSelectItems.ordena(tituloList);
		lstPartDelete=new ArrayList<ProjetoParticipante>();
		return null;
	}

	public String insere() {
		entidadeSelected = findGeral(strEntidade, mapEntidade);
		participanteSelected = findGeral(strParticipante, mapParticipante);
		if ((entidadeSelected != null) && (participanteSelected != null)) {
			ProjetoParticipante pp = new ProjetoParticipante();
			pp.setIdentidade(entidadeSelected.getId());
			pp.setRazaosocial(entidadeSelected.getDescricao());
			pp.setIdpessoa(participanteSelected.getId());
			pp.setNome(participanteSelected.getDescricao());
			pp.setId(i++);
			if (participanteSelected.getStatus() != 1) {
				pp.setStatus(3); // Alterado
			} else {
				pp.setStatus(1); // Novo
			}
			projpartList.add(pp);
			mapParticipante.remove(strParticipante);
			participanteList = mountItems(mapParticipante);
			OrdenaSelectItems.ordena(participanteList);
		} else {
			status = "Erro...........";
		}
		if (status != "") {
			enove.Util.addMessage(status);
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

	public String grava() {
		GestaoParticipanteDAO facade = new GestaoParticipanteDAO(i);
		String erro = facade.salvar(projpartList, idprojeto, lstPartDelete);
		if (erro.length() == 0)
			enove.Util.addMessageInfo("Dados gravados");
		else
			enove.Util.addMessage(erro);
		return null;
	}

	public String exclue() {
		if (projpartSelected != null) {
			for (int x = 0; x < projpartList.size(); x++) {
				if (projpartList.get(x).getIdpessoa().equals(
						projpartSelected.getIdpessoa())) {
					lstPartDelete.add(projpartSelected);
					projpartList.remove(x);
					break;
				}
			}
			int y = 0;
			if (projpartSelected.getStatus() == 1) {
				y = 1;// Novo
			} else {
				y = 2;// Excluido
			}
			ListaGeralStr teste = new ListaGeralStr();
			teste.setId(projpartSelected.getIdpessoa());
			teste.setDescricao(projpartSelected.getNome());
			teste.setStatus(y);
			mapParticipante.put(projpartSelected.getIdpessoa(), teste);// new
																		// ListaGeralStr(projpartSelected.getIdpessoa(),
																		// projpartSelected.getNome()));
			participanteList = mountItems(mapParticipante);
		}
		return null;
	}

}
