package br.com.mfap.sgpd.XML.projeto.exportacao.action;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

import br.com.mfap.sgpd.XML.projeto.exportacao.model.DadosProjeto;
import enove.Util;

public class ProjetoExportacao_ProjetoInicioExecucao {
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
			PED.setAttribute("Tipo", "INICIOEXECUCAOPROJETO");
			XML_InicioExecProjeto(PED, oProjeto);
	    } catch (Exception e) {
	    	PED.setTextContent( Trata("Erro ao gerar a tag PED: " + e.getMessage()) );
	    }
		Documento.appendChild(PED);	    
	}

	//*** XML -> PED -> PD_InicioExecProjeto ********************************************************************************	
	public static void XML_InicioExecProjeto(Element PED, DadosProjeto oProjeto) {
	    Node InicioExecProjeto = PED.getOwnerDocument().createElement("PD_InicioExecProjeto");
	    try {    	
	    	XML_InicioExecProjeto_Projeto(InicioExecProjeto, oProjeto);	    	
    	} catch (Exception e) {
    		InicioExecProjeto.setTextContent( Trata("Erro ao gerar a tag PED: " + e.getMessage()) );
    	}
    	PED.appendChild(InicioExecProjeto);	    	    	
	}
	//*** XML -> PED -> PD_InicioExecProjeto -> Projeto ********************************************************************
	public static void XML_InicioExecProjeto_Projeto(Node InicioExecProjeto, DadosProjeto oProjeto) {
	    Node Projeto = InicioExecProjeto.getOwnerDocument().createElement("Projeto");
	    try {
	    	Node CodProjeto = InicioExecProjeto.getOwnerDocument().createElement(        "CodProjeto"        );
	    	Node DataIniProjeto = InicioExecProjeto.getOwnerDocument().createElement(    "DataIniProjeto"    );
	    	Node DirPropIntProjeto = InicioExecProjeto.getOwnerDocument().createElement( "DirPropIntProjeto" );
	    	
	    	CodProjeto.setTextContent        ( Trata( oProjeto.getCodProjeto()              ) );
	    	DataIniProjeto.setTextContent    ( Trata( oProjeto.getDataIniProjetoFormatado() ) );
	    	DirPropIntProjeto.setTextContent ( Trata( oProjeto.getDirPropIntProjeto()       ) );
	    	
	    	Projeto.appendChild(CodProjeto);
	    	Projeto.appendChild(DataIniProjeto);
	    	Projeto.appendChild(DirPropIntProjeto);
		} catch (Exception e) {
			InicioExecProjeto.setTextContent( Trata("Erro ao gerar a tag Projeto: " + e.getMessage()) );
		}
		InicioExecProjeto.appendChild(Projeto);
	}
}
