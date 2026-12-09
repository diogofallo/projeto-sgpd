package br.com.mfap.sgpd.XML.projeto.prorrogacao.action;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import javax.faces.event.PhaseEvent;
import javax.faces.model.SelectItem;

import org.jboss.seam.Component;

import enove.OrdenaSelectItems;

import br.com.mfap.sgpd.XML.gestao.mov_financeira.facade.MovFinancCcpdDAO;
import br.com.mfap.sgpd.XML.gestao.mov_financeira.model.MovFinanceiraCCPDModel;
import br.com.mfap.sgpd.XML.projeto.prorrogacao.facade.PdProjetoProrrogacaoDAO;
import br.com.mfap.sgpd.XML.projeto.prorrogacao.model.PdProjetoProrrogacaoModel;
import br.com.mfap.sgpd.XML.projeto.prorrogacao.model.ProjetosDuracaoModel;
import br.com.mfap.sgpd.prj.projeto.model.PrjProjeto;
import br.com.mfap.sgpd.template.GenericAction;

public class PdProjetoProrrogacaoBean{
	
	private PdProjetoProrrogacaoModel campos;
	
	private String idProjeto;
	private String status = "";
	
	private boolean editable, alteraReg;
	private boolean abilitaXML;
	
	private List<PdProjetoProrrogacaoModel> resultListDuracao;
	private List<SelectItem> mesDuracao;
	
	public String getIdProjeto() {
		return idProjeto;
	}

	public void setIdProjeto(String idProjeto) {
		this.idProjeto = idProjeto;
	}
	
	public PdProjetoProrrogacaoBean() {
		this.campos = new PdProjetoProrrogacaoModel();
		PrjProjeto prj = (PrjProjeto)Component.getInstance("prj.ativo");
		idProjeto = String.valueOf(prj.getId());
		
		this.findDuracao();
	}
	
	public PdProjetoProrrogacaoModel getCampos() {
		return campos;
	}
	
	public void setCampos(PdProjetoProrrogacaoModel campos) {
		this.campos = campos;
	}
		
	public List<PdProjetoProrrogacaoModel> getResultListDuracao() {
		return resultListDuracao;
	}

	public void setResultListDuracao(List<PdProjetoProrrogacaoModel> resultListDuracao) {
		this.resultListDuracao = resultListDuracao;
	}

	public List<SelectItem> getMesDuracao() {
        return mesDuracao;
    }

    public void setMesDuracao(List<SelectItem> mesDuracao) {
        this.mesDuracao = mesDuracao;
    }
	
    public boolean isEditable(){return editable; }
    public void setEditable(boolean editable) { this.editable = editable;}

    public boolean isAlteraReg() {return alteraReg; }
    public boolean isAbilitaXML() { return abilitaXML; }
  //=========================================================================================================================== 
	
	public String save() {
		String pg = "pd-projeto-prorrogacao-find";
		PdProjetoProrrogacaoDAO facade = new PdProjetoProrrogacaoDAO(campos);
		
		if(campos.getNovaDuracao() <= campos.getDuracaoAtual()){
			pg = "";
			status = "Nova Duração não pode ser menor ou igual a duração atual...";
		}else if (alteraReg == false) {
				if(!facade.mtIncluiProjtProrrogacao()){
					pg = "";
				}
			}else {
				if(!facade.mtAlteraProjtProrrogacao()){
					pg = "";
				}	
			}
		if(status != "") {enove.Util.addMessage(status); }
		return pg;
	}
	
  //===========================================================================================================================
	
	public void findDuracao(){
		PdProjetoProrrogacaoDAO facade = new PdProjetoProrrogacaoDAO(campos);
		facade.setIdProjeto(idProjeto);
		
		facade.listaDuracaoProjeto();
		resultListDuracao = facade.getDuracaoProjetoList();
		
		if(resultListDuracao.size() != 0 ){
			facade.setExisteProrrogacao(true);			
		}else {
			facade.setExisteProrrogacao(false);
		}
	}
	
	//Método q abilita a combo mês de duração
	public void abilitaComboMes(){
		mesDuracao = new ArrayList<SelectItem>();
		listaMesDuracao();
	}
	
	public String listaMesDuracao(){
		SelectItem mes;
		
		try{
			for (int x = 1; x < 61; x++) {
				Integer aux = x;
				
				mes = new SelectItem("", "");
				mes.setValue(x);
				mes.setLabel(aux.toString());
				
				mesDuracao.add(mes);
			}
		} catch(Exception er) {
			
		}
		return null;
	}
  //===========================================================================================================================	
  //=ToolBar==========================================================================================================================   
    
    public String add() {
    	
    	PdProjetoProrrogacaoDAO facade = new PdProjetoProrrogacaoDAO(campos);
    	facade.setIdProjeto(idProjeto);
    	
    	alteraReg = false;
    	this.abilitaComboMes();
    	facade.mtObtemNovaProrrogacao();
    	return "pd-projeto-prorrogacao-edit";
    }
    
    public String edit() {
    	
    	PdProjetoProrrogacaoDAO facade = new PdProjetoProrrogacaoDAO(campos);
    	facade.setIdProjeto(idProjeto);
    	
    	alteraReg = true;
    	this.abilitaComboMes();
    	facade.mtObtemProrrogacao();
    	return "pd-projeto-prorrogacao-edit";
 	}
    
    public String view() {
    	
		return "pd-projeto-prorrogacao-edit";
	}
    
    public String delete() throws Exception {
    	String pg = "pd-projeto-prorrogacao-find";
    	
    	return pg;
	}

//===========================================================================================================================
	
	
	public String cancel() {
		clearView();
		return "pd-projeto-prorrogacao-find";
	}
	
	public void inicializa(PhaseEvent event){
		if (event.getPhaseId() == javax.faces.event.PhaseId.RENDER_RESPONSE){
			if (!event.getFacesContext().getRenderKit().getResponseStateManager().isPostback(event.getFacesContext())){
//				cancel();
				findDuracao();
			}
		}
	}
    
    private void clearView() {	
    	//idProjeto = "";
    	
    	this.campos = null;
    	//resultListDuracao = null;
    	//findDuracao();
    }
    
    public void select() { }
  //===========================================================================================================================
}
