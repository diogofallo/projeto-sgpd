package br.com.mfap.sgpd.XML.projeto.exportacao.action;

import java.io.OutputStream;

import javax.faces.context.FacesContext;
import javax.servlet.http.HttpServletResponse;

import org.jboss.seam.Component;

import br.com.mfap.sgpd.login.action.Login;
import br.com.mfap.sgpd.prj.projeto.model.PrjProjeto;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import org.w3c.dom.Document;

import br.com.mfap.sgpd.XML.gestao.mov_financeira.action.MovFinancCcpdBean;
import br.com.mfap.sgpd.XML.projeto.exportacao.facade.*;
import br.com.mfap.sgpd.XML.projeto.exportacao.model.DadosProjeto;
import br.com.mfap.sgpd.XML.projeto.prorrogacao.action.PdProjetoProrrogacaoBean;
import br.com.mfap.sgpd.XML.projeto.inic_execucao.action.InicExecProjetoBean;
import br.com.mfap.sgpd.XML.projeto.interesse.action.ProjetoInteresseBean;
import enove.Util;

public class ProjetoExportacaoBean {	
	private ProjetoExportacaoFacade facade;
	public ProjetoExportacaoBean() { 
		facade = new ProjetoExportacaoFacade();
	}
	
	public void exporta_projeto_geral() throws Exception {
		PrjProjeto prj = (PrjProjeto)Component.getInstance("prj.ativo");
		String sEmpresa = facade.getCodEmpresa(prj.getId());
		exporta("APLPED" + sEmpresa + "_PROJETOPED_0001_S01.xml", 
				ProjetoExportacao_ProjetoGeral.MontaStringXML(facade.getDadosProjeto(prj.getId(),0)));
	}	
	public void exporta_projeto_interesse() throws Exception {
		int nProjeto;		 
		ProjetoInteresseBean interesse = (ProjetoInteresseBean)Component.getInstance("ProjetoInteresseBean");
		if (interesse != null) {			
			nProjeto = interesse.getCamposModel().getId();
	    } else {
	    	PrjProjeto prj = (PrjProjeto)Component.getInstance("prj.ativo");
	    	if (prj != null)
				nProjeto = prj.getId();
	    	else
	    		nProjeto = 0;
		}
		String sEmpresa = facade.getCodEmpresa(nProjeto);
		exporta("APLPED" + sEmpresa + "_INTERESSEPROJETOPED_0001_S01.xml", 
				ProjetoExportacao_ProjetoInteresse.MontaStringXML(facade.getDadosProjeto(nProjeto, 0)));
	}
	public void exporta_projeto_inicioexecucao() throws Exception {
		int nProjeto;
		InicExecProjetoBean inicexec = (InicExecProjetoBean)Component.getInstance("InicExecProjetoBean");
		if (inicexec != null) {			
			nProjeto = inicexec.getCampos().getId();
	    } else {
	    	PrjProjeto prj = (PrjProjeto)Component.getInstance("prj.ativo");
	    	if (prj != null)
				nProjeto = prj.getId();
	    	else
	    		nProjeto = 0;
		}
		String sEmpresa = facade.getCodEmpresa(nProjeto);
		exporta("APLPED" + sEmpresa + "_INICIOEXECUCAOPROJETO_0001_S01.xml",
				ProjetoExportacao_ProjetoInicioExecucao.MontaStringXML(facade.getDadosProjeto(nProjeto, 0)));
	}
	public void exporta_projeto_prazoprorrogacao() throws Exception {
		int nProjeto;
		int duracaoAtual = 0;
		
		PdProjetoProrrogacaoBean prorrogacao = (PdProjetoProrrogacaoBean)Component.getInstance("PdProjetoProrrogacaoBean");
		if (prorrogacao != null) {			
			nProjeto = prorrogacao.getCampos().getId();
			duracaoAtual = prorrogacao.getCampos().getDuracaoAtual();
	    } else {
	    	PrjProjeto prj = (PrjProjeto)Component.getInstance("prj.ativo");
	    	if (prj != null)
				nProjeto = prj.getId();
	    	else
	    		nProjeto = 0;
		}
		String sEmpresa = facade.getCodEmpresa(nProjeto);
		exporta("APLPED" + sEmpresa + "_PRORROGAEXECUCAOPROJETO_0001_S01.xml", 
				ProjetoExportacao_ProjetoPrazoProrrogacao.MontaStringXML(facade.getDadosProjeto(nProjeto, duracaoAtual)));
	}
	public void exporta_movimentacao_financeira() throws Exception {
		MovFinancCcpdBean movfin = (MovFinancCcpdBean)Component.getInstance("MFCCPDBean");
		int nMovFin;
		if (movfin != null)			
			nMovFin = movfin.getCampos().getId();
		else
			nMovFin = 0;		
		String sEmpresa = facade.getCodEmpresa(0);
		exporta("APLPED" + sEmpresa + "_MOVIMENTACAOFINANCEIRA_0001_S01.xml", 
				ProjetoExportacao_MovimentacaoFinanceira.MontaStringXML(facade.getDadosMovimentacaoFinanceira(nMovFin)));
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
