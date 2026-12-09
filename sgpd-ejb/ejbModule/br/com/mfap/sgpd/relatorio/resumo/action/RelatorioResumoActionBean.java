package br.com.mfap.sgpd.relatorio.resumo.action;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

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
import br.com.mfap.sgpd.cadastro.grupoprojeto.model.Projeto;
import br.com.mfap.sgpd.prj.projeto.model.PrjProjeto;
import br.com.mfap.sgpd.relatorio.resumo.facade.RelatorioResumoGeral;
import br.com.mfap.sgpd.relatorio.resumo.facade.RelatorioResumoCiclo;

@Stateful @Name("relatorioResumo") @Scope(ScopeType.CONVERSATION)
public class RelatorioResumoActionBean implements RelatorioResumoAction {

//##############################################################################################################################		
	//Lista de Projetos
	private List<PrjProjeto> projetoList;
	public List<PrjProjeto> getProjetoList() {
		if(projetoList == null) {
			 
			String sSQL = "SELECT a                         " +
			   	   "FROM PrjProjeto a         	     		" +
			   	   "WHERE a in(                      		" +
			   	   "	    Select b.projeto         		" +
			   	   "		From PrjCicloProjeto b,  		" +
			   	   "			 CicloProjeto c      		" +
			   	   "		Where b = c.prjCicloProjeto)    " +
			   	   "ORDER BY a.nome                       	";
			projetoList = em.createQuery(sSQL).getResultList();
			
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
	//Abrir relatório Geral
	public void AbrirRelatorioGeral() throws IOException{
		//Obtem Dados do relatorio
		if(projetoSelected.getId() != 0) {
			RelatorioResumoGeral rrg = new RelatorioResumoGeral();
	        
	        if (projetoSelected == null) rrg.setProjeto(0);
	        else rrg.setProjeto(projetoSelected.getId());
	        
	        rrg.PreparaDados();
	        rrg.Relatorio();
			List lDados = rrg.getDados();
			
			//Preenche Datasource do relatario com os dados
			JRBeanCollectionDataSource ds = new JRBeanCollectionDataSource(lDados);
			//Prepara lista de parametros
			Map mParametros = new HashMap();
			
			mParametros.put("projeto", projetoSelected.getNome());
			
			//Preenche Datasource do relatario com os dados
			mParametros.put("DS_Proj",(java.util.Collection) rrg.getDados());
			mParametros.put("DS_Dados",(java.util.Collection) rrg.getDadosEnt());
			mParametros.put("DS_Mem",(java.util.Collection) rrg.getDadosMem());
			
			//Especifica qual o relatorio a ser aberto
			FacesContext context = FacesContext.getCurrentInstance();
			HttpServletResponse response = (HttpServletResponse) context.
			getExternalContext().getResponse();
			
			InputStream reportStream = context.getExternalContext().getResourceAsStream("relatorio/Sgpd_ResumoGeral.jasper");		
			response.setHeader("Content-disposition", "attachment;filename=\"relatorio_ResumoGeral.pdf\"");
			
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
		}else {
			facesMessages.add(FacesMessage.SEVERITY_ERROR, "Atencão: O Campo Projeto deve ser selecionado!");
		}
	}

//##############################################################################################################################		
	//Abrir relatório Ciclos
	public void AbrirRelatorioCiclos() throws IOException{
		//Obtem Dados do relatorio
		if(projetoSelected.getId() != 0) {
			RelatorioResumoCiclo rrc = new RelatorioResumoCiclo();
	        
	        if (projetoSelected == null) rrc.setProjeto(0);
	        else rrc.setProjeto(projetoSelected.getId());
	        
	        rrc.PreparaDados();
	        rrc.Relatorio();
			List lDados = rrc.getDados();
			
			//Preenche Datasource do relatario com os dados
			JRBeanCollectionDataSource ds = new JRBeanCollectionDataSource(lDados);
			//Prepara lista de parametros
			Map mParametros = new HashMap();
			
			mParametros.put("projeto", projetoSelected.getNome());
			
			//Preenche Datasource do relatario com os dados
			mParametros.put("DS_Proj",(java.util.Collection) rrc.getDados());
			mParametros.put("DS_Dados",(java.util.Collection) rrc.getDadosEnt());
			
			//Especifica qual o relatorio a ser aberto
			FacesContext context = FacesContext.getCurrentInstance();
			HttpServletResponse response = (HttpServletResponse) context.
			getExternalContext().getResponse();
			
			InputStream reportStream = context.getExternalContext().getResourceAsStream("relatorio/Sgpd_ResumoCiclo.jasper");		
			response.setHeader("Content-disposition", "attachment;filename=\"relatorio_ResumoCiclo.pdf\"");
			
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
		}else {
			facesMessages.add(FacesMessage.SEVERITY_ERROR, "Atencão: O Campo Projeto deve ser selecionado!");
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
