package br.com.mfap.sgpd.XML.projeto.inic_execucao.action;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;

import javax.faces.application.FacesMessage;
import javax.faces.component.UIComponent;
import javax.faces.component.UIInput;
import javax.faces.context.FacesContext;
import javax.faces.event.ActionEvent;
import javax.faces.event.PhaseEvent;
import javax.faces.model.SelectItem;

import br.com.mfap.sgpd.XML.projeto.inic_execucao.facade.InicExecProjetoDAO;
import br.com.mfap.sgpd.XML.projeto.inic_execucao.model.InicExecProjetoModel;


public class InicExecProjetoBean {
	
	private InicExecProjetoModel campos;
    
	private String numAneel;
    private String numProjeto;
    private String nomeProjeto;
    private String tpCompart;
    private String status = "";
    
    private Date dataInicioInicial;
    private Date dataInicioFinal;
    
    private boolean editable, alteraReg;
    private boolean existeProjeto;

    private List<InicExecProjetoModel> projetosList;
    private List<SelectItem> tpCompartilhamentosList;
    
    public InicExecProjetoBean() {
        
    	this.editable = false;
    	tpCompart = "0" ;numAneel = "";
        numProjeto = "" ;nomeProjeto = "";
        
        this.campos = new InicExecProjetoModel();
        this.campos = null;
        //this.filtraProjeto();
    }
    
 //===========================================================================================================================
    
    public InicExecProjetoModel getCampos() {
        return campos;
    }

    public void setCampos(InicExecProjetoModel campos) {
        this.campos = campos;
    }
        
    public String getNumProjeto() { return numProjeto; }
    public void setNumProjeto(String numProjeto) { this.numProjeto = numProjeto; }
    
    public String getNumAneel() { return numAneel; }
    public void setNumAneel(String numAneel) { this.numAneel = numAneel; }
    
    public String getNomeProjeto() { return nomeProjeto; }
    public void setNomeProjeto(String nomeProjeto) { this.nomeProjeto = nomeProjeto; }
    
    public String getTpCompart() { return tpCompart; }
    public void setTpCompart(String tpCompart) { this.tpCompart = tpCompart; }

    public Date getDataInicioInicial() { return dataInicioInicial;}
    public void setDataInicioInicial(Date dataInicioInicial) { this.dataInicioInicial = dataInicioInicial; }
    
    public Date getDataInicioFinal() { return dataInicioFinal; }
    public void setDataInicioFinal(Date dataInicioFinal) { this.dataInicioFinal = dataInicioFinal; }
    
    public boolean isEditable(){return editable; }
    public void setEditable(boolean editable) { this.editable = editable;}

    public boolean isAlteraReg() {return alteraReg; }
    public boolean isExisteProjeto(){return existeProjeto; }
    
    public List<InicExecProjetoModel> getProjetosList() {
        return projetosList;
    }
 //===========================================================================================================================
    
    public List<SelectItem> getTpCompartilhamentosList() {
        InicExecProjetoDAO inicExecProjDAO = new InicExecProjetoDAO(campos);
        tpCompartilhamentosList = new ArrayList<SelectItem>();

        inicExecProjDAO.mtObtemTpCompartilhamento();
        tpCompartilhamentosList = inicExecProjDAO.getTpCompartList();
        return tpCompartilhamentosList;
    }    
 //===========================================================================================================================   
 
    public String save(){
    	String pg = "xml-projeto_inicio-execucao-find";
        InicExecProjetoDAO inicExecProjDAO = new InicExecProjetoDAO(campos);

        if(!inicExecProjDAO.mtVerificaInicExecProjt(campos.getId())){
            if(!inicExecProjDAO.mtIncluirInicExecProjt()){
                pg = "";
                //status ="Erro ao salvar os Dados";
            }
        }else{
            if(!inicExecProjDAO.mtAlterarInicExecProjt()){
                pg = "";
                //status ="Erro ao alterar os Dados";
            }
        }
        if(status != "") {enove.Util.addMessage(status); }
        if(pg != ""){ this.filtraProjeto(); }
        return pg;
    }
 //===========================================================================================================================   
    
    public String cancel() {
       clearView();	
       return "xml-projeto_inicio-execucao-find";
    }
 //===========================================================================================================================   
        
    public void filtraProjeto() {
    	boolean dataValida = true;
    	if(tpCompart == null) tpCompart = "0";
        int tipoCompart = Integer.parseInt(tpCompart);
        
        if(dataInicioInicial != null && dataInicioFinal != null){
        	if(validaData(dataInicioInicial, dataInicioFinal)) {
        		dataValida = true;
        	}else {
        		dataValida = false;
        	}
        }
        
        if(dataValida) {
      
        	InicExecProjetoDAO inicExecProjDAO = new InicExecProjetoDAO(campos);
            inicExecProjDAO.mtObtemListProjetos(numProjeto, numAneel, nomeProjeto, dataInicioInicial, dataInicioFinal, tipoCompart);
            this.projetosList = inicExecProjDAO.getProjetosList();
            this.existeProjeto = inicExecProjDAO.getExisteProjeto();

            this.setNumProjeto("");
            this.setNumProjeto("");
            this.setTpCompart("");
            this.setDataInicioInicial(null);
            this.setDataInicioFinal(null);		
        }        
    }
 
 //===========================================================================================================================   
 
    public void validarInteiro(FacesContext context,UIComponent toValidate, Object value) {

        String mensagem = "";
        String s = (String) value;

        try {
            Integer.parseInt(s);
        } catch (Exception e) {
            ((UIInput)toValidate).setValid(false);
            mensagem = "Erro no campo " + ((UIInput)toValidate).getId() + ": esperado valor inteiro";
            context.addMessage(toValidate.getClientId(context),
            new FacesMessage(mensagem));
        }
    }
    
 //=ToolBar==========================================================================================================================   
  
    public String edit() {	
		editable = true;
		alteraReg = true;
		return "xml-projeto_inicio-execucao-edit";
 	}
    
    public String view() {
		editable = false;
		return "xml-projeto_inicio-execucao-edit";
	}
    
    public String delete() throws Exception {
    	String pg = "xml-projeto_inicio-execucao-find";
    	InicExecProjetoDAO inicExecProjDAO = new InicExecProjetoDAO(campos);
    	
    	if(inicExecProjDAO.mtVerificaProrrogProjt(campos.getId())){
    		pg = "";
    		status="Este projeto possui prorrogações e não pode ser excluido!";
    	}else {
    		inicExecProjDAO.mtExcluirInicExecProjt();
    	}
        if(status != "") {enove.Util.addMessage(status); }
    	return pg;
	}
 //===========================================================================================================================    
    
    public boolean validaData(Date dataini, Date datafim) {
    	status = "";
    	boolean ok = true;
		if (datafim.before(dataini)) {
			ok = false;
			status ="Data Início Final menor que Data Início Inicial!!";
		}
		if(status != "") {enove.Util.addMessage(status); }
		return ok;
	}
    
 //===========================================================================================================================   
    
    public void inicializa(PhaseEvent event){
		if (event.getPhaseId() == javax.faces.event.PhaseId.RENDER_RESPONSE){
			if (! event.getFacesContext().getRenderKit().getResponseStateManager().isPostback(event.getFacesContext())){
				cancel();
			}
		}
	}
    
    private void clearView() {
    	this.campos = null;
    	this.projetosList = null;
    }
  //===========================================================================================================================  
}
