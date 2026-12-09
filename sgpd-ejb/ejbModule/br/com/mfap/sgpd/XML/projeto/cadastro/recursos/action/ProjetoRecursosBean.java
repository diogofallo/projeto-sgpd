package br.com.mfap.sgpd.XML.projeto.cadastro.recursos.action;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.HashMap;

import javax.faces.event.PhaseEvent;
import javax.faces.model.SelectItem;

import org.jboss.seam.Component;

import enove.OrdenaSelectItems;

import br.com.mfap.sgpd.XML.projeto.cadastro.entidade.facade.ProjetoEntidadeFacade;
import br.com.mfap.sgpd.XML.projeto.cadastro.entidade.model.ListaEntidade;
import br.com.mfap.sgpd.XML.projeto.cadastro.entidade.model.ListaFuncao;
import br.com.mfap.sgpd.XML.projeto.cadastro.entidade.model.ProjetoEntidade;
import br.com.mfap.sgpd.XML.projeto.cadastro.participante.model.ListaGeralStr;
import br.com.mfap.sgpd.XML.projeto.cadastro.recursos.model.ProjetoRecursos;
import br.com.mfap.sgpd.XML.projeto.cadastro.recursos.facade.ProjetoRecursosFacade;
import br.com.mfap.sgpd.prj.projeto.model.PrjProjeto;

public class ProjetoRecursosBean {
	private List<SelectItem> entidadeList;
	private List<SelectItem> executoraList;
	private List<SelectItem> ccList;
	private Map<String, ListaGeralStr> mapEntidade;
	private Map<String, ListaGeralStr> mapExecutora;
	private Map<String, ListaGeralStr> mapExecutoraInicial;
	private Map<String, ListaGeralStr> mapCc;
	private ListaGeralStr entidadeSelected;
	private ListaGeralStr executoraSelected;
	private ListaGeralStr ccSelected;
	private List<ProjetoRecursos> projrecList;
	private ProjetoRecursos projrecSelected;
	private String strEntidade;
	private String strExecutora;
	private String strCc;
	private String status = "";
	private int idprojeto = 121;
	private Double valor = 0.00;
	private Integer i = 1;
	private String selectEntidade = "select a.id, a.razao_social, b.proponente " +
			                        "from prj_entidade a, prj_projeto_entidade b " +
			                        "where a.id = b.id_entidade and " +
			                              /*"nvl(b.id_funcao_entidade, 0) <> 1 and " +*/
			                              "b.id_projeto = ";
	private String selectExecutora = "select a.id, a.razao_social " +
                                     "from prj_entidade a, prj_projeto_entidade b " +
                                     "where a.id = b.id_entidade and " +
                                           /*"nvl(b.id_funcao_entidade, 0) = 1 and " +*/
                                           "b.id_projeto = ";
	private String selectCc = "select id, descricao from prj_rubrica_aneel where xml = 1";
	public List<SelectItem> getEntidadeList() {
		return entidadeList;
	}
	public void setEntidadeList(List<SelectItem> entidadeList) {
		this.entidadeList = entidadeList;
	}
	public List<SelectItem> getExecutoraList() {
		/*mapExecutora = new HashMap();
		mapExecutora.putAll(mapExecutoraInicial);
		entidadeSelected = findGeral(strEntidade, mapEntidade);
		if (entidadeSelected != null){
			if (entidadeSelected.getTipo().equals("S")){
				mapExecutora.put(entidadeSelected.getId(), entidadeSelected);
			}
		}
		executoraList = mountItems(mapExecutora);*/
		return executoraList;
	}
	public void setExecutoraList(List<SelectItem> executoraList) {
		this.executoraList = executoraList;
	}
	public List<SelectItem> getCcList() {
		return ccList;
	}
	public void setCcList(List<SelectItem> ccList) {
		this.ccList = ccList;
	}
	public List<ProjetoRecursos> getProjrecList() {
		return projrecList;
	}
	public void setProjrecList(List<ProjetoRecursos> projrecList) {
		this.projrecList = projrecList;
	}
	public ProjetoRecursos getProjrecSelected() {
		return projrecSelected;
	}
	public void setProjrecSelected(ProjetoRecursos projrecSelected) {
		this.projrecSelected = projrecSelected;
	}
	public String getStrEntidade() {
		return strEntidade;
	}
	public void setStrEntidade(String strEntidade) {
		this.strEntidade = strEntidade;
	}
	public String getStrExecutora() {
		return strExecutora;
	}
	public void setStrExecutora(String strExecutora) {
		this.strExecutora = strExecutora;
	}
	public String getStrCc() {
		return strCc;
	}
	public void setStrCc(String strCc) {
		this.strCc = strCc;
	}
	public Double getValor() {
		return valor;
	}
	public void setValor(Double valor) {
		this.valor = valor;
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
	
	public ProjetoRecursosBean(){
		i = 0;
		cancela();
	}
	public String cancela() {
		PrjProjeto prj = (PrjProjeto)Component.getInstance("prj.ativo");
		if ((prj == null) || (prj.getId() == null))
			idprojeto = 0;
		else
			idprojeto = prj.getId();		
		projrecSelected = new ProjetoRecursos();
		ProjetoRecursosFacade f = new ProjetoRecursosFacade();
		projrecList = f.projrecList(idprojeto);
		mapEntidade = f.geralListStr(selectEntidade + String.valueOf(idprojeto), 3);
		mapExecutora = f.geralListStr(selectExecutora + String.valueOf(idprojeto), 2);
		mapExecutoraInicial = mapExecutora;
		mapCc = f.geralListInt(selectCc);
		entidadeList = mountItems(mapEntidade);
		executoraList = mountItems(mapExecutora);
		ccList = mountItems(mapCc);
		OrdenaSelectItems.ordena(entidadeList);
		OrdenaSelectItems.ordena(executoraList);
		OrdenaSelectItems.ordena(ccList);
		i = f.getI();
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
		entidadeSelected = findGeral(strEntidade, mapEntidade);
		executoraSelected = findGeral(strExecutora, mapExecutora);
		ccSelected = findGeral(strCc, mapCc);
		if ((entidadeSelected != null) && (ccSelected != null) && (executoraSelected != null)){
			if (verificaInclusao()){
				ProjetoRecursos pp = new ProjetoRecursos();
				pp.setIdentidade(entidadeSelected.getId());
				pp.setRazaosocial(entidadeSelected.getDescricao());
				pp.setIdcc(ccSelected.getId());
				pp.setCc(ccSelected.getDescricao());
				pp.setIdexecutora(executoraSelected.getId());
				pp.setExecutora(executoraSelected.getDescricao());
				pp.setValor(valor);
				pp.setId(i++);
				projrecList.add(pp);
			} else {
				status ="Já existem empresas com estes dados";
			}
		}
		if(status != "") {enove.Util.addMessage(status); }
		return null;
	}
	
	public String exclue(){
		if (projrecSelected != null){
			for (int x=0; x<projrecList.size(); x++){
				if ((projrecList.get(x).getIdcc() == projrecSelected.getIdcc()) &&
						(projrecList.get(x).getIdentidade() == projrecSelected.getIdentidade()) &&
						    (projrecList.get(x).getIdexecutora() == projrecSelected.getIdexecutora())){
					projrecList.remove(x);
					break;
				}
			}
		}
		return null;
	}
	
	public boolean verificaInclusao(){
		for (int x=0; x<projrecList.size(); x++){
			if ((projrecList.get(x).getIdcc().equals(ccSelected.getId())) &&
					(projrecList.get(x).getIdentidade().equals(entidadeSelected.getId())) &&
					    (projrecList.get(x).getIdexecutora().equals(executoraSelected.getId()))){
				return false;
			}
		}
		return true;
	}
	
	public String grava(){
		ProjetoRecursosFacade facade = new ProjetoRecursosFacade();
		String erro = facade.salvar(projrecList, idprojeto);
		if (erro.length() == 0) 
			enove.Util.addMessageInfo("Dados gravados");	
		else 
			enove.Util.addMessage(erro);
		return null;
	}
	
}
