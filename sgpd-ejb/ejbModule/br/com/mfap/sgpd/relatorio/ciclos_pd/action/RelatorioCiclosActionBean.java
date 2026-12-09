package br.com.mfap.sgpd.relatorio.ciclos_pd.action;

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
import br.com.mfap.sgpd.relatorio.ciclos_pd.facade.RelatorioCiclos;
import br.com.mfap.sgpd.relatorio.ciclos_pd.facade.RelatorioCiclosMemoria;

@Stateful @Name("relatorioCiclos") @Scope(ScopeType.CONVERSATION)
public class RelatorioCiclosActionBean implements RelatorioCiclosAction {
//##############################################################################################################################	
	//Lista de Ciclos
	private List<Ciclo> cicloList;
	@Begin(join=true, flushMode=FlushModeType.MANUAL)
	public List<Ciclo> getCicloList() {
		
		if(cicloList == null) {
			cicloList = em.createQuery("SELECT   c   " +
					                   "FROM Ciclo c " +
					                   "ORDER BY c.id  ").getResultList();
			Ciclo cTodos = new Ciclo();
			cTodos.setSigla("Todos os Ciclos");
			cTodos.setId(0);
			cicloList.add(0, cTodos);
			if (cicloList.size() > 0) { cicloSelected = cicloList.get(0); }			
		}
		
		return cicloList;
	}
	
	//Ciclo selecionado
	private Ciclo cicloSelected;
	public Ciclo getCiclo() { return cicloSelected; }
	public void setCiclo(Ciclo cicloSelected) {
		if(this.cicloSelected == null || (! this.cicloSelected.equals(cicloSelected))) {
			this.cicloSelected = cicloSelected;
		}
	}
	
//##############################################################################################################################		
	//Abrir relatório Geral
	public void AbrirRelatorioGeral() throws IOException{
		
		//Obtem Dados do relatorio
		if(cicloSelected.getId() != 0) {
	        RelatorioCiclos bc = new RelatorioCiclos();
	        
	        if (cicloSelected == null) bc.setCiclo(0);
	        else bc.setCiclo(cicloSelected.getId());
	        
	        bc.PreparaDadosFisico();
	        bc.Relatorio();
			List lDados = bc.getDados();
			
			//Preenche Datasource do relatario com os dados
			JRBeanCollectionDataSource ds = new JRBeanCollectionDataSource(lDados);
			//Prepara lista de parametros
			Map mParametros = new HashMap();
			
			mParametros.put("Ciclo", cicloSelected.getSigla());
			
			//Preenche Datasource do relatario com os dados
			mParametros.put("Sub_DS_Geral",(java.util.Collection) bc.getDados());
			mParametros.put("Sub_DS_Coord",(java.util.Collection) bc.getDados());
			mParametros.put("Sub_DS_Proc",(java.util.Collection) bc.getDados());
			mParametros.put("Sub_DS_Prop",(java.util.Collection) bc.getDados());
			mParametros.put("Sub_DS_Sub1",(java.util.Collection) bc.getDados());
			mParametros.put("Sub_DS_Sub2",(java.util.Collection) bc.getDados());
			mParametros.put("Sub_DS_Exec",(java.util.Collection) bc.getDados());
			
			//Especifica qual o relatorio a ser aberto
			FacesContext context = FacesContext.getCurrentInstance();
			HttpServletResponse response = (HttpServletResponse) context.
			getExternalContext().getResponse();
			
			InputStream reportStream = context.getExternalContext().getResourceAsStream("relatorio/Sgpd_CiclosPd.jasper");		
			response.setHeader("Content-disposition", "attachment;filename=\"relatorio_CiclosPd.pdf\"");
			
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
			facesMessages.add(FacesMessage.SEVERITY_ERROR, "Atencão: O Campo Ciclo deve ser selecionado!");
		}
		
	}

//##############################################################################################################################		
	
	public void AbrirRelatorioMemoria() throws IOException{
		// TODO Auto-generated method stub
		//Obtem Dados do relatorio
		if(cicloSelected.getId() != 0) {
	        RelatorioCiclosMemoria bc = new RelatorioCiclosMemoria();
	        
	        if (cicloSelected == null) bc.setCiclo(0);
	        else bc.setCiclo(cicloSelected.getId());
	        
	        bc.PreparaDadosFisico();
	        bc.Relatorio();
			List lDados = bc.getDados();
			
			//Preenche Datasource do relatario com os dados
			JRBeanCollectionDataSource ds = new JRBeanCollectionDataSource(lDados);
			//Prepara lista de parametros
			Map mParametros = new HashMap();
			
			mParametros.put("ciclo", cicloSelected.getSigla());
			
			//Preenche Datasource do relatario com os dados

			
			//Especifica qual o relatorio a ser aberto
			FacesContext context = FacesContext.getCurrentInstance();
			HttpServletResponse response = (HttpServletResponse) context.
			getExternalContext().getResponse();
			
			InputStream reportStream = context.getExternalContext().getResourceAsStream("relatorio/Sgpd_CiclosPdMemorias.jasper");		
			response.setHeader("Content-disposition", "attachment;filename=\"relatorio_CiclosPdMemorias.pdf\"");
			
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
			facesMessages.add(FacesMessage.SEVERITY_ERROR, "Atencão: O Campo Ciclo deve ser selecionado!");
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
