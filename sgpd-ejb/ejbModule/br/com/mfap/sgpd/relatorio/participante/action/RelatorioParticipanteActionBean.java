package br.com.mfap.sgpd.relatorio.participante.action;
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

import br.com.mfap.sgpd.prj.entidade.model.PrjEntidade;
import br.com.mfap.sgpd.prj.projeto.model.PrjProjeto;
import br.com.mfap.sgpd.cadastro.grupoprojeto.model.Projeto;
import br.com.mfap.sgpd.prj.pessoa.model.PrjPessoa;
//import br.com.mfap.sgpd.relatorio.financeiro.facade.RelatorioFinanceiro;
import br.com.mfap.sgpd.relatorio.financeiro.facade.RelatorioFinanceiro;
import br.com.mfap.sgpd.relatorio.participante.facade.RelatorioParticipante;

@Stateful @Name("relatorioParticipante") @Scope(ScopeType.CONVERSATION)
public class RelatorioParticipanteActionBean implements RelatorioParticipanteAction {

	private String horasMensaisMax; 
	public String getHorasMensaisMax() {
		if (horasMensaisMax == null)
			horasMensaisMax = "";
		return horasMensaisMax;
	}
	public void setHorasMensaisMax(String horasMensaisMax) {
		this.horasMensaisMax = horasMensaisMax;
	}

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
			entidadeList = null;
			entidadeSelected = null;
			participanteList = null;
			participanteSelected = null;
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
			entidadeList = null;
			entidadeSelected = null;
			participanteList = null;
			participanteSelected = null;
			lMudaDataInicial = true;
			lMudaDataFinal = true;
			dataInicialSelected = null;			
			dataFinalSelected = null;
		}
	}
//##############################################################################################################################	
	//Lista a Entidade
	private List<PrjEntidade> entidadeList;
	public List<PrjEntidade> getEntidadeList() {
		if(entidadeList == null) {
			String sSQL;
			if (grupoSelected != null) {
				if ((grupoSelected.getId() > 0) && (projetoSelected.getId() == 0)) {
					
					sSQL = "SELECT DISTINCT pe                " +
                           "FROM   PrjEntidade pe,			  " +
                           "       PrjProjetoEntidade ppe,    " +
                           "       PrjProjeto    p,           " +
 						   "       ProjetoPrjProjeto ppp,     " +
						   "       Projeto gp   		   	  " +
                           "WHERE  p = ppp.prjProjeto and     " +
                           "       gp = ppp.projeto   and     " +
                           "       ppe.projeto = p    and     " +
                           "       pe = ppe.entidade  and     " +
                           "       gp = :grupo                " +
                           "       ORDER BY  pe.razaoSocial   ";
					entidadeList = em.createQuery(sSQL).setParameter("grupo", grupoSelected).getResultList();
				
				} else if(projetoSelected.getId() > 0){
					
					sSQL = "SELECT DISTINCT pe                " +
                    	   "FROM   PrjEntidade pe,			  " +
                    	   "       PrjProjetoEntidade ppe,    " +
                    	   "       PrjProjeto    p            " +
                    	   "WHERE  ppe.projeto = p    and     " +
                    	   "       pe = ppe.entidade  and     " +
                    	   "       p = :projeto              " +
                    	   "       ORDER BY  pe.razaoSocial   ";
				    entidadeList = em.createQuery(sSQL).setParameter("projeto", projetoSelected).getResultList();
					
				} else {
				
					sSQL = "SELECT DISTINCT pe               " +
                    	   "FROM   PrjEntidade pe,			 " +
                           "       PrjProjetoEntidade ppe    " +
                           "WHERE  pe = ppe.entidade         ";
					entidadeList = em.createQuery(sSQL).getResultList();
				}
			} else entidadeList = new ArrayList<PrjEntidade>();
						
			PrjEntidade oEntidadeTodos = new PrjEntidade();
			oEntidadeTodos.setRazaoSocial("Todas as Entidades");
			oEntidadeTodos.setId("(0)");
			entidadeList.add(0, oEntidadeTodos);
			if (entidadeList.size() >0) entidadeSelected = entidadeList.get(0);
		}
		return entidadeList;
	}
	
	//Entidade Selecionada
	private PrjEntidade entidadeSelected;
	public PrjEntidade getEntidadeSelected() {return entidadeSelected; }
	public void setEntidadeSelected(PrjEntidade entidadeSelected) {
		if(this.entidadeSelected == null || (! this.entidadeSelected.equals(entidadeSelected))) {
			this.entidadeSelected = entidadeSelected;
			participanteList = null;
			participanteSelected = null;
		}
	}
	
//##############################################################################################################################	
    //Lista os Participantes	
	private List<PrjPessoa> participanteList;
	public List<PrjPessoa> getParticipanteList() {
		if(participanteList == null) {
			String sSQL;
			if ((grupoSelected != null) || (projetoSelected != null)) {
				if ((grupoSelected.getId() > 0) && (projetoSelected.getId() == 0) && (entidadeSelected.getId() == "(0)")) {
					
						sSQL = "SELECT DISTINCT a			 " +
						   "FROM   						     " +
						   "  PrjPessoa a,		             " +
						   "  PrjProjetoParticipante b,      " +
						   "  DistribuicaoRecursoHumano c,   " +
						   "  PrjProjetoEntidade d,          " +
						   "  PrjProjeto    e,               " +
						   "  ProjetoPrjProjeto f,           " +
						   "  Projeto g   		   	         " +
						   "WHERE                            " +
						   "  a  = b.pessoa and              " +
						   "  b  = c.participante and	     " +
						   "  c.projetoEntidade  = d and     " +
						   "  e = f.prjProjeto and           " + 
						   "  g = f.projeto  and             " +
						   "  b.projeto = e and				 " +						   
						   "  d.proponente = 'S'  and        " +
						   "  nvl(c.valor,0) > 0  and        " +
						   "  g = :grupo			         " +
						   "ORDER BY a.nome			         ";
					participanteList = em.createQuery(sSQL).setParameter("grupo", grupoSelected).getResultList();
				
				} else if(entidadeSelected.getId() != "(0)" && (projetoSelected.getId() == 0) && (grupoSelected.getId() == 0)){
					
						sSQL = "SELECT DISTINCT a			 	" +
						   "FROM   						     	" +
						   "  PrjPessoa a,		             	" +
						   "  PrjProjetoParticipante b,      	" +
						   "  DistribuicaoRecursoHumano c,   	" +
						   "  PrjProjetoEntidade d,          	" +
						   "  PrjProjeto    e,               	" +
						   "  ProjetoPrjProjeto f,           	" +
						   "  Projeto g   		   	         	" +
						   "WHERE                            	" +
						   "  a  = b.pessoa and              	" +
						   "  b  = c.participante and	     	" +
						   "  c.projetoEntidade  = d and     	" +
						   "  e = f.prjProjeto and           	" + 
						   "  g = f.projeto  and           	 	" +
						   "  b.projeto = e and				 	" +						   
						   "  d.proponente = 'S'  and           " +
						   "  nvl(c.valor,0) > 0  and           " +
					   	   "  b.entidadeEmpregadora = :entidade " +
					       "ORDER BY a.nome			            ";
					participanteList = em.createQuery(sSQL).setParameter("entidade", entidadeSelected).getResultList();
				
				} else if((projetoSelected.getId() > 0) && (grupoSelected.getId() == 0) && (entidadeSelected.getId() == "(0)")){
					
						sSQL = "SELECT DISTINCT a			 	" +
						   "FROM   						     	" +
						   "  PrjPessoa a,		             	" +
						   "  PrjProjetoParticipante b,      	" +
						   "  DistribuicaoRecursoHumano c,   	" +
						   "  PrjProjetoEntidade d,          	" +
						   "  PrjProjeto    e,               	" +
						   "  ProjetoPrjProjeto f,           	" +
						   "  Projeto g   		   	         	" +
						   "WHERE                            	" +
						   "  a  = b.pessoa and              	" +
						   "  b  = c.participante and	     	" +
						   "  c.projetoEntidade  = d and     	" +
						   "  e = f.prjProjeto and           	" + 
						   "  g = f.projeto  and           	 	" +
						   "  b.projeto = e and				 	" +						   
						   "  d.proponente = 'S'  and           " +
						   "  nvl(c.valor,0) > 0  and           " +
					   	   "  b.projeto = :projeto 				" +
					       "ORDER BY a.nome			            ";
					participanteList = em.createQuery(sSQL).setParameter("projeto", projetoSelected).getResultList();
			    
				} else if((grupoSelected.getId() > 0) && (projetoSelected.getId() > 0) && (entidadeSelected.getId() == "(0)")){
					
						sSQL = "SELECT DISTINCT a			 	" +
						   "FROM   						     	" +
						   "  PrjPessoa a,		             	" +
						   "  PrjProjetoParticipante b,      	" +
						   "  DistribuicaoRecursoHumano c,   	" +
						   "  PrjProjetoEntidade d,          	" +
						   "  PrjProjeto    e,               	" +
						   "  ProjetoPrjProjeto f,           	" +
						   "  Projeto g   		   	         	" +
						   "WHERE                            	" +
						   "  a  = b.pessoa and              	" +
						   "  b  = c.participante and	     	" +
						   "  c.projetoEntidade  = d and     	" +
						   "  e = f.prjProjeto and           	" + 
						   "  g = f.projeto  and           	 	" +
						   "  b.projeto = e and				 	" +
						   "  d.proponente = 'S'  and           " +
						   "  nvl(c.valor,0) > 0  and           " +
						   "  g = :grupo and	                " +
					   	   "  b.projeto = :projeto              " +
					   	   "ORDER BY a.nome			            ";
					participanteList = em.createQuery(sSQL).setParameter("grupo", grupoSelected) 
							.setParameter("projeto", projetoSelected).getResultList();
					
				} else if((grupoSelected.getId() == 0) && (projetoSelected.getId() > 0) && (entidadeSelected.getId() != "(0)")){
					
						sSQL = "SELECT DISTINCT a			 	" +
						   "FROM   						     	" +
						   "  PrjPessoa a,		             	" +
						   "  PrjProjetoParticipante b,      	" +
						   "  DistribuicaoRecursoHumano c,   	" +
						   "  PrjProjetoEntidade d,          	" +
						   "  PrjProjeto    e,               	" +
						   "  ProjetoPrjProjeto f,           	" +
						   "  Projeto g   		   	         	" +
						   "WHERE                            	" +
						   "  a  = b.pessoa and              	" +
						   "  b  = c.participante and	     	" +
						   "  c.projetoEntidade  = d and     	" +
						   "  e = f.prjProjeto and           	" + 
						   "  g = f.projeto  and           	 	" +
						   "  b.projeto = e and				 	" +
						   "  d.proponente = 'S'  and           " +
						   "  nvl(c.valor,0) > 0  and           " +
						   "  b.projeto = :projeto and          " +
					   	   "  b.entidadeEmpregadora = :entidade	" +
					       "ORDER BY a.nome			            ";
					participanteList = em.createQuery(sSQL).setParameter("projeto", projetoSelected)
							.setParameter("entidade", entidadeSelected).getResultList();
				
				} else if((grupoSelected.getId() != 0) && (projetoSelected.getId() == 0) && (entidadeSelected.getId() != "(0)")){
					
						sSQL = "SELECT DISTINCT a			 	" +
						   "FROM   						     	" +
						   "  PrjPessoa a,		             	" +
						   "  PrjProjetoParticipante b,      	" +
						   "  DistribuicaoRecursoHumano c,   	" +
						   "  PrjProjetoEntidade d,          	" +
						   "  PrjProjeto    e,               	" +
						   "  ProjetoPrjProjeto f,           	" +
						   "  Projeto g   		   	         	" +
						   "WHERE                            	" +
						   "  a  = b.pessoa and              	" +
						   "  b  = c.participante and	     	" +
						   "  c.projetoEntidade  = d and     	" +
						   "  e = f.prjProjeto and           	" + 
						   "  g = f.projeto  and           	 	" +
						   "  b.projeto = e and				 	" +
						   "  d.proponente = 'S'  and           " +
						   "  nvl(c.valor,0) > 0  and           " +
						   "  g = :grupo and	                " +
					   	   "  b.entidadeEmpregadora = :entidade	" +
					   	   "ORDER BY a.nome			            ";
					participanteList = em.createQuery(sSQL).setParameter("grupo", grupoSelected) 
							.setParameter("entidade", entidadeSelected).getResultList();
					
				} else if((grupoSelected.getId() > 0) && (projetoSelected.getId() > 0) && (entidadeSelected.getId() != "(0)")){
					
						sSQL = "SELECT DISTINCT a			 		" +
						   "FROM   						     		" +
						   "  PrjPessoa a,		             		" +
						   "  PrjProjetoParticipante b,      		" +
						   "  DistribuicaoRecursoHumano c,   		" +
						   "  PrjProjetoEntidade d,          		" +
						   "  PrjProjeto    e,               		" +
						   "  ProjetoPrjProjeto f,           		" +
						   "  Projeto g   		   	         		" +
						   "WHERE                            		" +
						   "  a  = b.pessoa and              		" +
						   "  b  = c.participante and	     		" +
						   "  c.projetoEntidade  = d and     		" +
						   "  e = f.prjProjeto and           		" + 
						   "  g = f.projeto  and           	 		" +
						   "  b.projeto = e and				 		" +
						   "  d.proponente = 'S'  and           	" +
						   "  nvl(c.valor,0) > 0  and           	" +
						   "  g = :grupo and	                	" +
					   	   "  b.projeto = :projeto and             	" +
						   "  b.entidadeEmpregadora = :entidade	 	" +
					   	   "ORDER BY a.nome			            	";
					participanteList = em.createQuery(sSQL).setParameter("grupo", grupoSelected) 
							.setParameter("entidade", entidadeSelected)
							.setParameter("projeto", projetoSelected).getResultList();
					
				} else {
				
					sSQL = "SELECT DISTINCT a			 " +
					   "FROM   						     " +
					   "  PrjPessoa a,		             " +
					   "  PrjProjetoParticipante b,      " +
					   "  DistribuicaoRecursoHumano c,   " +
					   "  PrjProjetoEntidade d,          " +
					   "  PrjProjeto    e,               " +
					   "  ProjetoPrjProjeto f,           " +
					   "  Projeto g   		   	         " +
					   "WHERE                            " +
					   "  a  = b.pessoa and              " +
					   "  b  = c.participante and	     " +
					   "  c.projetoEntidade  = d and     " +
					   "  e = f.prjProjeto and           " + 
					   "  g = f.projeto  and           	 " +
					   "  b.projeto = e and				 " +
				   	   "  d.proponente = 'S' and         " +
				   	   "  nvl(c.valor,0) > 0             " +  
                       "ORDER BY  a.nome			   	 ";
					participanteList = em.createQuery(sSQL).getResultList();
				}
			} else participanteList = new ArrayList<PrjPessoa>();
						
			PrjPessoa oPessoaTodos = new PrjPessoa();
			oPessoaTodos.setNome("Todos os Participantes");
			oPessoaTodos.setId("(0)");
			participanteList.add(0, oPessoaTodos);
			if (participanteList.size() >0) participanteSelected = participanteList.get(0);
		}		
		return participanteList;
	}
	
	//Participante Selecionado
	private PrjPessoa participanteSelected;
	public PrjPessoa getParticipanteSelected() {return participanteSelected; }
	public void setParticipanteSelected(PrjPessoa participanteSelected) {
		if(this.participanteSelected == null || (! this.participanteSelected.equals(participanteSelected))) {
			this.participanteSelected = participanteSelected;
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
	public void AbrirRelatorioGeral()throws IOException{
		//Obtem Dados do relatorio
        
		if(participanteSelected.getId() != "(0)") {
			RelatorioParticipante rp = new RelatorioParticipante();

	        if (grupoSelected == null) rp.setGrupo(0);
	        else rp.setGrupo(grupoSelected.getId());
	        if (projetoSelected == null) rp.setProjeto(0);
	        else rp.setProjeto(projetoSelected.getId());
	        if (entidadeSelected == null) rp.setEntidade("(0)");
	        else rp.setEntidade(entidadeSelected.getId());
	        if (participanteSelected == null) rp.setParticipant("(0)");
	        else rp.setParticipant(participanteSelected.getId());
	       
	        
	        if (dataInicialSelected == null) {
	            rp.setAno_inicial(0);
	        	rp.setMes_inicial(0);
	        } else {
	        	Calendar cal = Calendar.getInstance();
	        	cal.setTime(dataInicialSelected);
	        	rp.setAno_inicial(cal.get(Calendar.YEAR));
	        	rp.setMes_inicial(cal.get(Calendar.MONTH)+1);
	        	rp.setData_inicial(cal);
	        }
	        if (dataFinalSelected == null) {
	        	rp.setAno_final(0);
	        	rp.setMes_final(0);
	        } else {
	        	Calendar cal = Calendar.getInstance();
	        	cal.setTime(dataFinalSelected);
	        	rp.setAno_final(cal.get(Calendar.YEAR));
	        	rp.setMes_final(cal.get(Calendar.MONTH)+1);
	        	rp.setData_final(cal);
	        }
	        
	        rp.PreparaDados_Participante();
	        rp.Relatorio_Geral();
			List lDados = rp.getDados();		
			//Preenche Datasource do relatario com os dados
			JRBeanCollectionDataSource ds = new JRBeanCollectionDataSource(lDados);
			//Prepara lista de parametros
			Map mParametros = new HashMap();
			
			
			mParametros.put("coluna1", "Projeto");
			mParametros.put("coluna2", "Entidade");
			mParametros.put("DataInicial", dataInicialSelected);
			mParametros.put("DataFinal", dataFinalSelected);		
			mParametros.put("Grupo", grupoSelected.getTitulo());
			mParametros.put("Projeto", projetoSelected.getNome());
			mParametros.put("Entidade", entidadeSelected.getRazaoSocial());
			mParametros.put("Participante", participanteSelected.getNome());
			mParametros.put("H/Mensais Máxima", horasMensaisMax);
			
			mParametros.put("Geral", "Sim");
			
			//Especifica qual o relatorio a ser aberto
			FacesContext context = FacesContext.getCurrentInstance();
			HttpServletResponse response = (HttpServletResponse) context.
			getExternalContext().getResponse();
			
			InputStream reportStream = context.getExternalContext().getResourceAsStream("relatorio/Sgpd_Participante.jasper");		
			response.setHeader("Content-disposition", "attachment;filename=\"relatorio_Participante.pdf\"");
			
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
		}else {
			facesMessages.add(FacesMessage.SEVERITY_ERROR, "Atencão: O Campo participante deve ser selecionado!");
		}
	}	
//##############################################################################################################################		
	public void AbrirRelatorioMensal()throws IOException{
		//Obtem Dados do relatorio
		if(participanteSelected.getId() != "(0)") {
			RelatorioParticipante rp = new RelatorioParticipante();

	        if (grupoSelected == null) rp.setGrupo(0);
	        else rp.setGrupo(grupoSelected.getId());
	        if (projetoSelected == null) rp.setProjeto(0);
	        else rp.setProjeto(projetoSelected.getId());
	        if (entidadeSelected == null) rp.setEntidade("(0)");
	        else rp.setEntidade(entidadeSelected.getId());
	        if (participanteSelected == null) rp.setParticipant("(0)");
	        else rp.setParticipant(participanteSelected.getId());
	        
	        if(horasMensaisMax != "") {
	        	rp.setHr_exed(Double.parseDouble(horasMensaisMax));
	        }else {
	        	rp.setHr_exed(0.0);
	        }

	        if (dataInicialSelected == null) {
	            rp.setAno_inicial(0);
	        	rp.setMes_inicial(0);
	        } else {
	        	Calendar cal = Calendar.getInstance();
	        	cal.setTime(dataInicialSelected);
	        	rp.setAno_inicial(cal.get(Calendar.YEAR));
	        	rp.setMes_inicial(cal.get(Calendar.MONTH)+1);
	        	rp.setData_inicial(cal);
	        }
	        if (dataFinalSelected == null) {
	        	rp.setAno_final(0);
	        	rp.setMes_final(0);
	        } else {
	        	Calendar cal = Calendar.getInstance();
	        	cal.setTime(dataFinalSelected);
	        	rp.setAno_final(cal.get(Calendar.YEAR));
	        	rp.setMes_final(cal.get(Calendar.MONTH)+1);
	        	rp.setData_final(cal);
	        }
	        rp.PreparaDados_Participante();
	        rp.Relatorio_Mensal();
			List lDados = rp.getDados();		
			//Preenche Datasource do relatario com os dados
			JRBeanCollectionDataSource ds = new JRBeanCollectionDataSource(lDados);
			//Prepara lista de parametros
			Map mParametros = new HashMap();
			
			mParametros.put("coluna1", "Ano/Mês");
			mParametros.put("coluna2", null);
			mParametros.put("DataInicial", dataInicialSelected);
			mParametros.put("DataFinal", dataFinalSelected);		
			mParametros.put("Grupo", grupoSelected.getTitulo());
			mParametros.put("Projeto", projetoSelected.getNome());
			mParametros.put("Entidade", entidadeSelected.getRazaoSocial());
			mParametros.put("Participante", participanteSelected.getNome());
			if (horasMensaisMax != null){
				if (horasMensaisMax != ""){
					mParametros.put("H/Mensais Máxima", horasMensaisMax);
				} else {
					mParametros.put("H/Mensais Máxima", "0");
				}
			} else {
				mParametros.put("H/Mensais Máxima", "0");
			}
			mParametros.put("Geral", null);
			
			//Especifica qual o relatorio a ser aberto
			FacesContext context = FacesContext.getCurrentInstance();
			HttpServletResponse response = (HttpServletResponse) context.
			getExternalContext().getResponse();
			
			InputStream reportStream = context.getExternalContext().getResourceAsStream("relatorio/Sgpd_Participante.jasper");		
			response.setHeader("Content-disposition", "attachment;filename=\"relatorio_Participante.pdf\"");
			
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
		}else {
			facesMessages.add(FacesMessage.SEVERITY_ERROR, "Atencão: O Campo participante deve ser selecionado!");
		}
	}
//##############################################################################################################################				
	public void AbrirRelatorioAnual()throws IOException{
		//Obtem Dados do relatorio
        
		if(participanteSelected.getId() != "(0)") {
			RelatorioParticipante rp = new RelatorioParticipante();

			if (grupoSelected == null) rp.setGrupo(0);
			else rp.setGrupo(grupoSelected.getId());
			if (projetoSelected == null) rp.setProjeto(0);
	        else rp.setProjeto(projetoSelected.getId());
	        if (entidadeSelected == null) rp.setEntidade("(0)");
	        else rp.setEntidade(entidadeSelected.getId());
	        if (participanteSelected == null) rp.setParticipant("(0)");
	        else rp.setParticipant(participanteSelected.getId());
        
	        if (dataInicialSelected == null) {
	            rp.setAno_inicial(0);
	        	rp.setMes_inicial(0);
	        } else {
	        	Calendar cal = Calendar.getInstance();
	        	cal.setTime(dataInicialSelected);
	        	rp.setAno_inicial(cal.get(Calendar.YEAR));
	        	rp.setMes_inicial(cal.get(Calendar.MONTH)+1);
	        	rp.setData_inicial(cal);
	        }
	        if (dataFinalSelected == null) {
	        	rp.setAno_final(0);
	        	rp.setMes_final(0);
	        } else {
	        	Calendar cal = Calendar.getInstance();
	        	cal.setTime(dataFinalSelected);
	        	rp.setAno_final(cal.get(Calendar.YEAR));
	        	rp.setMes_final(cal.get(Calendar.MONTH)+1);
	        	rp.setData_final(cal);
	        }
	        rp.PreparaDados_Participante();
	        rp.Relatorio_Anual();
			List lDados = rp.getDados();		
			//Preenche Datasource do relatario com os dados
			JRBeanCollectionDataSource ds = new JRBeanCollectionDataSource(lDados);
			//Prepara lista de parametros
			Map mParametros = new HashMap();
			
			mParametros.put("coluna1", "Ano");
			mParametros.put("coluna2", null);
			mParametros.put("DataInicial", dataInicialSelected);
			mParametros.put("DataFinal", dataFinalSelected);		
			mParametros.put("Grupo", grupoSelected.getTitulo());
			mParametros.put("Projeto", projetoSelected.getNome());
			mParametros.put("Entidade", entidadeSelected.getRazaoSocial());
			mParametros.put("Participante", participanteSelected.getNome());
			mParametros.put("H/Mensais Máxima", horasMensaisMax);
			
			mParametros.put("Geral", null);
			
			
			//Especifica qual o relatorio a ser aberto
			FacesContext context = FacesContext.getCurrentInstance();
			HttpServletResponse response = (HttpServletResponse) context.
			getExternalContext().getResponse();
			
			InputStream reportStream = context.getExternalContext().getResourceAsStream("relatorio/Sgpd_Participante.jasper");		
			response.setHeader("Content-disposition", "attachment;filename=\"relatorio_Participante.pdf\"");
			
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
		}else {
			facesMessages.add(FacesMessage.SEVERITY_ERROR, "Atencão: O Campo participante deve ser selecionado!");
		}
	}
//##############################################################################################################################		
	public void AbrirRelatorioCiclo()throws IOException{
		//Obtem Dados do relatorio
		if(participanteSelected.getId() != "(0)") {
			RelatorioParticipante rp = new RelatorioParticipante();

	        if (grupoSelected == null) rp.setGrupo(0);
	        else rp.setGrupo(grupoSelected.getId());
	        if (projetoSelected == null) rp.setProjeto(0);
	        else rp.setProjeto(projetoSelected.getId());
	        if (entidadeSelected == null) rp.setEntidade("(0)");
	        else rp.setEntidade(entidadeSelected.getId());
	        if (participanteSelected == null) rp.setParticipant("(0)");
	        else rp.setParticipant(participanteSelected.getId());
	        
	        
	        if (dataInicialSelected == null) {
	            rp.setAno_inicial(0);
	        	rp.setMes_inicial(0);
	        } else {
	        	Calendar cal = Calendar.getInstance();
	        	cal.setTime(dataInicialSelected);
	        	rp.setAno_inicial(cal.get(Calendar.YEAR));
	        	rp.setMes_inicial(cal.get(Calendar.MONTH)+1);
	        	rp.setData_inicial(cal);
	        }
	        if (dataFinalSelected == null) {
	        	rp.setAno_final(0);
	        	rp.setMes_final(0);
	        } else {
	        	Calendar cal = Calendar.getInstance();
	        	cal.setTime(dataFinalSelected);
	        	rp.setAno_final(cal.get(Calendar.YEAR));
	        	rp.setMes_final(cal.get(Calendar.MONTH)+1);
	        	rp.setData_final(cal);
	        }
	        rp.PreparaDados_Participante();
	        rp.Relatorio_Ciclo();
			List lDados = rp.getDados();		
			//Preenche Datasource do relatario com os dados
			JRBeanCollectionDataSource ds = new JRBeanCollectionDataSource(lDados);
			//Prepara lista de parametros
			Map mParametros = new HashMap();
			
			mParametros.put("coluna1", "Ciclo");
			mParametros.put("coluna2", null);
			mParametros.put("DataInicial", dataInicialSelected);
			mParametros.put("DataFinal", dataFinalSelected);		
			mParametros.put("Grupo", grupoSelected.getTitulo());
			mParametros.put("Projeto", projetoSelected.getNome());
			mParametros.put("Entidade", entidadeSelected.getRazaoSocial());
			mParametros.put("Participante", participanteSelected.getNome());
			mParametros.put("H/Mensais Máxima", horasMensaisMax);
			
			mParametros.put("Geral", null);
			
			//Especifica qual o relatorio a ser aberto
			FacesContext context = FacesContext.getCurrentInstance();
			HttpServletResponse response = (HttpServletResponse) context.
			getExternalContext().getResponse();
			
			InputStream reportStream = context.getExternalContext().getResourceAsStream("relatorio/Sgpd_Participante_Ciclo.jasper");		
			response.setHeader("Content-disposition", "attachment;filename=\"relatorio_Participante.pdf\"");
			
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
		}else {
			facesMessages.add(FacesMessage.SEVERITY_ERROR, "Atencão: O Campo participante deve ser selecionado!");
		}
	}
}
