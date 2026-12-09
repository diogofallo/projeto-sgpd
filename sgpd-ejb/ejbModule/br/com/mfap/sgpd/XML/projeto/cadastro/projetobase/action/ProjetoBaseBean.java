package br.com.mfap.sgpd.XML.projeto.cadastro.projetobase.action;

import java.util.List;
import java.util.ArrayList;
import java.util.Map;
import java.util.Iterator;
import javax.faces.model.SelectItem;
import javax.faces.event.PhaseEvent;
import org.jboss.seam.Component;
import enove.OrdenaSelectItems;
import br.com.mfap.sgpd.XML.projeto.cadastro.participante.model.ListaGeralStr;
import br.com.mfap.sgpd.XML.projeto.cadastro.projetobase.model.PdProjetoBaseModel;
import br.com.mfap.sgpd.XML.projeto.cadastro.projetobase.model.SubTemaModel;
import br.com.mfap.sgpd.XML.projeto.cadastro.projetobase.facade.ProjetoBaseFacade;
import br.com.mfap.sgpd.prj.projeto.model.PrjProjeto;

public class ProjetoBaseBean {
	private List<SelectItem> produtoList;
	private List<SelectItem> segmentoList;
	private List<SelectItem> temaList;
	private List<SelectItem> subtemaList;
	private List<SelectItem> inovacaoList;
	private List<SelectItem> avaliaList;
	private PdProjetoBaseModel projeto;
	private SubTemaModel stsel;
	private Map mapProduto;
	private Map mapSegmento;
	private Map mapTema;
	private Map mapSubtema;
	private Map mapInovacao;
	private ListaGeralStr temaSelected;
	private ListaGeralStr subtemaSelected;
	private String strTema;
	private String strSubtema;
	private int idprojeto;
	private String selectProduto = "select id, descricao from pd_tipoproduto";
	private String selectTema = "select id, descricao from prj_tema_pesquisa where xml = 1";
	private String selectSubtema = "select id, descricao from pd_tema_subtema_projeto where idtema = ";
	private String selectInovacao = "select id, descricao from prj_categoria_pesquisa where xml = 1";
	private String selectSegmento = "select id, descricao from pd_segmento";
	private boolean outrotemaDisable;
	private boolean subtemaDisable;
	private boolean outrosubtemaDisable;
	
	private boolean temSubtemas;
	public boolean isTemSubtemas() {
		return temSubtemas;
	}
	
	private boolean boolNovo;
	ProjetoBaseFacade facade;
	public List<SelectItem> getProdutoList() {
		return produtoList;
	}
	public void setProdutoList(List<SelectItem> produtoList) {
		this.produtoList = produtoList;
	}
	public List<SelectItem> getSegmentoList() {
		return segmentoList;
	}
	public void setSegmentoList(List<SelectItem> segmentoList) {
		this.segmentoList = segmentoList;
	}
	public List<SelectItem> getTemaList() {
		return temaList;
	}
	public void setTemaList(List<SelectItem> temaList) {
		this.temaList = temaList;
	}
	public List<SelectItem> getSubtemaList() {
		return subtemaList;
	}
	public void setSubtemaList(List<SelectItem> subtemaList) {
		this.subtemaList = subtemaList;
	}
	public List<SelectItem> getInovacaoList() {
		return inovacaoList;
	}
	public void setInovacaoList(List<SelectItem> inovacaoList) {
		this.inovacaoList = inovacaoList;
	}
	public List<SelectItem> getAvaliaList() {
		return avaliaList;
	}
	public void setAvaliaList(List<SelectItem> avaliaList) {
		this.avaliaList = avaliaList;
	}
	public PdProjetoBaseModel getProjeto() {
		return projeto;
	}
	public void setProjeto(PdProjetoBaseModel projeto) {
		this.projeto = projeto;
	}
	public String getStrTema() {
		return strTema;
	}
	public void setStrTema(String strTema) {
		if (!(strTema.equals(this.strTema))){			
			if (strTema != null){
				/*if (strTema.equals("1048")){
					subtemaList.clear();
					subtemaDisable = true;
					temSubtemas = false;
				} else {*/
					subtemaDisable = false;
					this.mapSubtema = facade.geralListInt(selectSubtema + strTema);
					subtemaList = mountItems(mapSubtema);
					OrdenaSelectItems.ordena(subtemaList);
					if ((subtemaList != null) && (subtemaList.size() > 0)) {
						temSubtemas = true;
						String sCodigo = facade.CodigoSubtema(Integer.valueOf((String)subtemaList.get(0).getValue()));
						if (enove.Util.RightStr(sCodigo, 1).equals("X")){
							//projeto.setOutroSubTema("");
							outrosubtemaDisable = true;
						} else {
							outrosubtemaDisable = false;
						}
					} else {
						temSubtemas = false;
						outrosubtemaDisable = false;
					}
				//}
			} else {
				subtemaList.clear();
			}
			projeto.subtemaClear();
		}
		this.strTema = strTema;
	}
	public String getStrSubtema() {
		return strSubtema;
	}
	public void setStrSubtema(String strSubtema) {		
		if (strSubtema != null){			
			if (!(strSubtema.equals(this.strSubtema))){
				String sCodigo = facade.CodigoSubtema(Integer.valueOf(strSubtema));
				if (enove.Util.RightStr(sCodigo, 1).equals("X")){
					//projeto.setOutroSubTema("");
					outrosubtemaDisable = true;
				} else {
					outrosubtemaDisable = false;
				}
			}
		} else {
			outrosubtemaDisable = false;
		}
		this.strSubtema = strSubtema;
	}
	public boolean isOutrotemaDisable() {
		return outrotemaDisable;
	}
	public void setOutrotemaDisable(boolean outrotemaDisable) {
		this.outrotemaDisable = outrotemaDisable;
	}
	public boolean isSubtemaDisable() {
		return subtemaDisable;
	}
	public void setSubtemaDisable(boolean subtemaDisable) {
		this.subtemaDisable = subtemaDisable;
	}
	public boolean isOutrosubtemaDisable() {
		return outrosubtemaDisable;
	}
	public void setOutrosubtemaDisable(boolean outrosubtemaDisable) {
		this.outrosubtemaDisable = outrosubtemaDisable;
	}
	public SubTemaModel getStsel() {
		return stsel;
	}
	public void setStsel(SubTemaModel stsel) {
		this.stsel = stsel;
	}
	public boolean isBoolNovo() {
		return boolNovo;
	}
	public void setBoolNovo(boolean boolNovo) {
		this.boolNovo = boolNovo;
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
	public ProjetoBaseBean() {
		boolNovo = false;
		facade = new ProjetoBaseFacade();
	}
	public String novoCadastro(){
		boolNovo = true;
		reset();
		return null;
	}

	
	public String insereSubtema(){
		subtemaSelected = findGeral(strSubtema, mapSubtema);
		if (subtemaSelected != null){
				SubTemaModel stm = new SubTemaModel();
				stm.setDescricao(subtemaSelected.getDescricao());
				stm.setId(Integer.parseInt(subtemaSelected.getId()));
				stm.setOutro(projeto.getOutroSubTema());
				projeto.subtemaAdd(stm);
				mapSubtema.remove(strSubtema);
				subtemaList = mountItems(mapSubtema);
				OrdenaSelectItems.ordena(subtemaList);
				if ((subtemaList != null) && (subtemaList.size() > 0)) {
					temSubtemas = true;
					String sCodigo = facade.CodigoSubtema(Integer.valueOf((String)subtemaList.get(0).getValue()));
					if (enove.Util.RightStr(sCodigo, 1).equals("X")){
						//projeto.setOutroSubTema("");
						outrosubtemaDisable = true;
					} else {
						outrosubtemaDisable = false;
					}
				} else {
					temSubtemas = false;
					outrosubtemaDisable = false;
				}
				
		}
		return null;
	}
	
	public String exclueSubtema(){
		if (stsel != null){
			for (int x=0; x<projeto.getSubtema().size(); x++){
				if (projeto.getSubtema().get(x).getId() == stsel.getId()) {
					projeto.getSubtema().remove(x);
					mapSubtema.put(String.valueOf(stsel.getId()), 
							         new ListaGeralStr(String.valueOf(stsel.getId()), stsel.getDescricao()));
					subtemaList = mountItems(mapSubtema);
					OrdenaSelectItems.ordena(subtemaList);
					if ((subtemaList != null) && (subtemaList.size() > 0)) {
						temSubtemas = true;
						String sCodigo = facade.CodigoSubtema(Integer.valueOf((String)subtemaList.get(0).getValue()));
						if (enove.Util.RightStr(sCodigo, 1).equals("X")){
							//projeto.setOutroSubTema("");
							outrosubtemaDisable = true;
						} else {
							outrosubtemaDisable = false;
						}
					} else {
						temSubtemas = false;
						outrosubtemaDisable = false;
					}
					
					break;
				}
			}
		}
		return null;
	}
	
	public String grava(){
		if (this.strTema != null){
			projeto.setIdTemaPesquisa(strTema);
		} else {
			projeto.setIdTemaPesquisa(null);
		}
		if (verificaProjeto()){
			if (boolNovo){
				idprojeto = facade.cadastraProjeto(projeto);
				if (idprojeto > 0){
					enove.Util.addMessageInfo("Dados gravados");
					projeto.setIdTemaPesquisa(strTema);
					projeto = facade.lista(idprojeto);
				} else {
					enove.Util.addMessage("Erro ao cadastrar projeto");
				}
			} else if (facade.alteraProjeto(projeto)){ 
				enove.Util.addMessageInfo("Dados gravados");
				cancela();
			} else {
				enove.Util.addMessage("Erro ao gravar dados do projeto");
				projeto = new PdProjetoBaseModel();
			}
		}
		return null;
	}
	
	public void reset(){
		PrjProjeto prj = (PrjProjeto)Component.getInstance("prj.ativo");
		if ((prj == null) || (prj.getId() == null)){
			idprojeto = 0;
		}else{
			idprojeto = prj.getId();
		}
		stsel = new SubTemaModel();
		subtemaList = new ArrayList<SelectItem>();
		projeto = new PdProjetoBaseModel();
		outrotemaDisable = true;
		outrosubtemaDisable = true;
		subtemaDisable = false;
		this.mapProduto = facade.geralListInt(selectProduto);
		this.mapInovacao = facade.geralListInt(selectInovacao);
		this.mapSegmento = facade.geralListInt(selectSegmento);
		this.mapTema = facade.geralListInt(selectTema);
		this.avaliaList = new ArrayList<SelectItem>();
		this.avaliaList.add(new SelectItem("sim", "sim"));
		this.avaliaList.add(new SelectItem("não", "não"));
		produtoList = mountItems(mapProduto);
		inovacaoList = mountItems(mapInovacao);
		segmentoList = mountItems(mapSegmento);
		temaList = mountItems(mapTema);
		OrdenaSelectItems.ordena(produtoList);
		OrdenaSelectItems.ordena(inovacaoList);
		OrdenaSelectItems.ordena(segmentoList);
		OrdenaSelectItems.ordena(temaList);
		if (! boolNovo){
			projeto = facade.lista(idprojeto);
			if (projeto.getIdTemaPesquisa() != null){
				if (Integer.parseInt(projeto.getIdTemaPesquisa()) > 0){
					this.strTema = projeto.getIdTemaPesquisa();
				}
			}
		}
		if (strTema != null){
			subtemaDisable = (strTema.equals("1048"));
			this.mapSubtema = facade.geralListInt(selectSubtema + strTema + geraIdSubTema());
			subtemaList = mountItems(mapSubtema);
			OrdenaSelectItems.ordena(subtemaList);
			if ((subtemaList != null) && (subtemaList.size() > 0)) {
				temSubtemas = true;
				String sCodigo = facade.CodigoSubtema(Integer.valueOf((String)subtemaList.get(0).getValue()));
				if (enove.Util.RightStr(sCodigo, 1).equals("X")){
					//projeto.setOutroSubTema("");
					outrosubtemaDisable = true;
				} else {
					outrosubtemaDisable = false;
				}
			} else {
				temSubtemas = false;
				outrosubtemaDisable = false;
			}
			
		} else {
			if ((temaList != null) && (temaList.size() > 0)){
				strTema = (String) temaList.get(0).getValue();
				subtemaDisable = false;
				this.mapSubtema = facade.geralListInt(selectSubtema + strTema);
				subtemaList = mountItems(mapSubtema);
				OrdenaSelectItems.ordena(subtemaList);
				if ((subtemaList != null) && (subtemaList.size() > 0)) {
					temSubtemas = true;
					String sCodigo = facade.CodigoSubtema(Integer.valueOf((String)subtemaList.get(0).getValue()));
					if (enove.Util.RightStr(sCodigo, 1).equals("X")){
						//projeto.setOutroSubTema("");
						outrosubtemaDisable = true;
					} else {
						outrosubtemaDisable = false;
					}
				} else {
					temSubtemas = false;
					outrosubtemaDisable = false;
				}
			}
		}
	}

	public String cancela(){
		boolNovo = false;
		reset();
		return null;
	}
	
	public String geraIdSubTema(){
		String sub = "";
		for (int x=0; x<projeto.getSubtema().size(); x++){
			if (x == 0){
				sub = String.valueOf(projeto.getSubtema().get(x).getId());
			} else {
				sub = sub + " ," + String.valueOf(projeto.getSubtema().get(x).getId());
			}
		}
		if (sub.equals("")){
			return "";
		} else {
			return " and id not in (" + sub + ")";
		}
	}
	
	public void inicializa(PhaseEvent event){
		if (event.getPhaseId() == javax.faces.event.PhaseId.RENDER_RESPONSE){
			if (! event.getFacesContext().getRenderKit().getResponseStateManager().isPostback(event.getFacesContext())){
				reset();
			}
		}
	}
	
	public boolean verificaProjeto(){
		if (projeto != null){
			if (projeto.getTitulo() != null){
			if (projeto.getTitulo().length() > 200){
				enove.Util.addMessage("Título maior que 200 caracteres");
				return false;
			}
			}
			if (projeto.getDuracao() > 60){
				enove.Util.addMessage("Duração não pode ser maior que 60 meses");
				return false;
			}
			if (projeto.getProduto() != null){
			if (projeto.getProduto().length() > 300){
				enove.Util.addMessage("Descrição do produto não pode ser maior que 300 caracteres");
				return false;
			}
			}
			if (projeto.getMotivacao() != null){
			if (projeto.getMotivacao().length() > 1000) {
				enove.Util.addMessage("Motivação não pode ser maior que 1000 caracteres");
				return false;
			}
			}
			if (projeto.getOriginalidade() != null){
			if (projeto.getOriginalidade().length() > 1000){
				enove.Util.addMessage("Originalidade não pode ser maior que 1000 caracteres");
				return false;
			}
			}
			if (projeto.getAplicabilidade() != null){
			if (projeto.getAplicabilidade().length() > 1000) {
				enove.Util.addMessage("Aplicabilidade não pode ser maior que 1000 caracteres");
				return false;
			}
			}
			if (projeto.getRelevancia() != null){
			if (projeto.getRelevancia().length() > 1000){
				enove.Util.addMessage("Relevância não pode ser maior que 1000 caracteres");
				return false;
			}
			}
			if (projeto.getRazaocustos() != null){
			if (projeto.getRazaocustos().length() > 1000){
				enove.Util.addMessage("Razão de custos não pode ser maior que 1000 caracteres");
				return false;
			}
			}
			if (projeto.getPesquisascorrelatas() != null){
			if (projeto.getPesquisascorrelatas().length() > 1000){
				enove.Util.addMessage("Pesquisas relacionadas não pode ser maior que 1000 caracteres");
				return false;
			}
			}
		}
		return true;
	}
	
}
