package br.com.mfap.sgpd.relatorio.financeiro.action;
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
import org.jboss.seam.annotations.Scope;
import org.jboss.seam.core.FacesMessages;

import br.com.mfap.sgpd.cadastro.ciclo.model.Ciclo;
import br.com.mfap.sgpd.prj.entidade.model.PrjEntidade;
import br.com.mfap.sgpd.prj.entidade.model.PrjProjetoEntidade;
import br.com.mfap.sgpd.prj.projeto.model.PrjProjeto;
import br.com.mfap.sgpd.prj.rubricaaneel.model.PrjRubricaMenor;
import br.com.mfap.sgpd.cadastro.grupoprojeto.model.Projeto;
import br.com.mfap.sgpd.cadastro.cicloprojeto.model.CicloProjeto;
import br.com.mfap.sgpd.cadastro.classecontabil.model.ClasseContabil;

import br.com.mfap.sgpd.relatorio.financeiro.facade.RelatorioFinanceiro;

@Stateful @Name("relatorioFinanceiro") @Scope(ScopeType.CONVERSATION)
public class RelatorioFinanceiroActionBean implements RelatorioFinanceiroAction {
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
			cicloProjetoList = null;
			cicloprojetoSelected = null;			
			rubricaList = null;
			rubricaSelected = null;
			classecontabilList = null;
			classecontabilSelected = null;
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
			cicloProjetoList = null;
			cicloprojetoSelected = null;			
			rubricaList = null;
			rubricaSelected = null;
			classecontabilList = null;
			classecontabilSelected = null;
		}
	}

//##############################################################################################################################	
	//Lista de Ciclos do projeto
	private List<CicloProjeto> cicloProjetoList;
	public List<CicloProjeto> getCicloProjetoList() {
		if(cicloProjetoList == null) {
			String sSQL;
			if (projetoSelected != null) {
				if (projetoSelected.getId() > 0) {
					sSQL = "SELECT c                          " +
 						   "FROM   CicloProjeto    c,         " +
						   "       PrjCicloProjeto cp,        " +
						   "       Ciclo cl                   " +
						   "WHERE  c.prjCicloProjeto = cp and " +
						   "       c.ciclo = cl and           " +
						   "       cp.projeto        = :proj  " +
						   "ORDER BY cl.sigla                 ";
					cicloProjetoList = em.createQuery(sSQL).setParameter("proj", projetoSelected).getResultList();
				} else cicloProjetoList = new ArrayList<CicloProjeto>();					
			} else cicloProjetoList = new ArrayList<CicloProjeto>();
						
			Ciclo oCicloTodos = new Ciclo();
			oCicloTodos.setSigla("Todos os Ciclos");			
			oCicloTodos.setId(0);
			CicloProjeto oCicloProjetoTodos = new CicloProjeto();
			oCicloProjetoTodos.setCiclo(oCicloTodos);			
			oCicloProjetoTodos.setId(0);
			cicloProjetoList.add(0, oCicloProjetoTodos);
			if (cicloProjetoList.size() >0) this.cicloprojetoSelected = cicloProjetoList.get(0);
		}		
		return cicloProjetoList;
	}
	//Ciclo selecionado
	private CicloProjeto cicloprojetoSelected;
	public CicloProjeto getCicloProjeto() { return cicloprojetoSelected; }
	public void setCicloProjeto(CicloProjeto cicloprojetoSelected) { 
		if(this.cicloprojetoSelected == null || (! this.cicloprojetoSelected.equals(cicloprojetoSelected))) {
			this.cicloprojetoSelected = cicloprojetoSelected;
			
			lMudaDataInicial = true;
			lMudaDataFinal = true;
		    dataInicialSelected = null;			
			dataFinalSelected = null;
		}		
	}
	
//##############################################################################################################################	
	//Lista de Rubrica
	private List<PrjRubricaMenor> rubricaList;	
	public List<PrjRubricaMenor> getRubricaList() {
		if(rubricaList == null) {
			String sSQL;
			if (projetoSelected != null) {
				if (projetoSelected.getId() > 0) {
					sSQL = "SELECT rb                                    " +
                           "FROM  PrjRubricaMenor rb                     " +
                           "WHERE rb in (                                " +
                           "        Select rh.rubricaMenor               " +
                           "        from PrjProjetoParticipante rh       " +
                           "        where rh.projeto= :projeto) or       " +
                           "      rb in (                                " +
                           "        Select rf.rubricaMenor               " +
                           "        From PrjProjetoRecurso rf            " +
                           "       where rf.projeto = :projeto)          ";
					rubricaList = em.createQuery(sSQL).setParameter("projeto", projetoSelected).getResultList();
				} else {
					sSQL = "SELECT rb                         " +
                           "FROM  PrjRubricaMenor rb          " +
						   "ORDER BY rb.descricao             ";
					rubricaList = em.createQuery(sSQL).getResultList();
				}
			} else rubricaList = new ArrayList<PrjRubricaMenor>();
						
			PrjRubricaMenor oRubricaTodos = new PrjRubricaMenor();
			oRubricaTodos.setDescricao("Todas as Rubricas");
			oRubricaTodos.setId(0);
			rubricaList.add(0, oRubricaTodos);
			if (rubricaList.size() >0) rubricaSelected = rubricaList.get(0);
		}
		return rubricaList;
	}	
	//Rubrica Selecionanda
	private PrjRubricaMenor rubricaSelected;
	public PrjRubricaMenor getRubricaSelected() { return rubricaSelected; }
	public void setRubricaSelected(PrjRubricaMenor rubricaSelected) {
		if(this.rubricaSelected == null || (!this.rubricaSelected.equals(rubricaSelected))) {
			this.rubricaSelected = rubricaSelected;		
			classecontabilList = null;
			classecontabilSelected = null;
	   	}
	}	

//##############################################################################################################################	
	//Lista de Classe Contabil
	private List<ClasseContabil> classecontabilList;
	public List<ClasseContabil> getClasseContabilList() {
		if(classecontabilList == null) {
			String sSQL;
			if (rubricaSelected != null) {
				if (rubricaSelected.getId() > 0) {
					sSQL = "SELECT cc                         " +
						   "FROM   ClasseContabil    cc,      " +
						   "       PrjRubricaMenor   rb       " +
						   "WHERE  cc.rubricaMenor = rb and   " +
						   " 	  cc.rubricaMenor = :rubrica  " +    
						   "ORDER BY cc.descricao             "; 
					classecontabilList = em.createQuery(sSQL).setParameter("rubrica", rubricaSelected).getResultList();
				} else classecontabilList = new ArrayList<ClasseContabil>();		
			} else classecontabilList = new ArrayList<ClasseContabil>();

			ClasseContabil oClasseContabilTodos = new ClasseContabil();
			oClasseContabilTodos.setDescricao("Todas as Classes");
			oClasseContabilTodos.setId(0);
			classecontabilList.add(0, oClasseContabilTodos);

			if (classecontabilList.size() >0) classecontabilSelected = classecontabilList.get(0);
		}		
		return classecontabilList;
	}	
	//Classe Contabil Selecionada
	private ClasseContabil classecontabilSelected;
	public ClasseContabil getClasseContabilSelected() { return classecontabilSelected; }
	public void setClasseContabilSelected(ClasseContabil classecontabilSelected) {
		this.classecontabilSelected = classecontabilSelected;
		if(this.classecontabilSelected == null || (!this.classecontabilSelected.equals(classecontabilSelected))) {
			this.classecontabilSelected = classecontabilSelected;		
			//classeContabList = null;
			//classeContabSelected = null;
	   	}
	}
	
//##############################################################################################################################	
	//Lista a menor Data inicial do Projeto Ciclo
	private Date dataInicialSelected;
	private boolean lMudaDataInicial = false;
	public Date getDataInicial() {
		if ((dataInicialSelected == null) || (lMudaDataInicial)) {
			lMudaDataInicial = false;
			//GregorianCalendar cal = new GregorianCalendar();
			String sSQL;
			
			if((grupoSelected.getId() > 0) && (projetoSelected.getId() == 0)
					&& (cicloprojetoSelected.getId() == 0)){
				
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
				
			}else if((projetoSelected.getId() > 0)&&(cicloprojetoSelected.getId() == 0)){
				
				sSQL = "SELECT min(c.dataInicio) as dataInicio     " +
		   	  	   	   "FROM   CicloProjeto    c,                  " +
		   	           "       PrjCicloProjeto cp                  " +
		   	           "WHERE  c.prjCicloProjeto = cp  and         " +
		   	           "       cp.projeto        = :proj           " ;
				dataInicialSelected = (Date) em.createQuery(sSQL)
					.setParameter("proj", projetoSelected).getSingleResult();				
			
			}else if(cicloprojetoSelected.getId() > 0) {
			
				sSQL = "SELECT min(c.dataInicio) as dataInicio     	   " +
	   	  	   	   	   "FROM                                           " +
	   	  	   	   	   "	CicloProjeto  c                  	       " +
	   	  	   	   	   "WHERE           		       				   " +
	   	  	   	   	   "    c = :ciclo                                 " ;
				dataInicialSelected = (Date) em.createQuery(sSQL)
					.setParameter("ciclo", cicloprojetoSelected).getSingleResult();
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
			if((grupoSelected.getId() > 0) && (projetoSelected.getId() == 0)
					&& (cicloprojetoSelected.getId() == 0)){
				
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
				
			}else if((projetoSelected.getId() > 0)&&(cicloprojetoSelected.getId() == 0)){
				
				sSQL = "SELECT max(c.dataFim) as dataFim     	   " +
		   	  	   	   "FROM   CicloProjeto    c,                  " +
		   	           "       PrjCicloProjeto cp                  " +
		   	           "WHERE  c.prjCicloProjeto = cp  and         " +
		   	           "       cp.projeto        = :proj           " ;
				dataFinalSelected = (Date) em.createQuery(sSQL)
					.setParameter("proj", projetoSelected).getSingleResult();				
			
			}else if(cicloprojetoSelected.getId() > 0) {
			
				sSQL = "SELECT max(c.dataFim) as dataFim               " +
	   	  	   	   	   "FROM                                           " +
	   	  	   	   	   "	CicloProjeto  c                  	       " +
	   	  	   	   	   "WHERE           		       				   " +
	   	  	   	   	   "    c = :ciclo                                 " ;
				dataFinalSelected = (Date) em.createQuery(sSQL)
					.setParameter("ciclo", cicloprojetoSelected).getSingleResult();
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
    //Abrir relatório mensal
	public void AbrirRelatorioMensal()throws IOException{
		//Obtem Dados do relatorio
        RelatorioFinanceiro bc = new RelatorioFinanceiro();

        if (grupoSelected == null) bc.setGrupo(0);
        else bc.setGrupo(grupoSelected.getId());
        if (projetoSelected == null) bc.setProjeto(0);
        else bc.setProjeto(projetoSelected.getId());
        if (cicloprojetoSelected == null) bc.setCiclo(0);
        else bc.setCiclo(cicloprojetoSelected.getId());

        if (rubricaSelected == null) bc.setRubrica(0);
        else bc.setRubrica(rubricaSelected.getId());
        if (classecontabilSelected == null) bc.setClasseContabil(0);
        else bc.setClasseContabil(classecontabilSelected.getId());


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
        bc.PreparaDados_Financeiro();
        bc.Relatorio_Mensal();
        bc.CalculaTotal();
		List lDados = bc.getDados();		
		//Preenche Datasource do relatario com os dados
		JRBeanCollectionDataSource ds = new JRBeanCollectionDataSource(lDados);
		//Prepara lista de parametros
		Map mParametros = new HashMap();
		
		mParametros.put("coluna1", "Ano/Mês");
		mParametros.put("DataInicial", dataInicialSelected);
		mParametros.put("DataFinal", dataFinalSelected);		
		mParametros.put("Grupo", grupoSelected.getTitulo());
		mParametros.put("Projeto", projetoSelected.getNome());
		mParametros.put("Ciclo", cicloprojetoSelected.getCiclo().getSigla());
		mParametros.put("Rubrica", rubricaSelected.getDescricao());
		mParametros.put("ClasseContabil", classecontabilSelected.getDescricao());
		
        mParametros.put("dist_prev", (java.util.Collection) bc.getRfdt_prev());
        mParametros.put("dist_real", (java.util.Collection) bc.getRfdt_real());
		
        //Especifica qual o relatorio a ser aberto
		FacesContext context = FacesContext.getCurrentInstance();
		HttpServletResponse response = (HttpServletResponse) context.
		getExternalContext().getResponse();
		
		InputStream reportStream = context.getExternalContext().getResourceAsStream("relatorio/Sgpd_Financeiro.jasper");		
		response.setHeader("Content-disposition", "attachment;filename=\"relatorio_Financeiro.pdf\"");
		
		response.setContentType("application/pdf");
		ServletOutputStream servletOutputStream = response.getOutputStream();
		ServletContext scontext = (ServletContext)context.getExternalContext().getContext();
		//Preenche e exibe o relatorio
		try{
			
			JasperRunManager.runReportToPdfStream(reportStream,
					servletOutputStream, mParametros, ds);
			
			context.responseComplete();
		    servletOutputStream.flush();
		    servletOutputStream.close();
			
		}catch(JRException e){
			facesMessages.add(FacesMessage.SEVERITY_ERROR, e.getMessage());
		}		
	}
//##############################################################################################################################
    //Abrir relatório anual
	public void AbrirRelatorioAnual()throws IOException {
		//Obtem Dados do relatorio
		RelatorioFinanceiro bc = new RelatorioFinanceiro();

        if (grupoSelected == null) bc.setGrupo(0);
        else bc.setGrupo(grupoSelected.getId());
        if (projetoSelected == null) bc.setProjeto(0);
        else bc.setProjeto(projetoSelected.getId());
        if (cicloprojetoSelected == null) bc.setCiclo(0);
        else bc.setCiclo(cicloprojetoSelected.getId());

        if (rubricaSelected == null) bc.setRubrica(0);
        else bc.setRubrica(rubricaSelected.getId());
        if (classecontabilSelected == null) bc.setClasseContabil(0);
        else bc.setClasseContabil(classecontabilSelected.getId());
        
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
        bc.PreparaDados_Financeiro();
        bc.Relatorio_Anual();
        bc.CalculaTotal();
		List lDados = bc.getDados();		
		//Preenche Datasource do relatario com os dados
		JRBeanCollectionDataSource ds = new JRBeanCollectionDataSource(lDados);
		//Prepara lista de parametros
		Map mParametros = new HashMap();
		mParametros.put("coluna1", "Ano");
		mParametros.put("DataInicial", dataInicialSelected);
		mParametros.put("DataFinal", dataFinalSelected);
		
		mParametros.put("Grupo", grupoSelected.getTitulo());
		mParametros.put("Projeto", projetoSelected.getNome());
		mParametros.put("Ciclo", cicloprojetoSelected.getCiclo().getSigla());
		mParametros.put("Rubrica", rubricaSelected.getDescricao());
		mParametros.put("ClasseContabil", classecontabilSelected.getDescricao());
		
        mParametros.put("dist_prev", (java.util.Collection) bc.getRfdt_prev());
        mParametros.put("dist_real", (java.util.Collection) bc.getRfdt_real());
		
        //Especifica qual o relatorio a ser aberto
		FacesContext context = FacesContext.getCurrentInstance();
		HttpServletResponse response = (HttpServletResponse) context.
		getExternalContext().getResponse();
		
		InputStream reportStream = context.getExternalContext().getResourceAsStream("relatorio/Sgpd_Financeiro.jasper");		
		response.setHeader("Content-disposition", "attachment;filename=\"relatorio_Financeiro.pdf\"");
		
		response.setContentType("application/pdf");
		ServletOutputStream servletOutputStream = response.getOutputStream();
		ServletContext scontext = (ServletContext)context.getExternalContext().getContext();
		
		//Preenche e exibe o relatorio
		try{
			
			JasperRunManager.runReportToPdfStream(reportStream,
					servletOutputStream, mParametros, ds);
			
			context.responseComplete();
		    servletOutputStream.flush();
		    servletOutputStream.close();
		    
		}catch(JRException e){
			facesMessages.add(FacesMessage.SEVERITY_ERROR, e.getMessage());
		}		
	}
//##############################################################################################################################
    //Abrir relatório por ciclo
	public void AbrirRelatorioCiclo()throws IOException{
		//Obtem Dados do relatorio
		RelatorioFinanceiro bc = new RelatorioFinanceiro();

        if (grupoSelected == null) bc.setGrupo(0);
        else bc.setGrupo(grupoSelected.getId());
        if (projetoSelected == null) bc.setProjeto(0);
        else bc.setProjeto(projetoSelected.getId());
        if (cicloprojetoSelected == null) bc.setCiclo(0);
        else bc.setCiclo(cicloprojetoSelected.getId());

        if (rubricaSelected == null) bc.setRubrica(0);
        else bc.setRubrica(rubricaSelected.getId());
        if (classecontabilSelected == null) bc.setClasseContabil(0);
        else bc.setClasseContabil(classecontabilSelected.getId());
  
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
        bc.PreparaDados_Financeiro();
        bc.Relatorio_Ciclo();
        bc.CalculaTotal();
		List lDados = bc.getDados();		
		//Preenche Datasource do relatario com os dados
		JRBeanCollectionDataSource ds = new JRBeanCollectionDataSource(lDados);
		//Prepara lista de parametros
		Map mParametros = new HashMap();
		
		mParametros.put("coluna1", "Ciclo");
		mParametros.put("DataInicial", dataInicialSelected);
		mParametros.put("DataFinal", dataFinalSelected);
		
		mParametros.put("Grupo", grupoSelected.getTitulo());
		mParametros.put("Projeto", projetoSelected.getNome());
		mParametros.put("Ciclo", cicloprojetoSelected.getCiclo().getSigla());
		mParametros.put("Rubrica", rubricaSelected.getDescricao());
		mParametros.put("ClasseContabil", classecontabilSelected.getDescricao());
		
        mParametros.put("dist_prev", (java.util.Collection) bc.getRfdt_prev());
        mParametros.put("dist_real", (java.util.Collection) bc.getRfdt_real());
        
        //Especifica qual o relatorio a ser aberto
		FacesContext context = FacesContext.getCurrentInstance();
		HttpServletResponse response = (HttpServletResponse) context.
		getExternalContext().getResponse();
		
		InputStream reportStream = context.getExternalContext().getResourceAsStream("relatorio/Sgpd_Financeiro_Ciclo.jasper");		
		response.setHeader("Content-disposition", "attachment;filename=\"relatorio_Financeiro.pdf\"");
		
		response.setContentType("application/pdf");
		ServletOutputStream servletOutputStream = response.getOutputStream();
		ServletContext scontext = (ServletContext)context.getExternalContext().getContext();
		
		//Preenche e exibe o relatorio
		try{
			
			JasperRunManager.runReportToPdfStream(reportStream,
					servletOutputStream, mParametros, ds);
			
			context.responseComplete();
		    servletOutputStream.flush();
		    servletOutputStream.close();
		
		}catch(JRException e){;
			facesMessages.add(FacesMessage.SEVERITY_ERROR, e.getMessage());
		}		
	}
//##############################################################################################################################	
	//Este codigo deve estar aqui para funcionar
	@Remove @Destroy
	public void destroy() { }

	//Gerenciador do Hibernate (fara as consultas)
	@PersistenceContext
	private EntityManager em;
    //Mensagens de erros
	@In
	private FacesMessages facesMessages;
}
