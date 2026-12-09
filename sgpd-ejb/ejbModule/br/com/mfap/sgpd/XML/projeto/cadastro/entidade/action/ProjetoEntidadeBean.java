package br.com.mfap.sgpd.XML.projeto.cadastro.entidade.action;

import br.com.mfap.sgpd.XML.projeto.cadastro.entidade.model.*;
import br.com.mfap.sgpd.XML.projeto.cadastro.entidade.facade.ProjetoEntidadeFacade;
import br.com.mfap.sgpd.prj.projeto.model.PrjProjeto;

import java.util.List;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

import javax.faces.event.PhaseEvent;
import javax.faces.model.SelectItem;

import org.jboss.seam.Component;

import enove.OrdenaSelectItems;

public class ProjetoEntidadeBean {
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
	public void select(){}
	
	protected List<SelectItem> mountIdentidade(){
		Iterator it = mapEntidade.keySet().iterator();
		String id;
		List<SelectItem> l = new ArrayList<SelectItem>();
		while (it.hasNext()){
			id = (String) it.next();
			SelectItem se = new SelectItem(id, (String) ((ListaEntidade) mapEntidade.get(id)).getRazaosocial());
			l.add(se);
		}
		return l;
	}
	
	protected void findEntidade(String id){
		entidadeSelected = (ListaEntidade) mapEntidade.get(id);
	}
	
	protected List<SelectItem> mountFuncao(){
		Iterator it = mapFuncao.keySet().iterator();
		String id;
		List<SelectItem> l = new ArrayList<SelectItem>();
		while (it.hasNext()){
			id = (String) it.next();
			SelectItem se = new SelectItem(id, (String) ((ListaFuncao) mapFuncao.get(id)).getFuncao());
			l.add(se);
		}
		return l;
	}
	
	protected void findFuncao(String id){
		funcaoSelected = (ListaFuncao) mapFuncao.get(id);
	}
	
	public ProjetoEntidadeBean(){
		cancela();
		
	}
	
	public String cancela() {
		PrjProjeto prj = (PrjProjeto)Component.getInstance("prj.ativo");
		if ((prj == null) || (prj.getId() == null))
			idprojeto = 0;
		else
			idprojeto = prj.getId();
		entidadeSelected = new ListaEntidade();
		funcaoSelected = new ListaFuncao();
		projentSelected = new ProjetoEntidade();
		ProjetoEntidadeFacade facade = new ProjetoEntidadeFacade(i);
		mapEntidade = facade.entidadeList(idprojeto);
		entidadeList = mountIdentidade();
		mapFuncao = facade.funcaoList();
		funcaoList = mountFuncao();
		projentList = facade.projentList(idprojeto);
		OrdenaSelectItems.ordena(entidadeList);
		OrdenaSelectItems.ordena(funcaoList);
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
		findEntidade(strEntidade);
		findFuncao(strFuncao);
		if ((entidadeSelected != null) && (funcaoSelected != null)){
			if (verificaInclusao()){
				ProjetoEntidade pe = new ProjetoEntidade();
				pe.setIdprojeto(121);
				pe.setIdfuncao(funcaoSelected.getIdfuncao());
				pe.setIdentidade(entidadeSelected.getIdentidade());
				pe.setFuncao(funcaoSelected.getFuncao());
				pe.setRazaosocial(entidadeSelected.getRazaosocial());
				pe.setId(i++);
				if (entidadeSelected.getStatus() != 1){
					pe.setStatusentidade(3); //Alterado
				} else {
					pe.setStatusentidade(1); //Novo
				}
				projentList.add(pe);
				mapEntidade.remove(strEntidade);
				entidadeList = mountIdentidade();
				OrdenaSelectItems.ordena(entidadeList);
			} else {
				status ="Erro...........";
			}
		}
		if(status != "") {enove.Util.addMessage(status); }
		return null;
	}
	
	public String exclue(){
		if (projentSelected != null){
			for (int x=0; x<projentList.size(); x++){
				if (projentList.get(x).getIdentidade() == projentSelected.getIdentidade()){
					
					projentList.remove(x);
					int y = 0;
					if (projentSelected.getStatusentidade() == 1){
						y = 1;//Novo
					} else {
						y = 2;//Excluido
					}
					mapEntidade.put(projentSelected.getIdentidade(), new ListaEntidade(projentSelected.getIdentidade(), projentSelected.getRazaosocial(), y));
					entidadeList = mountIdentidade();
					OrdenaSelectItems.ordena(entidadeList);
					break;
				}
			}
		}
		return null;
	}
	
	public boolean verificaInclusao(){
		if (funcaoSelected.getIdfuncao().equals("6")){
			for (int x=0; x<projentList.size(); x++){
				if (projentList.get(x).getIdfuncao().equals("6")){
					return false;
				}
			}
		}
		return true;
	}
	
	public String grava(){
		ProjetoEntidadeFacade facade = new ProjetoEntidadeFacade(i);
		String erro = facade.salvar(projentList, idprojeto);
		if (erro.length() == 0) 
			enove.Util.addMessageInfo("Dados gravados");	
		else 
			enove.Util.addMessage(erro);
		return null;
	}
	
}
