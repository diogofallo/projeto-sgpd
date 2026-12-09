package br.com.mfap.sgpd.XML.gestao.mov_financeira.facade;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.Query;

import org.jboss.seam.Component;

import br.com.mfap.sgpd.usuario.model.Usuario;
import br.com.mfap.sgpd.XML.gestao.mov_financeira.model.MovFinanceiraCCPDModel;
/**
*
* @author diogo
*/

public class MovFinancCcpdDAO {
	
	private MovFinanceiraCCPDModel campos;
	private String status;
	private int mesRef, anoRef;
	

 //===========================================================================================================================
    public MovFinancCcpdDAO(MovFinanceiraCCPDModel campos) {
        this.campos = campos;
        status = "";
    }
    
    protected EntityManager getEM() {
		return (EntityManager) Component.getInstance("em");
	}

 //===========================================================================================================================
    
    public boolean mtIncluirMovFinancCcpd() {
    	
    	
    	boolean acao = true;
    	Usuario usuario = (Usuario)Component.getInstance("usuario");
    	
    	String sSQL;
        
        mesRef = campos.getMesref();
        anoRef = campos.getAnoref();

        sSQL = "Insert into mfccpd(id_usuario,           			   " +
                "mes_ref, ano_ref, vlr_rol_mesref, vlr_fndct_mesref,           " +
                "vlr_mme_mesref,vlr_aneel_mesref, sld_mesant_mesref,           " +
                "lanc_aneel_mesref219, lanc_aneel_mesref316, vlr_selic_mesref, " +
                "sld_totped_mesref, observacao) " +
                "Values(" + usuario.getId() + "," +
                + mesRef + "," +
                + anoRef + "," +
                + campos.getVlr_rol_mesref() + "," +
                + campos.getVlr_fndct_mesref() + "," +
                + campos.getVlr_mme_mesref() + "," +
                + campos.getVlr_aneel_mesref() + "," +
                + campos.getSld_mesant_mesref() + "," +
                + campos.getLanc_aneel_mesref219() + "," +
                + campos.getLanc_aneel_mesref316() + "," +
                + campos.getVlr_selic_mesref() + "," +
                + campos.getVlr_totped_mesref() + "," +
        		enove.Util.QuotedStr(campos.getObs()) + ")";
        
        try{
        	EntityManager em = getEM();
    		Query q = em.createNativeQuery(sSQL);
    		q.executeUpdate();
        }catch (Exception e) {
        	status += "Erro ao gravar dados. Tente novamente ou entre em contato com o suporte: " + e.getMessage();
            acao = false;
        }
        if(status != "") {enove.Util.addMessage(status); }
        return acao;
    }
//===========================================================================================================================
 
    public boolean mtAlteraMovFinancCcpd() {
        boolean acao = true;
        String sSQL;
         
        mesRef = campos.getMesref();
        anoRef = campos.getAnoref();

        sSQL = "Update mfccpd set " +
                    "vlr_rol_mesref = " + campos.getVlr_rol_mesref() + ",               " +
                    "vlr_fndct_mesref = " + campos.getVlr_fndct_mesref() + ",           " +
                    "vlr_mme_mesref = " + campos.getVlr_mme_mesref() + ",               " +
                    "vlr_aneel_mesref = " + campos.getVlr_aneel_mesref() + ",           " +
                    "sld_mesant_mesref = " + campos.getSld_mesant_mesref() + ",         " +
                    "lanc_aneel_mesref219 = " + campos.getLanc_aneel_mesref219() + ",   " +
                    "lanc_aneel_mesref316 = " + campos.getLanc_aneel_mesref316() + ",   " +
                    "vlr_selic_mesref = " + campos.getVlr_selic_mesref() + ",           " +
                    "sld_totped_mesref = " + campos.getVlr_totped_mesref() + ",         " +
                    "observacao = " + enove.Util.QuotedStr(campos.getObs()) + " " +
               "Where mes_ref = " + mesRef + " And ano_ref = " + anoRef;
        
        try{
        	EntityManager em = getEM();
    		Query q = em.createNativeQuery(sSQL);
    		q.executeUpdate();
    		//status += "Dados alterados com sucesso ";
    		//enove.Util.addMessageInfo("status");
    		
        }catch (Exception e) {
            status += "Erro ao gravar dados. Tente novamente ou entre em contato com o suporte: " + e.getMessage();
            acao = false;
        }
        if(status != "") {enove.Util.addMessage(status); }
        return acao;
    }
    
 //===========================================================================================================================
    
    public boolean mtExcluirMovFinancCcpd() {
        boolean acao = true;
        String sSQL;
        status = "";
        
    	EntityManager em = getEM();
        
    	mesRef = campos.getMesref();
        anoRef = campos.getAnoref();
    	
    	
        sSQL = "Delete From mfccpd			       " + 
        	   "Where mes_ref = " + mesRef + " And " +
               "ano_ref = " + anoRef + "		   ";
       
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
    
    
 //===========================================================================================================================   
    public boolean mtBuscaMovFinancCcpd() {
        boolean acao = true;
        String sSQL;
        EntityManager em = getEM();	
       
        mesRef = campos.getMesref();
        anoRef = campos.getAnoref();

        sSQL = "Select idmfccpd, vlr_rol_mesref, vlr_fndct_mesref, 			  " +
               "vlr_mme_mesref, vlr_aneel_mesref, sld_mesant_mesref,          " +
               "lanc_aneel_mesref219, lanc_aneel_mesref316, vlr_selic_mesref, " +
               "sld_totped_mesref, observacao                                 " +
               "From mfccpd                                                   " +
               "Where mes_ref = " + mesRef + " And               			  " +
               "ano_ref = " + anoRef + "";
        
        Query q = em.createNativeQuery(sSQL);
        List<Object[]> l = q.getResultList();  
        
        if(l.size() != 0) { 
        	acao = true;
        	for(int x = 0; x < l.size(); x++){
        		if (l.get(x)[0] != null) campos.setId(((BigDecimal)l.get(x)[0]).intValue()); else campos.setId(0);
        		if (l.get(x)[1] != null) campos.setVlr_rol_mesref(((BigDecimal)l.get(x)[1]).doubleValue()); else campos.setVlr_rol_mesref(0);
        		if (l.get(x)[2] != null) campos.setVlr_fndct_mesref(((BigDecimal)l.get(x)[2]).doubleValue()); else campos.setVlr_fndct_mesref(0);
        		if (l.get(x)[3] != null) campos.setVlr_mme_mesref(((BigDecimal)l.get(x)[3]).doubleValue()); else campos.setVlr_mme_mesref(0);
        		if (l.get(x)[4] != null) campos.setVlr_aneel_mesref(((BigDecimal)l.get(x)[4]).doubleValue()); else campos.setVlr_aneel_mesref(0);
        		if (l.get(x)[5] != null) campos.setSld_mesant_mesref(((BigDecimal)l.get(x)[5]).doubleValue()); else campos.setSld_mesant_mesref(0);
        		if (l.get(x)[6] != null) campos.setLanc_aneel_mesref219(((BigDecimal)l.get(x)[6]).doubleValue()); else campos.setLanc_aneel_mesref219(0);
        		if (l.get(x)[7] != null) campos.setLanc_aneel_mesref316(((BigDecimal)l.get(x)[7]).doubleValue()); else campos.setLanc_aneel_mesref316(0);
        		if (l.get(x)[8] != null) campos.setVlr_selic_mesref(((BigDecimal)l.get(x)[8]).doubleValue()); else campos.setVlr_selic_mesref(0);
        		if (l.get(x)[9] != null) campos.setVlr_totped_mesref(((BigDecimal)l.get(x)[9]).doubleValue()); else campos.setVlr_totped_mesref(0);
        		if (l.get(x)[10] != null) campos.setObs((String)l.get(x)[10]); else campos.setObs(null);
        	}
        }else {
        	acao = false;
        }
        return acao;
    }
 //==============================================================================================================================================
    
    public boolean mtObtemCodigoEmpresa(){
    	boolean acao = true;
    	String sSQL;

    	EntityManager em = getEM();	
    	sSQL = "Select a.numero_aneel From prj_entidade a, parametros b " +
    		   "Where a.id = b.fk_entidade_proprietaria";
    	
    	Query q = em.createNativeQuery(sSQL);
        List<Object> l = q.getResultList();        
        
        if(l.size() != 0) {
        	
        	acao = true;
        	for(int x = 0; x < l.size(); x++){        		
        		if (l.get(x) != null) {
        			campos.setCod_empresa((String)l.get(x));
        		} else campos.setCod_empresa(null);
        	}
        }else {
        	acao = false;
        }
        return acao;
    }

 //==============================================================================================================================================
    
    public boolean mtVerificaMovFinancCcpdExistent() {
    	 boolean acao;
         String sSQL;
         
         EntityManager em = getEM();	
         
         mesRef = campos.getMesref();
         anoRef = campos.getAnoref();

         sSQL = "Select idmfccpd From mfccpd         " +
                "Where mes_ref = " + mesRef + " And  " +
                "ano_ref = " + anoRef;
         
         Query q = em.createNativeQuery(sSQL);
         List<Object> l = q.getResultList();   
         
         if(l.size() != 0) { 
        	acao = false;
         }else {
         	acao = true;
         }
         return acao;
    }
 
 //==============================================================================================================================================
 //Lista movimentação financeira 
    public List<MovFinanceiraCCPDModel> listaMovFinanc(int anoRef) {
    	
    	List<MovFinanceiraCCPDModel> movFinancList = new ArrayList<MovFinanceiraCCPDModel>(); 
    	
    	try {
    		String sSQL;
    		EntityManager em = getEM();
    		
    		sSQL = "Select idmfccpd, mes_ref, ano_ref 	 " +
    			   "From mfccpd 						 " +
    			   "Where ano_ref = " + anoRef + "		 " +
    			   "Order by ano_ref,mes_ref ";
    		
    		Query q = em.createNativeQuery(sSQL);
			List<Object[]> l = q.getResultList();
			try {
				for (int x = 0; x < l.size(); x++) {
					MovFinanceiraCCPDModel tabela = new MovFinanceiraCCPDModel();
					if (l.get(x)[0] != null) tabela.setId(((BigDecimal)l.get(x)[0]).intValue()); 
						else campos.setId(0);
					if (l.get(x)[1] != null) tabela.setMesref(((BigDecimal)l.get(x)[1]).intValue()); 
						else campos.setMesref(0);
	        		if (l.get(x)[2] != null) tabela.setAnoref(((BigDecimal)l.get(x)[2]).intValue()); 
	        			else campos.setAnoref(0);
					
					movFinancList.add(tabela);
				}
			} catch (Exception e) {
				status += "Erro: Falha ao abrir o banco de dados!";
				return new ArrayList<MovFinanceiraCCPDModel>();
			} finally {
				l.clear();
				l = null;
			}
    	}catch (Exception e) {
    		status += "Erro: Falha ao abrir o banco de dados!";
    		return new ArrayList<MovFinanceiraCCPDModel>();
		}
    	if(status != "") {enove.Util.addMessage(status); }
    	return movFinancList;
    }
}
