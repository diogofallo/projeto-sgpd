package br.com.mfap.sgpd.XML.projeto.prorrogacao.facade;



import java.math.BigDecimal;
import java.text.Format;
import java.text.SimpleDateFormat;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.faces.model.SelectItem;
import javax.persistence.EntityManager;
import javax.persistence.Query;

import org.jboss.seam.Component;

import br.com.mfap.sgpd.XML.projeto.inic_execucao.model.InicExecProjetoModel;
import br.com.mfap.sgpd.XML.projeto.prorrogacao.model.PdProjetoProrrogacaoModel;
import br.com.mfap.sgpd.XML.projeto.prorrogacao.model.ProjetosDuracaoModel;
import br.com.mfap.sgpd.usuario.model.Usuario;

public class PdProjetoProrrogacaoDAO {
	
	private PdProjetoProrrogacaoModel campos;
	
	private String status = "";
	private String idProjeto;
	
	private Format formatoData;
	private boolean existeProrrogacao;
	
	private List<PdProjetoProrrogacaoModel> duracaoProjetoList; 

	public String getIdProjeto() {
		return idProjeto;
	}

	public void setIdProjeto(String idProjeto) {
		this.idProjeto = idProjeto;
	}
	
	 public List<PdProjetoProrrogacaoModel> getDuracaoProjetoList() {
	        return duracaoProjetoList;
	 }
	
	public PdProjetoProrrogacaoDAO(PdProjetoProrrogacaoModel campos) {
		this.campos = campos;
		formatoData = new SimpleDateFormat("dd/MM/yyyy");
		status = "";
	}
    
    protected EntityManager getEM() {
		return (EntityManager) Component.getInstance("em");
	}
    	
	public boolean getExisteProrrogacao() { return existeProrrogacao; }
	public void setExisteProrrogacao(boolean existeProrrogacao) {
		this.existeProrrogacao = existeProrrogacao;
	}
    
  //===========================================================================================================================
    
	public List<SelectItem> listaProjetos(){
		List<SelectItem> projetoList = new ArrayList<SelectItem>();

		try {
			String sSQL;	
			EntityManager em = getEM();
			
			sSQL = "Select a.id, a.id || ' - ' || a.nome as projeto " +
				   "From prj_projeto a, 							" +
				   "projeto_inicioexecucao b 						" +
				   "Where a.id = b.fkprojeto 						" +
				   "Order By a.id									";
			
			Query q = em.createNativeQuery(sSQL);
			List<Object[]> l = q.getResultList();
			try {
				for (int x = 0; x < l.size(); x++) {
					SelectItem seg = new SelectItem("", "");
					if (l.get(x)[0] != null) seg.setValue(((BigDecimal)l.get(x)[0]).intValue()); else seg.setValue(null);
					if (l.get(x)[1] != null) seg.setLabel((String)l.get(x)[1]); else seg.setLabel("");
					
					projetoList.add(seg);
				}
			} catch (Exception e) {
				System.out.println(e.toString());
				return new ArrayList<SelectItem>();
			} finally {
				l.clear();
				l = null;
			}
		}catch (Exception e) {
			status += "Erro: Falha ao abrir o Banco de Dados!";
			return new ArrayList<SelectItem>();
		}
		if(status != "") {enove.Util.addMessage(status); }
    	return projetoList;
    }
  //===========================================================================================================================
    public List<PdProjetoProrrogacaoModel> listaDuracaoProjeto() {
    	
    	duracaoProjetoList = new ArrayList<PdProjetoProrrogacaoModel>(); 
    	
    	int cont = 0;
    	try {
    		String sSQL;
    		EntityManager em = getEM();
    		int id_projeto = 0;
    		
    		
    		if(idProjeto == null){
    			id_projeto = campos.getId();
    		}else {
    			id_projeto = Integer.parseInt(idProjeto);
    		}
    		sSQL = "Select datalt, novaduracao 		          " +
		   	   	   "From pd_projeto_prorrogacao 	   	      " +
		   	   	   "Where idcodprojeto = " + id_projeto +
		   	   	   "Order By datalt 				          ";
    		
    		Query q = em.createNativeQuery(sSQL);
			List<Object[]> l = q.getResultList();
			try {
				for (int x = 0; x < l.size(); x++) {
					PdProjetoProrrogacaoModel tabela = new PdProjetoProrrogacaoModel();
					tabela.setId(cont);
					if(l.get(x)[0] != null) tabela.setDataCad((Date)l.get(x)[0]); 
					else tabela.setDataCad(null);
					if(l.get(x)[1] != null) tabela.setDuracao(((BigDecimal)l.get(x)[1]).intValue()); 
					else tabela.setDuracao(0);
					
					duracaoProjetoList.add(tabela);
					cont ++;
				}
			} catch (Exception e) {
				status += "Erro: Falha ao abrir o banco de dados!";
				return new ArrayList<PdProjetoProrrogacaoModel>();
			} finally {
				l.clear();
				l = null;
			}
    	}catch (Exception e) {
    		status += "Erro: Falha ao abrir o banco de dados!";
    		return new ArrayList<PdProjetoProrrogacaoModel>();
		}
    	if(status != "") {enove.Util.addMessage(status); }
    	return duracaoProjetoList;
    }
    
  //===========================================================================================================================  
  //Método que obtém uma nova prorrogação !!!  
    public void mtObtemNovaProrrogacao(){
    	try {
    		String sSQL = "";
        	EntityManager em = getEM();
        	int id_projeto = Integer.parseInt(idProjeto);
        	
        	if(!existeProrrogacao){
 			   sSQL="Select a.id, a.nome, a.duracao ,b.datainicio " +
 			   		"From prj_projeto a, projeto_inicioexecucao b " +
 			   		"Where a.id = b.fkprojeto and			      " +
 			   		"b.fkprojeto = " + id_projeto +
 			   		" Order By b.fkprojeto";
     		}else{    			
     		   
     		   sSQL="Select *											 	  " +
     		   		"From ( Select a.id, a.nome, b.novaduracao ,              " +
     		   		"		c.datainicio, b.datalt 							  " +
     		   		"		From prj_projeto a, 							  " +
     		   		"		pd_projeto_prorrogacao b,					      " +
     		   		" 	    projeto_inicioexecucao c                 		  " +
     		   		"		Where a.id = b.idcodprojeto and                   " +
     		   		"       a.id = c.fkprojeto and                            " +
     		   		"       b.idcodprojeto = " + id_projeto +
     		   		"		order by b.datalt Desc, b.novaduracao Desc 		  " +
     		   		"	  )												 	  " +
     		   		"Where ROWNUM  = 1";
     		}
        	
        	Query q = em.createNativeQuery(sSQL);
			List<Object[]> l = q.getResultList();
			
			if(l.size() != 0) { 
				try {
					for (int x = 0; x < l.size(); x++) {
						if(l.get(x)[0] != null) campos.setId(((BigDecimal)l.get(x)[0]).intValue()); 
						else campos.setId(0);
						if(l.get(x)[1]!=null) campos.setNomeProjeto((String)l.get(x)[1]); 
						else campos.setNomeProjeto(null);
						if(l.get(x)[2] != null) campos.setDuracaoAtual(((BigDecimal)l.get(x)[2]).intValue()); 
						else campos.setDuracaoAtual(0);
						if(l.get(x)[3] != null) campos.setDataIncio((Date)l.get(x)[3]); 
						else campos.setDataIncio(null);

						if(existeProrrogacao){
							if(l.get(x)[4] != null) campos.setDataIncio((Date)l.get(x)[4]); 
							else campos.setDataIncio(null);
							if(l.get(x)[4] != null) campos.setDataAlt((Date)l.get(x)[4]); 
							else campos.setDataAlt(null);	
						}
					}
				} catch (Exception e) {
					status += "Erro: Falha ao abrir o Banco de Dados!";
				} finally {
					l.clear();
					l = null;
				}
			}
    	}catch (Exception e) {
    		status += "Erro: Falha ao abrir o Banco de Dados!";
		}
    	if (status != "") { enove.Util.addMessage(status);}
    }
    
  //===========================================================================================================================    
  //Método que altera uma prorrogação já existente!!!    
    public void mtObtemProrrogacao(){
    	
    	try {
    		String sSQL = "";
        	EntityManager em = getEM();
        	int id_projeto = Integer.parseInt(idProjeto);
        	
        	 //sSQL="Select a.id, a.nome 							 " +
        	 //	  "From prj_projeto a  Where a.id = " + id_projeto +
		   	 //	  " Order By  a.id						         ";
        	 
        	 
        	 sSQL="Select *											 	  " +
		   		"From ( Select a.id, a.nome, b.novaduracao                " +
		   		"		From prj_projeto a, 							  " +
		   		"		pd_projeto_prorrogacao b					      " +
		   		"		Where a.id = b.idcodprojeto and                   " +
		   		"       b.idcodprojeto = " + id_projeto +
		   		"		order by b.novaduracao Desc 		  			  " +
		   		"	  )												 	  " +
		   		"Where ROWNUM  = 1"; 
        	 
         	Query q = em.createNativeQuery(sSQL);
			List<Object[]> l = q.getResultList();

			if(l.size() != 0) { 
				try {
					for (int x = 0; x < l.size(); x++) {
						if(l.get(x)[0] != null) campos.setId(((BigDecimal)l.get(x)[0]).intValue()); 
						else campos.setId(0);
						if(l.get(x)[1]!=null) campos.setNomeProjeto((String)l.get(x)[1]);
						else campos.setNomeProjeto(null);
						if(l.get(x)[2] != null) campos.setDuracaoAtual(((BigDecimal)l.get(x)[2]).intValue()); 
						else campos.setDuracaoAtual(0);
						
						campos.setDataIncio(campos.getDataCad());
						campos.setDuracaoAtual(campos.getDuracao());
					}
				} catch (Exception e) {
					status += "Erro: Falha ao abrir o Banco de Dados!";
				} finally {
					l.clear();
					l = null;
				}
			}
			
    	}catch (Exception e) {
    		status += "Erro: Falha ao abrir o Banco de Dados!";
		}
    }
  //===========================================================================================================================     
    
    public boolean mtIncluiProjtProrrogacao() {
    	boolean acao = true;
    	String sSQL;
		status = "";
		
		Usuario usuario = (Usuario)Component.getInstance("usuario");
		campos.setDataAlt(new Date());
		
		sSQL = "Insert into pd_projeto_prorrogacao(idcodprojeto, fkid_usuario, novaduracao, datalt) " +
        	   "Values(" + campos.getId() + "," +
        	   "" + usuario.getId() + "," +
        	   "" + campos.getNovaDuracao() + "," + 
        	   "" + enove.Util.QuotedStr(formatoData.format(campos.getDataAlt())) + ")";
		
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
    
    public boolean mtAlteraProjtProrrogacao() {
    	boolean acao = true;
    	String sSQL;
		status = "";
		
    	if(mtVerificaProrrogacao()){
    		acao = false;
    		status = "Menssagem...";
    	}else {
    		sSQL = "Update pd_projeto_prorrogacao set 										 " +
            	   "novaduracao = " + campos.getNovaDuracao() + " 							 " +
            	   "Where idcodprojeto = " + campos.getId() +   " and 						 " +
            	   "datalt  = " + enove.Util.QuotedStr(formatoData.format(campos.getDataCad()));
    		
    		try {
    			EntityManager em = getEM();
    			Query q = em.createNativeQuery(sSQL);
    			q.executeUpdate();
    		} catch (Exception e) {
    			status += "Erro ao gravar dados. Tente novamente ou entre em contato com o suporte: " + e.getMessage();
    			acao = false;
    		}
    	}
    	if (status != "") { enove.Util.addMessage(status);}
    	return acao;
    }
    
  //===========================================================================================================================  
   /**
     * Método que verifica se a prorrogação que estou alterando
     * já existe   
     * @return
    **/
    public boolean mtVerificaProrrogacao(){    
    	
    	this.listaDuracaoProjeto();
    	
    	for(int x = 0; x < duracaoProjetoList.size(); x++){
    		PdProjetoProrrogacaoModel item = duracaoProjetoList.get(x);		
    		//Se encontrou um item igual
    		if(item.getDuracao() == campos.getNovaDuracao()){	
    			return true;
    		}
    	}	
    	return false;
    }
}

