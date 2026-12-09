package br.com.mfap.sgpd.relatorio.td_pub.action;
import java.io.IOException;
import java.io.InputStream;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.GregorianCalendar;

import javax.ejb.Remove;
import javax.ejb.Stateful;
import javax.faces.application.FacesMessage;
import javax.faces.context.FacesContext;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.servlet.ServletContext;
import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletResponse;

import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperRunManager;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import net.sf.jasperreports.view.JasperViewer;

import org.jboss.seam.ScopeType;
import org.jboss.seam.annotations.Begin;
import org.jboss.seam.annotations.Destroy;
import org.jboss.seam.annotations.FlushModeType;
import org.jboss.seam.annotations.In;
import org.jboss.seam.annotations.Name;
import org.jboss.seam.annotations.Out;
import org.jboss.seam.annotations.Scope;
import org.jboss.seam.core.FacesMessages;


import com.sun.tools.xjc.reader.xmlschema.bindinfo.BIConversion.Static;

import br.com.mfap.sgpd.prj.entidade.model.PrjEntidade;
import br.com.mfap.sgpd.prj.projeto.model.PrjProjeto;
import br.com.mfap.sgpd.cadastro.grupoprojeto.model.Projeto;
import br.com.mfap.sgpd.prj.pessoa.model.PrjPessoa;
//import br.com.mfap.sgpd.relatorio.financeiro.facade.RelatorioFinanceiro;
import br.com.mfap.sgpd.relatorio.entidade.facade.RelatorioEntidade;
import br.com.mfap.sgpd.relatorio.financeiro.facade.RelatorioFinanceiro;
import br.com.mfap.sgpd.relatorio.participante.facade.RelatorioParticipante;
import br.com.mfap.sgpd.relatorio.td_pub.facade.RelatorioTdPub;

@Stateful @Name("relatorioTDPUB") @Scope(ScopeType.CONVERSATION)
public class RelatorioTd_PubActionBean implements RelatorioTd_PubAction {

	
	//Este codigo deve estar aqui para funcionar
	@Remove @Destroy
	public void destroy() { }

	//Gerenciador do Hibernate (fara as consultas)
	@PersistenceContext
	private EntityManager em;
	
    //Mensagens de erros
	@In
	private FacesMessages facesMessages;
	
//##############################################################################################################################	
	//Lista de Grupos
	private List<Projeto> grupoList;	
	@Begin(join=true, flushMode=FlushModeType.MANUAL)		
	public List<Projeto> getGrupoList() {
		if(grupoList == null) {
			grupoList = em.createQuery("SELECT   g         " +
					                   "FROM     Projeto g " +
					                   "ORDER BY g.titulo  ").getResultList();
			Projeto grTodos = new Projeto();
			grTodos.setTitulo("Todos os Grupos");
			grTodos.setId(0);
			grupoList.add(0, grTodos);
			if (grupoList.size() > 0) { grupoSelected = grupoList.get(0); }			
		}
		return grupoList;
	}	
	//Grupo selecionado
	private Projeto grupoSelected;
	public Projeto getGrupoSelected() { return grupoSelected; }
	public void setGrupoSelected(Projeto grupoSelected) { 
		if(this.grupoSelected == null || (! this.grupoSelected.equals(grupoSelected))) {
			this.grupoSelected = grupoSelected;		
			projetoList = null;
			projetoSelected = null;
			lMudaDataInicial = true;
			lMudaDataFinal = true;
			dataInicialSelected = null;
			dataFinalSelected = null;
		}
	}

//##############################################################################################################################	
	//Lista de Projetos
	private List<PrjProjeto> projetoList;
	public List<PrjProjeto> getProjetoList() {
		if(projetoList == null) {
			String sSQL;
			if (grupoSelected != null) {
				if (grupoSelected.getId() > 0) {
					sSQL = "SELECT a                         		" +
					   	   "FROM PrjProjeto a         	     		" +
					   	   "WHERE a in(                      		" +
					   	   "	   Select b.prjProjeto              " +
					   	   "	   From ProjetoPrjProjeto b   		" +
					   	   "	   Where b.projeto = :grupo)    	" +
					   	   "and a in(								" +
					   	   "	 Select d.projeto					" +
					   	   "     From PrjCicloProjeto d,			" +
					   	   "		  CicloProjeto e				" +
					   	   "	 Where d = e.prjCicloProjeto)       " +
					   	   "ORDER BY a.nome                       	";
					projetoList = em.createQuery(sSQL).setParameter("grupo", grupoSelected).getResultList();
				} else {
					sSQL = "SELECT a                         		" +
						   "FROM PrjProjeto a         	     		" +
						   "WHERE a in(                      		" +
						   "	    Select b.projeto         		" +
						   "		From PrjCicloProjeto b,  		" +
						   "			 CicloProjeto c      		" +
						   "		Where b = c.prjCicloProjeto)    " +
						   "ORDER BY a.nome                       	";
					projetoList = em.createQuery(sSQL).getResultList();			
				}
			} else projetoList = new ArrayList<PrjProjeto>();
			PrjProjeto grTodos = new PrjProjeto();
			grTodos.setNome("Todos os Projetos");
			grTodos.setId(0);
			projetoList.add(0, grTodos);
			if (projetoList.size() > 0) { projetoSelected = projetoList.get(0); }			
		}
		return projetoList;
	}
	//Projeto selecionado
	private PrjProjeto projetoSelected;
	public PrjProjeto getProjetoSelected() { return projetoSelected; }
	public void setProjetoSelected(PrjProjeto projetoSelected) { 
		if(this.projetoSelected == null || (! this.projetoSelected.equals(projetoSelected))) {
			this.projetoSelected = projetoSelected;
			lMudaDataInicial = true;
			lMudaDataFinal = true;
			dataInicialSelected = null;			
			dataFinalSelected = null;
		}
	}
	
//##############################################################################################################################	
    //Lista a menor Data inicial do Projeto 
	private Date dataInicialSelected;
	private boolean lMudaDataInicial = false;
	public Date getDataInicial() {
		if ((dataInicialSelected == null) || (lMudaDataInicial)) {
			lMudaDataInicial = false;
			String sSQL;
			
			if((grupoSelected.getId() > 0) && (projetoSelected.getId() == 0)){
				
				sSQL = "SELECT min(c.dataInicio) as dataInicio         " +
					   "FROM   CicloProjeto    c,                      " +
					   "       PrjCicloProjeto cp                      " +
					   "WHERE  c.prjCicloProjeto = cp  and             " +
					   "	   cp.projeto in						   " +
					   "		 (Select ppp.prjProjeto                " +
					   "		  From  ProjetoPrjProjeto ppp,   	   " +
					   "          	    Projeto gp					   " +
					   "		  Where gp = ppp.projeto   and		   " +
					   "		  		gp = :grupo					   " +
	   	  	   	   	   "		  )" ;
				dataInicialSelected = (Date) em.createQuery(sSQL)
					.setParameter("grupo", grupoSelected).getSingleResult();				
				
			}else if((projetoSelected.getId() > 0)){
				
				sSQL = "SELECT min(c.dataInicio) as dataInicio     " +
		   	  	   	   "FROM   CicloProjeto    c,                  " +
		   	           "       PrjCicloProjeto cp                  " +
		   	           "WHERE  c.prjCicloProjeto = cp  and         " +
		   	           "       cp.projeto        = :proj           " ;
				dataInicialSelected = (Date) em.createQuery(sSQL)
					.setParameter("proj", projetoSelected).getSingleResult();							
			}else
				{
				
				sSQL = "SELECT min(c.dataInicio) as dataInicio               " +
		   	   	   	   "FROM   CicloProjeto    c,                      " +
		   	   	   	   "       PrjCicloProjeto cp                      " +
		   	   	   	   "WHERE  c.prjCicloProjeto = cp  and             " +
		   	   	   	   "	   cp.projeto in						   " +
		   	   	   	   "		 (Select ppp.prjProjeto                " +
		   	   	   	   "		  From  ProjetoPrjProjeto ppp,   	   " +
		   	   	   	   "          	    Projeto gp					   " +
		   	   	   	   "		  Where gp = ppp.projeto   		       " +
		   	   	   	   "		  )" ;
				
				dataInicialSelected = (Date) em.createQuery(sSQL).getSingleResult();
			}
		}
		return 	dataInicialSelected;
	}
	public void setDataInicial(Date dataInicialSelected) {
		this.dataInicialSelected = dataInicialSelected; 
	}
	
//##############################################################################################################################	
	//Lista a maior Data final do Projeto Ciclo
	private Date dataFinalSelected;
	private boolean lMudaDataFinal = false;
	public Date getDataFinal() {
		if ((dataFinalSelected == null) || (lMudaDataFinal)) {
			lMudaDataFinal = false;					
			String sSQL;			
			if((grupoSelected.getId() > 0) && (projetoSelected.getId() == 0)){
				
				sSQL = "SELECT max(c.dataFim) as dataFim               " +
				   	   "FROM   CicloProjeto    c,                      " +
				   	   "       PrjCicloProjeto cp                      " +
				   	   "WHERE  c.prjCicloProjeto = cp  and             " +
				   	   "	   cp.projeto in						   " +
				   	   "		 (Select ppp.prjProjeto                " +
				   	   "		  From  ProjetoPrjProjeto ppp,   	   " +
				   	   "          	    Projeto gp					   " +
				   	   "		  Where gp = ppp.projeto   and		   " +
				   	   "		  		gp = :grupo					   " +
	  	   	   	   	   "		  )" ;
				dataFinalSelected = (Date) em.createQuery(sSQL)
					.setParameter("grupo", grupoSelected).getSingleResult();				
				
			}else if((projetoSelected.getId() > 0)){
				
				sSQL = "SELECT max(c.dataFim) as dataFim     	   " +
		   	  	   	   "FROM   CicloProjeto    c,                  " +
		   	           "       PrjCicloProjeto cp                  " +
		   	           "WHERE  c.prjCicloProjeto = cp  and         " +
		   	           "       cp.projeto        = :proj           " ;
				dataFinalSelected = (Date) em.createQuery(sSQL)
					.setParameter("proj", projetoSelected).getSingleResult();							
			}else
				{
				
				sSQL = "SELECT max(c.dataFim) as dataFim               " +
			   	   	   "FROM   CicloProjeto    c,                      " +
			   	   	   "       PrjCicloProjeto cp                      " +
			   	   	   "WHERE  c.prjCicloProjeto = cp  and             " +
			   	   	   "	   cp.projeto in						   " +
			   	   	   "		 (Select ppp.prjProjeto                " +
			   	   	   "		  From  ProjetoPrjProjeto ppp,   	   " +
			   	   	   "          	    Projeto gp					   " +
			   	   	   "		  Where gp = ppp.projeto   		       " +
			   	   	   "		  )" ;
					
				dataFinalSelected = (Date) em.createQuery(sSQL).getSingleResult();
			}
		}
		return 	dataFinalSelected;
	}
	public void setDataFinal(Date dataFinalSelected) { 
		this.dataFinalSelected = dataFinalSelected; 
	}	
//##############################################################################################################################		
	//Seta a opção Imprimir SubRelatório Titularização	
	
	private boolean titularizacao;
	public boolean getBTitularizacao() { return (this.titularizacao); }
	public void setBTitularizacao(boolean bTitularizacao) { this.titularizacao = bTitularizacao; }
//##############################################################################################################################		
	//Seta a opção Imprimir SubRelatório Capacitação	
	
	private boolean capacitacao;
	public boolean getBCapacitacao() { return (this.capacitacao); }
	public void setBCapacitacao(boolean bCapacitacao) { this.capacitacao = bCapacitacao;}
//##############################################################################################################################			
	//Seta a opção Imprimir SubRelatório Publicação	
	
	private boolean publicacao;
	public boolean getBPublicacao() { return (this.publicacao); }	
	public void setBPublicacao(boolean bPublicacao) {this.publicacao = bPublicacao;}	
//##############################################################################################################################			
	
	public void AbrirRelatorioGeral()throws IOException{
		
		if(projetoSelected.getId() != 0) {
			
			int escolha = 0;
	        RelatorioTdPub bc = new RelatorioTdPub();

	        if (grupoSelected == null) bc.setGrupo(0);
	        else bc.setGrupo(grupoSelected.getId());
	        if (projetoSelected == null) bc.setProjeto(0);
	        else bc.setProjeto(projetoSelected.getId());
	        
	        if (dataInicialSelected == null) {
	        	bc.setAno_inicial(0);
	        	bc.setMes_inicial(0);
	        } else {
	        	Calendar cal = Calendar.getInstance();
	        	cal.setTime(dataInicialSelected);
	        	bc.setAno_inicial(cal.get(Calendar.YEAR));
	        	bc.setMes_inicial(cal.get(Calendar.MONTH)+1);
	        	bc.setData_inicial(cal);
	        }
	        if (dataFinalSelected == null) {
	        	bc.setAno_final(0);
	        	bc.setMes_final(0);
	        } else {
	        	Calendar cal = Calendar.getInstance();
	        	cal.setTime(dataFinalSelected);
	        	bc.setAno_final(cal.get(Calendar.YEAR));
	        	bc.setMes_final(cal.get(Calendar.MONTH)+1);
	        	bc.setData_final(cal);
	        }
	        
	        if (!titularizacao) bc.setTitularizacao(false);
	        else bc.setTitularizacao(titularizacao);
	        if (!capacitacao) bc.setCapacitacao(false);
	        else bc.setCapacitacao(capacitacao);
	        if (!publicacao) bc.setPublicacao(false);
	        else bc.setPublicacao(publicacao);
	       
	        //bc.PreparaDados_TdPub();
	        bc.Relatorio_TdPub();
	        //Prepara lista de parametros
			Map mParametros = new HashMap();
			
			mParametros.put("Grupo", grupoSelected.getTitulo());
			mParametros.put("Projeto", projetoSelected.getNome());
			mParametros.put("DataInicial", dataInicialSelected);
			mParametros.put("DataFinal", dataFinalSelected);
			
			List lDados = null;
			//Preenche Datasource do relatario com os dados
			
			if(titularizacao){
				escolha++;
				if(lDados == null){
					lDados = bc.getDados0();
				}
				List lDados0 = bc.getDados0();
				//if(lDados0.size() != 0) {
					mParametros.put("Sub_DS_Tit",(java.util.Collection) lDados0);
					mParametros.put("Titularizacao", "Sim");
				//}else {
				//	mParametros.put("Titularizacao", null);
				//}
			}else
				mParametros.put("Titularizacao", null);
			
			if(capacitacao){
				escolha++;
				if(lDados == null){
					lDados = bc.getDados1();
				}
				List lDados1 = bc.getDados1();
				//if(lDados1.size() != 0) {
					mParametros.put("Sub_DS_Cap",(java.util.Collection) lDados1);
					mParametros.put("Capacitacao", "Sim");
				//}else{
				//	mParametros.put("Capacitacao", null);
				//}
			}else	
				mParametros.put("Capacitacao", null);
		
			if(publicacao){
				escolha++;
				if(lDados == null){
					lDados = bc.getDados2();
				}
				List lDados2 = bc.getDados2();
				//if(lDados2.size() != 0) {
					mParametros.put("Sub_DS_Public",(java.util.Collection) lDados2);
					mParametros.put("Publicacao", "Sim");
				//}else {
				//	mParametros.put("Publicacao", null);
				//}
			}else
				mParametros.put("Publicacao", null);
			
			if (escolha >0){
				//Especifica qual o relatorio a ser aberto
				FacesContext context = FacesContext.getCurrentInstance();
				HttpServletResponse response = (HttpServletResponse) context.
				getExternalContext().getResponse();
			
				InputStream reportStream = context.getExternalContext().getResourceAsStream("relatorio/Sgpd_TdPub.jasper");
				response.setHeader("Content-disposition", "attachment;filename=\"relatorio_TdPublicacoes.pdf\"");
			
				response.setContentType("application/pdf");
				ServletOutputStream servletOutputStream = response.getOutputStream();
				ServletContext scontext = (ServletContext)context.getExternalContext().getContext();
			
				//Preenche e exibe o relatorio
				JRBeanCollectionDataSource ds = new JRBeanCollectionDataSource(lDados);
				try{
					JasperRunManager.runReportToPdfStream(reportStream, servletOutputStream, mParametros, ds);
					context.responseComplete();
					servletOutputStream.flush();
					servletOutputStream.close();
				}catch(JRException e){
					facesMessages.add(FacesMessage.SEVERITY_ERROR, e.getMessage());
				}
			} else {
				facesMessages.add(FacesMessage.SEVERITY_ERROR, "Atencão: É necessário escolher pelo menos um relatório!");
			}
		}else {
			facesMessages.add(FacesMessage.SEVERITY_ERROR, "Atencão: O campo Projetos deve ser selecionado!");
		}
	}
//##############################################################################################################################			
		
}
