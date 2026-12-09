package br.com.mfap.sgpd.XML.projeto.exportacao.action;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

import br.com.mfap.sgpd.XML.projeto.exportacao.model.DadosProjeto;
import enove.Util;

public class ProjetoExportacao_ProjetoInteresse {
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
			PED.setAttribute("Tipo", "INTERESSEPROJETOPED");
			XML_InteresseProjeto(PED, oProjeto);
	    } catch (Exception e) {
	    	PED.setTextContent( Trata("Erro ao gerar a tag PED: " + e.getMessage()) );
	    }
		Documento.appendChild(PED);	    
	}

	//*** XML -> PED -> PD_InteresseProjeto ********************************************************************************	
	public static void XML_InteresseProjeto(Element PED, DadosProjeto oProjeto) {
	    Node InteresseProjeto = PED.getOwnerDocument().createElement("PD_InteresseProjeto");
	    try {    	
	    	XML_InteresseProjeto_Projeto(InteresseProjeto, oProjeto);	    	
    	} catch (Exception e) {
    		InteresseProjeto.setTextContent( Trata("Erro ao gerar a tag PED: " + e.getMessage()) );
    	}
    	PED.appendChild(InteresseProjeto);	    	    	
	}
	//*** XML -> PED -> PD_InteresseProjeto -> Projeto ********************************************************************
	public static void XML_InteresseProjeto_Projeto(Node InteresseProjeto, DadosProjeto oProjeto) {
	    Node Projeto = InteresseProjeto.getOwnerDocument().createElement("Projeto");
	    try {
	    	Node CodProjeto = InteresseProjeto.getOwnerDocument().createElement(        "CodProjeto" );
	    	Node Interesse = InteresseProjeto.getOwnerDocument().createElement(    "Interesse"  );
	    	
	    	CodProjeto.setTextContent ( Trata( oProjeto.getCodProjeto() ) );
	    	Interesse.setTextContent  ( Trata( oProjeto.getInteresse()  ) );
	    	
	    	Projeto.appendChild(CodProjeto);
	    	Projeto.appendChild(Interesse);
		} catch (Exception e) {
			InteresseProjeto.setTextContent( Trata("Erro ao gerar a tag Projeto: " + e.getMessage()) );
		}
		InteresseProjeto.appendChild(Projeto);
	}
}
