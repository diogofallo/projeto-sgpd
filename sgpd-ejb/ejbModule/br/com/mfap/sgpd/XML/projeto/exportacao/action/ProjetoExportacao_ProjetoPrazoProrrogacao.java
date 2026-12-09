package br.com.mfap.sgpd.XML.projeto.exportacao.action;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

import br.com.mfap.sgpd.XML.projeto.exportacao.model.DadosProjeto;
import enove.Util;

public class ProjetoExportacao_ProjetoPrazoProrrogacao {
	private static String Trata(String Entrada) {
		return Entrada;
	}
	
	public static byte[] MontaStringXML(DadosProjeto oProjeto) {
		DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
	    factory.setValidating(false);
	    factory.setNamespaceAware(false);
	    DocumentBuilder builder = null;    
	    Document Documento = null;
	    try {
		    builder = factory.newDocumentBuilder();
		    Documento = builder.newDocument();
		    XML_PED(Documento,oProjeto);
		    Documento.getDocumentElement().normalize();
		    return Util.getStringFromDocument(Documento).getBytes(Util.ISO8859());
	    } catch (Exception e) {
	    	return (("Erro ao montar XML: " + e.getMessage()).getBytes(Util.ISO8859()));
	    }	    
	}

	//*** XML -> PED **************************************************************************************************
	public static void XML_PED(Document Documento, DadosProjeto oProjeto) {
		Element PED = (Element)Documento.createElement("PED");
		try {	    
			PED.setAttribute("CodigoEmpresa", oProjeto.getCodEmpresa());
			PED.setAttribute("Tipo", "PRORROGAEXECUCAOPROJETO");
			XML_PrazoExecProjeto(PED, oProjeto);
	    } catch (Exception e) {
	    	PED.setTextContent( Trata("Erro ao gerar a tag PED: " + e.getMessage()) );
	    }
		Documento.appendChild(PED);	    
	}

	//*** XML -> PED -> PD_PrazoExecProjeto ********************************************************************************	
	public static void XML_PrazoExecProjeto(Element PED, DadosProjeto oProjeto) {
	    Node PrazoExecProjeto = PED.getOwnerDocument().createElement("PD_PrazoExecProjeto");
	    try {    	
	    	XML_PrazoExecProjeto_Projeto(PrazoExecProjeto, oProjeto);	    	
    	} catch (Exception e) {
    		PrazoExecProjeto.setTextContent( Trata("Erro ao gerar a tag PED: " + e.getMessage()) );
    	}
    	PED.appendChild(PrazoExecProjeto);	    	    	
	}
	//*** XML -> PED -> PD_PrazoExecProjeto -> Projeto ********************************************************************
	public static void XML_PrazoExecProjeto_Projeto(Node PrazoExecProjeto, DadosProjeto oProjeto) {
	    Node Projeto = PrazoExecProjeto.getOwnerDocument().createElement("Projeto");
	    try {
	    	Node CodProjeto = PrazoExecProjeto.getOwnerDocument().createElement( "CodProjeto" );
	    	Node Duracao = PrazoExecProjeto.getOwnerDocument().createElement(    "Duracao"    );
	    	
	    	CodProjeto.setTextContent ( Trata( oProjeto.getCodProjeto()                  ) );
	    	Duracao.setTextContent    ( Trata( String.valueOf(oProjeto.getNovaDuracao()) ) );
	    	
	    	Projeto.appendChild(CodProjeto);
	    	Projeto.appendChild(Duracao);
		} catch (Exception e) {
			PrazoExecProjeto.setTextContent( Trata("Erro ao gerar a tag Projeto: " + e.getMessage()) );
		}
		PrazoExecProjeto.appendChild(Projeto);
	}
}
