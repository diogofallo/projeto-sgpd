package br.com.mfap.sgpd.relatorio.fisico.action;
import java.io.InputStream;
import java.io.IOException;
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


import br.com.mfap.sgpd.prj.projeto.model.PrjProjeto;
import br.com.mfap.sgpd.cadastro.grupoprojeto.model.Projeto;
import br.com.mfap.sgpd.relatorio.fisico.facade.RelatorioFisico;


@Stateful @Name("relatorioFisico") @Scope(ScopeType.CONVERSATION)
public class RelatorioFisicoActionBean implements RelatorioFisicoAction {

	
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
		}
	}
	
//##############################################################################################################################			
	public void AbrirRelatorioGeral() {
		if (projetoSelected != null){
			if (projetoSelected.getId() > 0){
				RelatorioFisico rf = new RelatorioFisico();
				rf.setProjeto(projetoSelected.getId());
				rf.PreparaDadosFisico();
			
				List lDados = rf.Relatorio();		
				//Preenche Datasource do relatario com os dados
				JRBeanCollectionDataSource ds = new JRBeanCollectionDataSource(lDados);
				//Prepara lista de parametros
				Map mParametros = new HashMap();
				mParametros.put("Projeto", projetoSelected.getNome());
				
				try{
					FacesContext context = FacesContext.getCurrentInstance();
					HttpServletResponse response = (HttpServletResponse) context.getExternalContext().getResponse();
		
					InputStream reportStream = context.getExternalContext().getResourceAsStream("relatorio/Sgpd_Fisico.jasper");
					response.setHeader("Content-disposition", "attachment;filename=\"relatorio_Fisico.pdf\"");
		
					response.setContentType("application/pdf");
					ServletOutputStream servletOutputStream = response.getOutputStream();

					//Preenche e exibe o relatorio
					try{
						JasperRunManager.runReportToPdfStream(reportStream, servletOutputStream, mParametros, ds);
			
						context.responseComplete();
		    			servletOutputStream.flush();
		    			servletOutputStream.close();
					}catch(JRException e){
						facesMessages.add(FacesMessage.SEVERITY_ERROR, e.getMessage());
					}
				 }catch(IOException e){;
					facesMessages.add(FacesMessage.SEVERITY_ERROR, e.getMessage());
				 }			
				
				/*
				//Especifica qual o relatorio a ser aberto
				FacesContext context = FacesContext.getCurrentInstance();
				InputStream reportStream = context.getExternalContext().getResourceAsStream("relatorio/Sgpd_Fisico.jasper");		
				//Preenche e exibe o relatorio
				try{
					JasperPrint jp = JasperFillManager.fillReport(reportStream, mParametros, ds);
					JasperViewer.viewReport(jp, false);

				}catch(JRException e){
					facesMessages.add(FacesMessage.SEVERITY_ERROR, e.getMessage());
				}
				*/
			} else {
				facesMessages.add(FacesMessage.SEVERITY_ERROR, "Atencão: O Campo projeto deve ser selecionado!");
			}
		} else {
			facesMessages.add(FacesMessage.SEVERITY_ERROR, "Atencão: O Campo projeto deve ser selecionado!");
		}
	}
}
