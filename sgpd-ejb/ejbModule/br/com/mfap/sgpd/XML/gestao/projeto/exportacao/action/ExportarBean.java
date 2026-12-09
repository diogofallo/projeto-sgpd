package br.com.mfap.sgpd.XML.gestao.projeto.exportacao.action;

import java.io.OutputStream;

import javax.faces.context.FacesContext;
import javax.servlet.http.HttpServletResponse;

import org.jboss.seam.Component;

import enove.Util;

import br.com.mfap.sgpd.XML.gestao.projeto.cadastro.projetobase.action.GestaoProjetoBean;
import br.com.mfap.sgpd.XML.gestao.projeto.exportacao.facade.ProjetoExportacaoDAO;
import br.com.mfap.sgpd.XML.projeto.exportacao.action.ProjetoExportacao_ProjetoGeral;
import br.com.mfap.sgpd.XML.projeto.exportacao.facade.ProjetoExportacaoFacade;
import br.com.mfap.sgpd.login.action.Login;
import br.com.mfap.sgpd.prj.projeto.model.PrjProjeto;

public class ExportarBean {
	
	private ProjetoExportacaoDAO facade;
	public ExportarBean() { 
		facade = new ProjetoExportacaoDAO();
	}
	public void exporta_projeto_geral() throws Exception {
		GestaoProjetoBean prj = (GestaoProjetoBean)Component.getInstance("GestaoProjetoBean");
		String sEmpresa = facade.getProjeto(prj.getGestaoAtivo().getId()).getSCodEmpresa();
		exporta("APLPED" + sEmpresa + "_PROJETOGESTAO_0001_S01.xml", 
				ProjetoExportacaoBean.MontaStringXML(facade.getProjeto(prj.getGestaoAtivo().getId())));
	}
	
	public void exporta(String sArquivoNome, byte[] data) throws Exception {
		Login login = (Login)Component.getInstance("login");		
		if (login != null && login.isLoggedIn()) { // && prj != null && prj.getId()>0) {	    
			HttpServletResponse response = (HttpServletResponse) FacesContext.getCurrentInstance().getExternalContext().getResponse();
			response.setContentType("text/xml");
			response.setCharacterEncoding(Util.ISO8859().name());
			response.setHeader("Content-Disposition", "attachment;filename=" + sArquivoNome); 
			response.setContentLength(data.length);				
			OutputStream out = response.getOutputStream();
			out.write(data);
			out.flush();
			out.close();
		}
		FacesContext.getCurrentInstance().responseComplete();				
	}
}
