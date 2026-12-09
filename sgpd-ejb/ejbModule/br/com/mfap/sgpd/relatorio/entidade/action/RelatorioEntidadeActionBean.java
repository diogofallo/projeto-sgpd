package br.com.mfap.sgpd.relatorio.entidade.action;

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
import javax.persistence.Query;
import javax.servlet.http.HttpServletRequest;

import org.jboss.seam.Component;

import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperExportManager;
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

import sun.print.resources.serviceui;

import com.sun.mail.iap.Response;

import br.com.mfap.sgpd.prj.entidade.model.PrjEntidade;
import br.com.mfap.sgpd.prj.entidade.model.PrjProjetoEntidade;
import br.com.mfap.sgpd.prj.projeto.model.PrjProjeto;
import br.com.mfap.sgpd.relatorio.entidade.facade.RelatorioEntidade;
import br.com.mfap.sgpd.relatorio.entidade.model.RelatorioEntidadeDados;
import br.com.mfap.sgpd.cadastro.grupoprojeto.model.Projeto;
import br.com.mfap.sgpd.prj.participante.model.PrjProjetoParticipante;
import br.com.mfap.sgpd.prj.pessoa.model.PrjPessoa;
import br.com.mfap.sgpd.relatorio.entidade.model.RelatorioEntidadeDados;
import br.com.mfap.sgpd.relatorio.fiscal.facade.RelatorioFiscal;

@Stateful @Name("relatorioEntidade") @Scope(ScopeType.CONVERSATION)
public class RelatorioEntidadeActionBean implements RelatorioEntidadeAction {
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
					sSQL = "SELECT p                            " +
				    	   "FROM   PrjProjeto    p,         	" +
				    	   "       ProjetoPrjProjeto ppp,   	" +
				    	   "       Projeto gp   		   		" +
				    	   "WHERE  p  = ppp.prjProjeto and 	    " +
				    	   "       gp = ppp.projeto   and	    " +
				    	   "       gp = :grupo                  " +
				    	   "ORDER BY p.nome                 	"; 
					projetoList = em.createQuery(sSQL).setParameter("grupo", grupoSelected).getResultList();
				} else {
					sSQL = "SELECT p                    " +
					   	   "FROM PrjProjeto p         	" +
					       "ORDER BY p.nome             "; 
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
				
					sSQL = "SELECT pe                        " +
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
		}
	}
	
//##############################################################################################################################
    //Abrir relatório mensal
	
	public void AbrirRelatorio() throws IOException{
		//Obtem Dados do relatorio
        RelatorioEntidade bc = new RelatorioEntidade();

        if (grupoSelected == null) bc.setGrupo(0);
        else bc.setGrupo(grupoSelected.getId());
        if (projetoSelected == null) bc.setProjeto(0);
        else bc.setProjeto(projetoSelected.getId());
        if (entidadeSelected == null) bc.setEntidade("");
        else bc.setEntidade(entidadeSelected.getId());
        
        
        bc.PreparaDados_Entidade();
        bc.Relatorio_Geral();
		List lDados = bc.getDados();
		
		if(lDados.size() != 0){
			//Preenche Datasource do relatario com os dados
			JRBeanCollectionDataSource ds = new JRBeanCollectionDataSource(lDados);
			//Prepara lista de parametros
			Map mParametros = new HashMap();
			mParametros.put("Grupo", grupoSelected.getTitulo());
			mParametros.put("Projeto", projetoSelected.getNome());
			mParametros.put("Entidade", entidadeSelected.getRazaoSocial());
		
			//Especifica qual o relatorio a ser aberto
			FacesContext context = FacesContext.getCurrentInstance();
			HttpServletResponse response = (HttpServletResponse) context.
			getExternalContext().getResponse();
			
			InputStream reportStream = context.getExternalContext().getResourceAsStream("relatorio/Sgpd_Entidades.jasper");		
			response.setHeader("Content-disposition", "attachment;filename=\"relatorio_Entidades.pdf\"");
			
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
			facesMessages.add(FacesMessage.SEVERITY_ERROR, "Atencão: Dados não encotrados!");
		}
	}
//##############################################################################################################################	
	//Este codigo deve estar aqui para funcionar
	@Remove @Destroy
	public void destroy() { }
	
	protected EntityManager getEM() {
		return (EntityManager) Component.getInstance("em");
	}
	
	//Gerenciador do Hibernate (fara as consultas)
	@PersistenceContext
	private EntityManager em;
    //Mensagens de erros
	@In
	private FacesMessages facesMessages;
}
