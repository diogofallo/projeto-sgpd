package br.com.mfap.sgpd.XML.gestao.mov_financeira.action;


import java.util.List;
import java.util.ArrayList;

import javax.faces.application.FacesMessage;
import javax.faces.event.PhaseEvent;
import javax.faces.model.SelectItem;

import org.jboss.seam.Component;
import org.jboss.seam.annotations.In;
import org.jboss.seam.core.FacesMessages;

import br.com.mfap.sgpd.menu.model.Menu;
import br.com.mfap.sgpd.usuario.model.Usuario;
import br.com.mfap.sgpd.grupopermissao.model.GrupoPermissao;
import br.com.mfap.sgpd.XML.gestao.mov_financeira.facade.MovFinancCcpdDAO;
import br.com.mfap.sgpd.XML.gestao.mov_financeira.model.MovFinanceiraCCPDModel;
import br.com.mfap.sgpd.XML.projeto.inic_execucao.facade.InicExecProjetoDAO;
import br.com.mfap.sgpd.XML.projeto.inic_execucao.model.InicExecProjetoModel;
import br.com.mfap.sgpd.XML.projeto.prorrogacao.facade.PdProjetoProrrogacaoDAO;
import br.com.mfap.sgpd.XML.projeto.prorrogacao.model.ProjetosDuracaoModel;

public class MovFinancCcpdBean {
	
	//Mensagens de erros
	@In
	private FacesMessages facesMessages;
	
    private MovFinanceiraCCPDModel campos;
	
    private String stringMesRef;
    private String stringAnoRef;
    private String status = "";
    
    //private GrupoPermissao gp;
    
    
    private boolean bt_Xml; 
    private boolean editable, alteraReg;
    private boolean abilitaMesAno;
    private boolean existeMovimentacao;
    
    private String inserir;
    
    private List<MovFinanceiraCCPDModel> resultListMfccpd;
    
    private List<SelectItem> mesRef;
    private List<SelectItem> anoRef;

    public MovFinancCcpdBean() {
    	MovFinancCcpdDAO mfcdao = new MovFinancCcpdDAO(campos);
        this.campos = null;
        
        this.editable = false;
        stringMesRef = null;
        stringAnoRef = null;
        
        mesRef = new ArrayList<SelectItem>();
        anoRef = new ArrayList<SelectItem>();
        listaMesRef();
        listaAnoRef();
        //findMovimentFinanc();
    }
    
 //===========================================================================================================================
    
    public MovFinanceiraCCPDModel getCampos() {
        return campos;
    }

    public void setCampos(MovFinanceiraCCPDModel campos) {
        this.campos = campos;
    }
    
    public String getStringAnoRef() {
        return stringAnoRef;
    }

    public void setStringAnoRef(String stringAnoRef) {
        this.stringAnoRef = stringAnoRef;
    }

    public String getInserir() {
        return inserir;
    }

    public void setInserir(String inserir) {
        this.inserir = inserir;
    }
   
    public String getStringMesRef() {
        return stringMesRef;
    }

    public void setStringMesRef(String stringMesRef) {
        this.stringMesRef = stringMesRef;
    }
    
    
    public List<SelectItem> getMesRef() {
		return mesRef;
	}

	public void setMesRef(List<SelectItem> mesRef) {
		this.mesRef = mesRef;
	}

	public List<SelectItem> getAnoRef() {
		return anoRef;
	}

	public void setAnoRef(List<SelectItem> anoRef) {
		this.anoRef = anoRef;
	}
    
	public List<MovFinanceiraCCPDModel> getResultListMfccpd() {
		return resultListMfccpd;
	}

	public void setResultListMfccpd(List<MovFinanceiraCCPDModel> resultListMfccpd) {
		this.resultListMfccpd = resultListMfccpd;
	}
	
    public boolean isBt_Xml() {return bt_Xml; }
    
    public boolean isEditable(){return editable; }
    public void setEditable(boolean editable) { this.editable = editable;}
    
    public boolean isAlteraReg() { return alteraReg;}
    public boolean isAbilitaMesAno() { return abilitaMesAno; }
    public boolean isExisteMovimentacao(){return existeMovimentacao; }

//===========================================================================================================================  

    public void findMovimentFinanc(){
    	//campos = new MovFinanceiraCCPDModel();
    	int ano = Integer.parseInt(stringAnoRef);
    	
    	
    	MovFinancCcpdDAO mfcdao = new MovFinancCcpdDAO(campos);
    	resultListMfccpd = mfcdao.listaMovFinanc(ano);
    }
//===========================================================================================================================  
    
    public String listaMesRef(){
		SelectItem mes;
		
		try{
			for (int x = 1; x < 13; x++) {
				Integer aux = x;
				
				mes = new SelectItem("", "");
				mes.setValue(x);
				mes.setLabel(aux.toString());
				
				mesRef.add(mes);
			}
		} catch(Exception er) {
			
		}
		return null;
	}
 
 //================================================================================================================================
    
    public String listaAnoRef(){
		SelectItem ano;
		
		try{
			for (int x = 2000; x < 2051; x++) {
				Integer aux = x;
				
				ano = new SelectItem("", "");
				ano.setValue(x);
				ano.setLabel(aux.toString());
				
				anoRef.add(ano);
			}
		} catch(Exception er) {
			
		}
		return null;
	}
 
 //================================================================================================================================ 
 //=ToolBar==========================================================================================================================   
       
    public String add() {
    	
    	String pg = "gestped-movfinanc-edit";
    	
    	this.campos = new MovFinanceiraCCPDModel();
    	MovFinancCcpdDAO mfcdao = new MovFinancCcpdDAO(campos);
        status = "";
        if(mfcdao.mtObtemCodigoEmpresa()) {
        	editable = true;
        	alteraReg = false;
            abilitaMesAno = true;        	
        }else {
        	pg = "";
        	status = "Não há empresa cadastrada!";  
        }
        if(status != "") {enove.Util.addMessage(status); }
        return pg;
    }
    
    public String edit() {
    	MovFinancCcpdDAO mfcdao = new MovFinancCcpdDAO(campos);
    	mfcdao.mtBuscaMovFinancCcpd();
    	
		editable = true;
		alteraReg = true;
		abilitaMesAno = false;
		mfcdao.mtObtemCodigoEmpresa();
		return "gestped-movfinanc-edit";
 	}
    
    public String view() {
    	MovFinancCcpdDAO mfcdao = new MovFinancCcpdDAO(campos);
    	mfcdao.mtBuscaMovFinancCcpd();
    	
		editable = false;
		mfcdao.mtObtemCodigoEmpresa();
		return "gestped-movfinanc-edit";
	}
    
    public String delete() throws Exception {
    	String pg = "gestped-movfinanc";
    	MovFinancCcpdDAO mfcdao = new MovFinancCcpdDAO(campos);
    	
    	if(!mfcdao.mtExcluirMovFinancCcpd()){
    		pg = "";
    	}else {
    		this.findMovimentFinanc();
    	}
    	return pg;
	}

//===========================================================================================================================
    
    public String save() {
    	String pg = "gestped-movfinanc";
    	MovFinancCcpdDAO mfcdao = new MovFinancCcpdDAO(campos);
    	
    	if (alteraReg == false) {
            if(mfcdao.mtVerificaMovFinancCcpdExistent()){
                if(!mfcdao.mtIncluirMovFinancCcpd()){
                	pg = "";
                }else {
                	this.findMovimentFinanc();
                }
            }else {
            	pg = "";
            	status = "Movimentação Financeira das Contas Contábeis P&D já Lançada no Mês-Ano/Rêf : " +
                 "" + campos.getMesref() + "/" + campos.getAnoref() + " !!";
            }
        } else {
            if(!mfcdao.mtAlteraMovFinancCcpd()){
            	pg = "";
            }
        }
    	if(pg.equals("gestped-movfinanc")){
        	//enove.Util.addMessageInfo("form1", "Deu tudo certo");
   		
         	this.cancel();
        }else {
        	enove.Util.addMessage(status);
        }
    	return pg;
    }
  
//=========================================================================================================================== 
    
    public String cancel() {
        clearView();	
        return "gestped-movfinanc";
    }
    
    private void clearView() {
    	//stringAnoRef = "";
    	this.campos = null;
    	this.resultListMfccpd = null;
    }
    
    public void inicializa(PhaseEvent event){
		if (event.getPhaseId() == javax.faces.event.PhaseId.RENDER_RESPONSE){
			if (!event.getFacesContext().getRenderKit().getResponseStateManager().isPostback(event.getFacesContext())){
				cancel();
			}
		}
	} 
}
