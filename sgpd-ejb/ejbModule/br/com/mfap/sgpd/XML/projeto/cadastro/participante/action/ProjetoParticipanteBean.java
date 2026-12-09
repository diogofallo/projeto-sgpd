package br.com.mfap.sgpd.XML.projeto.cadastro.participante.action;

import java.util.List;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Iterator;

import javax.faces.event.PhaseEvent;
import javax.faces.model.SelectItem;

import org.jboss.seam.Component;

import enove.OrdenaSelectItems;
import br.com.mfap.sgpd.XML.projeto.cadastro.entidade.facade.ProjetoEntidadeFacade;
import br.com.mfap.sgpd.XML.projeto.cadastro.participante.model.*;
import br.com.mfap.sgpd.XML.projeto.cadastro.participante.facade.*;
import br.com.mfap.sgpd.prj.projeto.model.PrjProjeto;

public class ProjetoParticipanteBean {
	private List<SelectItem> entidadeList;
	private List<SelectItem> participanteList;
	private List<SelectItem> funcaoList;
	private List<SelectItem> tituloList;
	private Map<String, ListaGeralStr> mapEntidade;
	private Map<String, ListaGeralStr> mapParticipante;
	private Map<String, ListaGeralStr> mapFuncao;
	private Map<String, ListaGeralStr> mapTitulo;
	private ListaGeralStr entidadeSelected;
	private ListaGeralStr participanteSelected;
	private ListaGeralStr funcaoSelected;
	private ListaGeralStr tituloSelected;
	private List<ProjetoParticipante> projpartList;
	private ProjetoParticipante projpartSelected;
	private String strEntidade;
	private String strParticipante;
	private String strFuncao;
	private String strTitulo;
	private String status = "";
	private int idprojeto = 121;
	private Integer i = 1;
	private String selectEntidade = "select a.id, a.razao_social " +
			                        "from prj_entidade a " +
			                        "where a.id in (select nvl(id_entidade, 0) " +
			                                       "from prj_projeto_entidade " +
			                                       "where id_projeto = ";
	private String selectFuncao = "select id, descricao from prj_funcao_participante where xml = 1";
	private String selectTitulo = "select id, descricao from prj_categoria_participante where xml = 1";
	private String selectParticipante = "select a.id, a.nome " +
			                            "from prj_pessoa a " +
			                            "where a.id not in (select nvl(id_pessoa, 0) " +
			                                               "from prj_projeto_participante " +
			                                               "where id_projeto = ";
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
	public String getStrFuncao() {
		return strFuncao;
	}
	public void setStrFuncao(String strFuncao) {
		this.strFuncao = strFuncao;
	}
	public String getStrTitulo() {
		return strTitulo;
	}
	public void setStrTitulo(String strTitulo) {
		this.strTitulo = strTitulo;
	}
	public ProjetoParticipante getProjpartSelected() {
		return projpartSelected;
	}
	public void setProjpartSelected(ProjetoParticipante projpartSelected) {
		this.projpartSelected = projpartSelected;
	}
	
	protected List<SelectItem> mountItems(Map map){
		Iterator it = map.keySet().iterator();
		String id;
		List<SelectItem> l = new ArrayList<SelectItem>();
		while (it.hasNext()){
			id = (String) it.next();
			SelectItem se = new SelectItem(id, (String) ((ListaGeralStr) map.get(id)).getDescricao());
			l.add(se);
		}
		return l;
	}
	
	protected ListaGeralStr findGeral(String id, Map map){
		return (ListaGeralStr) map.get(id);
	}
	
	public void select(){}
	
	public ProjetoParticipanteBean(){
		cancela();
	}
	
	public String cancela() {		
		PrjProjeto prj = (PrjProjeto)Component.getInstance("prj.ativo");
		if ((prj == null) || (prj.getId() == null))
			idprojeto = 0;
		else
			idprojeto = prj.getId();		
		projpartSelected = new ProjetoParticipante();
		ProjetoParticipanteFacade facade = new ProjetoParticipanteFacade(i);
		projpartList = facade.projpartList(idprojeto);
		mapEntidade = facade.geralListStr(selectEntidade + String.valueOf(idprojeto) + ") order by a.razao_social");
		mapParticipante = facade.geralListStr(selectParticipante + String.valueOf(idprojeto) + ") order by a.nome");
		mapFuncao = facade.geralListInt(selectFuncao);
		mapTitulo = facade.geralListInt(selectTitulo);
		entidadeList = mountItems(mapEntidade);
		participanteList = mountItems(mapParticipante);
		funcaoList = mountItems(mapFuncao);
		tituloList = mountItems(mapTitulo);
		OrdenaSelectItems.ordena(entidadeList);
		OrdenaSelectItems.ordena(participanteList);
		OrdenaSelectItems.ordena(funcaoList);
		OrdenaSelectItems.ordena(tituloList);
		return null;
	}
	
	public void inicializa(PhaseEvent event){
		if (event.getPhaseId() == javax.faces.event.PhaseId.RENDER_RESPONSE){
			if (! event.getFacesContext().getRenderKit().getResponseStateManager().isPostback(event.getFacesContext())){
				cancela();
			}
		}
	}
	
	public String insere(){
		status = "";
		entidadeSelected = findGeral(strEntidade, mapEntidade);
		funcaoSelected = findGeral(strFuncao, mapFuncao);
		participanteSelected = findGeral(strParticipante, mapParticipante);
		tituloSelected = findGeral(strTitulo, mapTitulo);
		if ((entidadeSelected != null) && (funcaoSelected != null) && (participanteSelected != null) && (tituloSelected != null)){
			if (verificaInclusao()){
				ProjetoParticipante pp = new ProjetoParticipante();
				pp.setIdentidade(entidadeSelected.getId());
				pp.setRazaosocial(entidadeSelected.getDescricao());
				pp.setIdpessoa(participanteSelected.getId());
				pp.setNome(participanteSelected.getDescricao());
				pp.setIdfuncao(funcaoSelected.getId());
				pp.setFuncao(funcaoSelected.getDescricao());
				pp.setIdtitulo(tituloSelected.getId());
				pp.setTitulo(tituloSelected.getDescricao());
				pp.setId(i++);
				if (participanteSelected.getStatus() != 1){
					pp.setStatus(3); //Alterado
				} else {
					pp.setStatus(1); //Novo
				}
				projpartList.add(pp);
				mapParticipante.remove(strParticipante);
				participanteList = mountItems(mapParticipante);
				OrdenaSelectItems.ordena(participanteList);
			} else {
				status ="Erro: O projeto pode ter apenas um Coordenador";
			}
		}
		if(status != "") {enove.Util.addMessage(status); }
		return null;
	}
	
	public String grava(){
		ProjetoParticipanteFacade facade = new ProjetoParticipanteFacade(i);
		String erro = facade.salvar(projpartList, idprojeto);
		if (erro.length() == 0) 
			enove.Util.addMessageInfo("Dados gravados");	
		else 
			enove.Util.addMessage(erro);
		return null;
	}
	
	public String exclue(){
		if (projpartSelected != null){
			for (int x=0; x<projpartList.size(); x++){
				if (projpartList.get(x).getIdpessoa() == projpartSelected.getIdpessoa()){
					projpartList.remove(x);
					int y = 0;
					if (projpartSelected.getStatus() == 1){
						y = 1;//Novo
					} else {
						y = 2;//Excluido
					}
					ListaGeralStr teste = new ListaGeralStr();
					teste.setId(projpartSelected.getIdpessoa());
					teste.setDescricao(projpartSelected.getNome());
					teste.setStatus(y);
					mapParticipante.put(projpartSelected.getIdpessoa(), teste);//new ListaGeralStr(projpartSelected.getIdpessoa(), projpartSelected.getNome()));
					participanteList = mountItems(mapParticipante);
					OrdenaSelectItems.ordena(participanteList);
					break;
				}
			}
		}
		return null;
	}
	
	public boolean verificaInclusao(){
		if (funcaoSelected.getId().equals("1")){
			for (int x=0; x<projpartList.size(); x++){
				if (projpartList.get(x).getIdfuncao().equals("1")){
					return false;
				}
			}
		}
		return true;
	}
	
}
