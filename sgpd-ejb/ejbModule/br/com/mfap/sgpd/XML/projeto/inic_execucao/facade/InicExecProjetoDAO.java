package br.com.mfap.sgpd.XML.projeto.inic_execucao.facade;

import java.math.BigDecimal;
import java.text.Format;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;

import javax.faces.application.FacesMessage;
import javax.faces.model.SelectItem;
import javax.persistence.EntityManager;
import javax.persistence.Query;

import org.jboss.seam.Component;
import org.jboss.seam.annotations.In;
import org.jboss.seam.core.FacesMessages;

import br.com.mfap.sgpd.XML.projeto.inic_execucao.model.InicExecProjetoModel;
import br.com.mfap.sgpd.usuario.model.Usuario;

public class InicExecProjetoDAO {

	private InicExecProjetoModel campos;
	private String status = "";
    private Format formatoData;
	
    private boolean existeProjeto;
    private List<InicExecProjetoModel> projetosList;
    private List<SelectItem> tpCompartList;
    
    //Mensagens de erros
	@In
	private FacesMessages facesMessages;
    
 
    public List<InicExecProjetoModel> getProjetosList() {
        return projetosList;
    }

    public List<SelectItem> getTpCompartList() {
        return tpCompartList;
    }
	
    public boolean getExisteProjeto() {
        return existeProjeto;
    }

    public Format getFormatoData() {
        return formatoData;
    }

    public void setFormatoData(Format formatoData) {
        this.formatoData = formatoData;
    }
  
//===========================================================================================================================
	
    public InicExecProjetoDAO(InicExecProjetoModel campos) {
		this.campos = campos;
		tpCompartList = new ArrayList<SelectItem>();
        formatoData = new SimpleDateFormat("dd/MM/yyyy");
		status = "";
	}
    
    protected EntityManager getEM() {
		return (EntityManager) Component.getInstance("em");
	}

//===========================================================================================================================

	public boolean mtIncluirInicExecProjt() {
		boolean acao = true;
		String sSQL;
		status = "";
		
		Usuario usuario = (Usuario)Component.getInstance("usuario");
		
		sSQL = "Insert into projeto_inicioexecucao(fkprojeto, fkid_usuario, datainicio, fktipo_compartilhamento, observacao) " +
        "Values(" + campos.getId() + "," +
        "" + usuario.getId() + "," +
        "" + enove.Util.QuotedStr(formatoData.format(campos.getDataInicio())) + "," +
        "" + campos.getId_fktipo_compartilhamento() + ", " + enove.Util.QuotedStr(campos.getObs()) + ")";
		
		try {
			EntityManager em = getEM();
			Query q = em.createNativeQuery(sSQL);
			q.executeUpdate();
		} catch (Exception e) {
			status += "Erro ao gravar dados. Tente novamente ou entre em contato com o suporte: " + e.getMessage();
			acao = false;
		}
		if (status != "") { enove.Util.addMessage(status);}
		return acao;
	}
 
//===========================================================================================================================
	
	public boolean mtAlterarInicExecProjt() {
        boolean acao = true;
        String sSQL;
        status = "";
        
    	EntityManager em = getEM();
        
        sSQL = "Update projeto_inicioexecucao set " +
        "datainicio = " + enove.Util.QuotedStr(formatoData.format(campos.getDataInicio()))+ "," +
        "fktipo_compartilhamento = " + campos.getId_fktipo_compartilhamento() + ", " +
        "observacao = "+ enove.Util.QuotedStr(campos.getObs()) + " " + 
        "Where fkprojeto = " + campos.getId();
       
        try {
			Query q = em.createNativeQuery(sSQL);
			q.executeUpdate();
        } catch (Exception e) {
        	status += "Erro ao gravar dados. Tente novamente ou entre em contato com o suporte: " + e.getMessage();
    		acao = false;
        }
        if (status != "") { enove.Util.addMessage(status);}
        return acao;
    }
	
//===========================================================================================================================
	
	public boolean mtExcluirInicExecProjt() {
        boolean acao = true;
        String sSQL;
        status = "";
        
    	EntityManager em = getEM();
        
        sSQL = "Delete From projeto_inicioexecucao"+ 
        "Where fkprojeto = " + campos.getId();
       
        try {
			Query q = em.createNativeQuery(sSQL);
			q.executeUpdate();
        } catch (Exception e) {
        	status += "Erro ao excluir os dados. Tente novamente ou entre em contato com o suporte: " + e.getMessage();
    		acao = false;
        }
        if (status != "") { enove.Util.addMessage(status);}
        return acao;
    }

//=======================================================================================================================	
    	
	public void mtObtemTpCompartilhamento() {
		String sSQL;	
		EntityManager em = getEM();
		
		SelectItem tpCompartilhamento;
		sSQL = "Select idtipo_compartilhamento, codigo || ' - ' || + Descricao as " +
				"codigo From tipo_compartilhamento";
		
		tpCompartilhamento = new SelectItem("", "");
		tpCompartList.add(tpCompartilhamento);
		
		try {
			Query q = em.createNativeQuery(sSQL);
			List<Object[]> l = q.getResultList();
			for (int x = 0; x < l.size(); x++) {
				tpCompartilhamento = new SelectItem("", "");
				if (l.get(x)[0] != null) tpCompartilhamento.setValue(((BigDecimal)l.get(x)[0]).intValue()); else tpCompartilhamento.setValue(null);
				if (l.get(x)[1] != null) tpCompartilhamento.setLabel((String)l.get(x)[1]); else tpCompartilhamento.setLabel("");
				tpCompartList.add(0, tpCompartilhamento);
			}
			Collections.reverse(tpCompartList);
			l.clear();
			l = null;
		}catch (Exception e) {
			//status += "Erro: Falha ao abrir o Banco de Dados!";
			status += "Falha ao abrir o Banco de Dados! Tente novamente ou entre em contato com o suporte: " + e.getMessage();
		}
		if(status != "") {enove.Util.addMessage(status); }
	}
 
//=======================================================================================================================		
	
	public void mtObtemListProjetos(String numProjeto ,String numAneel, String nomeProjeto, Date dataInicial,
            Date dataFinal, int tpCompartilhamento ) {
		
		String sSQL;

		InicExecProjetoModel tabela;
		EntityManager em = getEM();
		
		sSQL = "Select a.id, a.codigo_aneel, a.nome, b.datainicio,  							  " +
        "  c.codigo || '-' || c.descricao as tpcomp, b.fktipo_compartilhamento, b.observacao      " +
        "From prj_projeto a LEFT OUTER JOIN                                                   	  " +
        "  (projeto_inicioexecucao b JOIN                                                  		  " +
        "     tipo_compartilhamento c                                                      		  " +
        "     on b.FKTIPO_COMPARTILHAMENTO = c.IDTIPO_COMPARTILHAMENTO                     	      " +
        "  ) on a.id = b.fkprojeto where 1=1";

		if(numProjeto.length() > 0) sSQL += "and a.id = " + numProjeto;
		if(numAneel.length() > 0) sSQL += "and a.codigo_anee = " + numAneel;
		if(nomeProjeto.length() > 0) sSQL += "and a.nome = " + nomeProjeto;
		
		if(dataInicial != null && dataFinal == null){
			sSQL += " and b.datainicio = " + enove.Util.QuotedStr(formatoData.format(dataInicial)) + "";
		}else if(dataFinal != null && dataInicial == null){
			sSQL += " and b.datainicio = " + enove.Util.QuotedStr(formatoData.format(dataFinal)) + "";
		}else if(dataInicial != null && dataFinal != null){
			sSQL += " and b.datainicio BETWEEN " + enove.Util.QuotedStr(formatoData.format(dataInicial)) + " and " 
					+ enove.Util.QuotedStr(formatoData.format(dataFinal)) + "";
		}
		
		if(tpCompartilhamento != 0) sSQL += "and b.fktipo_compartilhamento = " + tpCompartilhamento;

		sSQL += " Order By a.id";
		
		try {
			Query q = em.createNativeQuery(sSQL);
			List<Object[]> l = q.getResultList();
			if (l.size() == 0) {
				existeProjeto = false;
			} else {
				projetosList = new ArrayList<InicExecProjetoModel>();
				for (int x = 0; x < l.size(); x++) {
					tabela = new InicExecProjetoModel();
					if(l.get(x)[0] != null) tabela.setId(((BigDecimal)l.get(x)[0]).intValue()); 
					else tabela.setId(0);
					if(l.get(x)[1]!=null) tabela.setNumAneel((String)l.get(x)[1]); 
					else tabela.setNumAneel(null);
					if(l.get(x)[2]!=null) tabela.setNome((String)l.get(x)[2]); 
					else tabela.setNome(null);
					if(l.get(x)[3] != null) tabela.setDataInicio((Date)l.get(x)[3]); 
					else tabela.setDataInicio(null);
					if(l.get(x)[4]!=null) tabela.setTpCompartilhamento((String)l.get(x)[4]); 
					else tabela.setTpCompartilhamento(null);
					if(l.get(x)[5] != null) tabela.setId_fktipo_compartilhamento(((BigDecimal)l.get(x)[5]).intValue()); 
					else tabela.setId_fktipo_compartilhamento(0);
					if(l.get(x)[6]!=null) tabela.setObs((String)l.get(x)[6]); 
					else tabela.setObs(null);
					
					projetosList.add(tabela);
				
				}	
				l.clear();
				l = null;
				existeProjeto = true;
			}
		} catch (Exception e) {
			//status += "Erro: Falha ao abrir o banco de dados!";
			status += "Falha ao abrir o Banco de Dados! Tente novamente ou entre em contato com o suporte: " + e.getMessage();
		}
		if(status != "") {enove.Util.addMessage(status); }
	}
	
//=======================================================================================================================	

	public boolean mtVerificaInicExecProjt(int idProjeto){
        boolean acao = true;
        String sSQL;

        status = "";
        EntityManager em = getEM();
        
        sSQL = "Select fkprojeto " +
               "From projeto_inicioexecucao " +
               "Where fkprojeto = "+ idProjeto ;
        
        try {
            Query q = em.createNativeQuery(sSQL);
            List<Object> l = q.getResultList();   
     		if (l.size() == 0) {
				acao = false;
			} else {
				acao = true;
			}
        } catch (Exception e) {
			acao = false;
			status += "Falha ao abrir o Banco de Dados! Tente novamente ou entre em contato com o suporte: " + e.getMessage();
		}
		if(status != "") {enove.Util.addMessage(status); }
        return acao;
	}
 
//=======================================================================================================================	

	public boolean mtVerificaProrrogProjt(int idProjeto){
		 boolean acao = true;
	     String sSQL;
	     
	     status = "";
	     EntityManager em = getEM();
	        
	     sSQL = "Select idcodprojeto " +
	            "From pd_projeto_prorrogacao " +
	            "Where idcodprojeto = "+ idProjeto ;
	     
	     try {
	    	 Query q = em.createNativeQuery(sSQL);
	         List<Object> l = q.getResultList();   
	     	 if (l.size() == 0) {
				acao = false;
			 } else {
				acao = true;
			}
	     } catch (Exception e) {
				acao = false;
				status += "Falha ao abrir o Banco de Dados! Tente novamente ou entre em contato com o suporte: " + e.getMessage();
		 }
		 if(status != "") {enove.Util.addMessage(status); }
	     return acao;
	}
}
