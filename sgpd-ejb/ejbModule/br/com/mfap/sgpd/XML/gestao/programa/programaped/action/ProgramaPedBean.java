package br.com.mfap.sgpd.XML.gestao.programa.programaped.action;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import javax.faces.event.PhaseEvent;
import javax.faces.model.SelectItem;

import org.jboss.seam.Component;

import enove.OrdenaSelectItems;

import br.com.mfap.sgpd.XML.gestao.programa.programaped.facade.ProgramaPedFacade;
import br.com.mfap.sgpd.XML.gestao.programa.programaped.model.*;





public class ProgramaPedBean {
	

	private boolean btSalvar;
	
	private ProgramaPedFacade facade;	
	private List<SelectItem> entidadeList;
	private List<SelectItem> temaList;
	private Map<String, ListaGeralStr> mapEntidade;
	private Map<String, ListaGeralStr> mapTema;
	private ListaGeralStr entidadeSelected;
	private ListaGeralStr temaSelected;
	private List<ProgramaPedModel> progpedList;
	private ProgramaPedModel progpedSelected;
	private String strEntidade;
	private String strTema;
	private String status = "";
	private Date dataini = null;
	private Date datafim = null;
	private String justtema;
	private String objtema;
	
	
	private Integer i = 1;	
	private String selectTema = "select a.id, a.codigo || ' - ' || a.descricao from prj_tema_pesquisa a where a.xml=1";
	private String selectEntidade = "select a.id, a.cnpj || ' - ' || a.razao_social, a.razao_social from prj_entidade a where nvl(a.numero_aneel,0) > 0";
	
	
	public ProgramaPedBean() {
		
		facade = new ProgramaPedFacade(new ProgramaPedModel());
		cancela();
		facade.proponente();
		progpedList = new ArrayList<ProgramaPedModel>();
		
	}
	
	
	
	public String getJusttema() {
		return justtema;
	}



	public void setJusttema(String justtema) {
		this.justtema = justtema;
	}



	public String getObjtema() {
		return objtema;
	}



	public void setObjtema(String objtema) {
		this.objtema = objtema;
	}



	public Date getDataini() {
		return dataini;
	}

	public void setDataini(Date dataini) {
		this.dataini = dataini;
	}

	public Date getDatafim() {
		return datafim;
	}

	public void setDatafim(Date datafim) {
		this.datafim = datafim;
	}

	public ProgramaPedFacade getFacade() {
		return facade;
	}

	public void setFacade(ProgramaPedFacade facade) {
		this.facade = facade;
	}

	public boolean isBtSalvar() {
		return btSalvar;
	}


	public void setBtSalvar(boolean btSalvar) {
		this.btSalvar = btSalvar;
	}

	public List<SelectItem> getEntidadeList() {
		return entidadeList;
	}


	public void setEntidadeList(List<SelectItem> entidadeList) {
		this.entidadeList = entidadeList;
	}


	public List<SelectItem> getTemaList() {
		return temaList;
	}


	public void setTemaList(List<SelectItem> temaList) {
		this.temaList = temaList;
	}


	public Map<String, ListaGeralStr> getMapEntidade() {
		return mapEntidade;
	}


	public void setMapEntidade(Map<String, ListaGeralStr> mapEntidade) {
		this.mapEntidade = mapEntidade;
	}


	public Map<String, ListaGeralStr> getMapTema() {
		return mapTema;
	}


	public void setMapTema(Map<String, ListaGeralStr> mapTema) {
		this.mapTema = mapTema;
	}


	public ListaGeralStr getEntidadeSelected() {
		return entidadeSelected;
	}


	public void setEntidadeSelected(ListaGeralStr entidadeSelected) {
		this.entidadeSelected = entidadeSelected;
	}


	public ListaGeralStr getTemaSelected() {
		return temaSelected;
	}

	public void setTemaSelected(ListaGeralStr temaSelected) {
		this.temaSelected = temaSelected;
	}


	public List<ProgramaPedModel> getProgpedList() {
		return progpedList;
	}


	public void setProgpedList(List<ProgramaPedModel> progpedList) {
		this.progpedList = progpedList;
	}


	public ProgramaPedModel getProgpedSelected() {
		return progpedSelected;
	}


	public void setProgpedSelected(ProgramaPedModel progpedSelected) {
		this.progpedSelected = progpedSelected;
	}


	public String getStrEntidade() {
		return strEntidade;
	}


	public void setStrEntidade(String strEntidade) {
		this.strEntidade = strEntidade;
	}


	public String getStrTema() {
		return strTema;
	}


	public void setStrTema(String strTema) {
		this.strTema = strTema;
	}


	public String getStatus() {
		return status;
	}


	public void setStatus(String status) {
		this.status = status;
	}


	public Integer getI() {
		return i;
	}


	public void setI(Integer i) {
		this.i = i;
	}


	public String getSelectTema() {
		return selectTema;
	}


	public void setSelectTema(String selectTema) {
		this.selectTema = selectTema;
	}


	public String getSelectEntidade() {
		return selectEntidade;
	}


	public void setSelectEntidade(String selectEntidade) {
		this.selectEntidade = selectEntidade;
	}
	
	//================================================================
	
	public void inicializa(PhaseEvent event){

        if (event.getPhaseId() == javax.faces.event.PhaseId.RENDER_RESPONSE){

              if (! event.getFacesContext().getRenderKit().getResponseStateManager().isPostback(event.getFacesContext())){
            	  
            	  	clearView();
                    cancela();

              }

        }

  }


	
	private void clearView() {
		
		//Campos
		dataini = null;
		datafim = null;
		justtema = "";
		objtema = "";
		strTema = "";
		strEntidade = "";
		facade.setObscomplementar("");
		
		//Modelos
		entidadeSelected = null;
		temaSelected = null;
		progpedList = null;
		progpedList = new ArrayList<ProgramaPedModel>();
		progpedSelected = null;	
		
	}



	protected List<SelectItem> mountItems(Map map){
		Iterator it = map.keySet().iterator();
		String id;
		List<SelectItem> l = new ArrayList<SelectItem>();
		while (it.hasNext()){
			id = (String) it.next();
			SelectItem se = new SelectItem(id, (String) ((ListaGeralStr) map.get(id)).getNome());
			l.add(se);
		}
		return l;
	}
	
	public String cancela() {
		
		progpedSelected = new ProgramaPedModel();
		ProgramaPedFacade facade = new ProgramaPedFacade(i);
		
		mapEntidade = facade.geralListStr(selectEntidade);
		mapTema = facade.geralListInt(selectTema);
		entidadeList = mountItems(mapEntidade);
		temaList = mountItems(mapTema);
		OrdenaSelectItems.ordena(entidadeList);
		OrdenaSelectItems.ordena(temaList);
		
		return null;
	}
	
	protected ListaGeralStr findGeral(String id, Map map){
		return (ListaGeralStr) map.get(id);
	}
	
	public void select(){}

	public String inserir(){ 
		
		entidadeSelected = findGeral(strEntidade, mapEntidade);
		temaSelected = findGeral(strTema, mapTema);
		if (entidadeSelected != null){
				ProgramaPedModel pp = new ProgramaPedModel();
				pp.setIdentidade(entidadeSelected.getId());
				pp.setNomecomposto(entidadeSelected.getNome());
				pp.setRazaosocial(entidadeSelected.getRazaosocial());
				pp.setId(i++);
				if (entidadeSelected.getStatus() != 1){
					pp.setStatus(3); //Alterado
				} else {
					pp.setStatus(1); //Novo
				}
				progpedList.add(pp);
				mapEntidade.remove(strEntidade);
				entidadeList = mountItems(mapEntidade);
				OrdenaSelectItems.ordena(entidadeList);			
		}
		if(status != "") {enove.Util.addMessage(status); }
		return null;
	}
	
	public String exclue(){ 
		
		if (progpedSelected != null){
			for (int x=0; x<progpedList.size(); x++){
				if (progpedList.get(x).getIdentidade() == progpedSelected.getIdentidade()){
					progpedList.remove(x);
					int y = 0;
					if (progpedSelected.getStatus() == 1){
						y = 1;//Novo
					} else {
						y = 2;//Excluido
					}
					ListaGeralStr teste = new ListaGeralStr();
					teste.setId(progpedSelected.getIdentidade());
					teste.setNome(progpedSelected.getNomecomposto());
					teste.setRazaosocial(progpedSelected.getRazaosocial());
					teste.setStatus(y);
					mapEntidade.put(progpedSelected.getIdentidade(), teste);//new ListaGeralStr(projpartSelected.getIdpessoa(), projpartSelected.getNome()));
					entidadeList = mountItems(mapEntidade);
					break;
				}
			}
		}		
		return null;
	}
	
	public String grava() throws Exception {
		String erro = "";

		if (justtema.length() > 0) {
			if (objtema.length() > 0) {
				if (dataini != null && datafim != null) {
					erro = validaData(dataini, datafim);

					if (erro.length() == 0) {

						erro = facade.salvar(progpedList, strTema, dataini,
								datafim, justtema, objtema);
						if (erro.length() == 0)
							enove.Util.addMessageInfo("Dados gravados");
						else
							enove.Util.addMessage(erro);
						return null;

					} else {
						enove.Util.addMessage(erro);
						return null;
					}
				} else {
					erro = "Campo Data embranco";
					enove.Util.addMessage(erro);
					return null;
				}
			} else {
				erro = "Objetivo do Tema Obrigatório";
				enove.Util.addMessageInfo(erro);
				return null;
			}
		} else {
			erro = "Justificatica do Tema Obrigatório";
			enove.Util.addMessageInfo(erro);
			return null;
		}
	}
	
	
	public static String validaData(Date dataini, Date datafim) {		 
		String erro;
		if (datafim.before(dataini)) {			
						
			erro = "Data Final menor que Data Inicial.";
			return erro;	
		}
		erro = "";
		return erro ;	
	}
	
	public Date ConvertData(String data) throws Exception {
		
		
		if (data == null || data.equals("")) {
            return null;
        }
		Date date = null;
		try{
			SimpleDateFormat format = new SimpleDateFormat("dd/MM/yyyy");
		date = (Date) format.parse(data);	
		} catch (ParseException erro) {
            throw erro;
        }
		
		return date;
		
	}
	
	
	
	
	//================================================================
	
	


}
