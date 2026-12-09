package br.com.mfap.sgpd.XML.projeto.exportacao.action;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

import br.com.mfap.sgpd.XML.projeto.exportacao.model.DadosMovimentacaoFinanceira;
import enove.Util;

public class ProjetoExportacao_MovimentacaoFinanceira {
	private static String Trata(String Entrada) {
		return Entrada;
	}
	
	public static byte[] MontaStringXML(DadosMovimentacaoFinanceira oMovFinanceira) {
		DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
	    factory.setValidating(false);
	    factory.setNamespaceAware(false);
	    DocumentBuilder builder = null;    
	    Document Documento = null;
	    try {
		    builder = factory.newDocumentBuilder();
		    Documento = builder.newDocument();
		    XML_PED(Documento,oMovFinanceira);
		    Documento.getDocumentElement().normalize();
		    return Util.getStringFromDocument(Documento).getBytes(Util.ISO8859());
	    } catch (Exception e) {
	    	return (("Erro ao montar XML: " + e.getMessage()).getBytes(Util.ISO8859()));
	    }	    
	}

	//*** XML -> PED **************************************************************************************************
	public static void XML_PED(Document Documento, DadosMovimentacaoFinanceira oMovFinanceira) {
		Element PED = (Element)Documento.createElement("PED");
		try {	    
			PED.setAttribute("CodigoEmpresa", oMovFinanceira.getCodEmpresa());
			PED.setAttribute("Tipo", "MOVIMENTACAOFINANCEIRA");
			XML_MovFinEmpresa(PED, oMovFinanceira);
	    } catch (Exception e) {
	    	PED.setTextContent( Trata("Erro ao gerar a tag PED: " + e.getMessage()) );
	    }
		Documento.appendChild(PED);	    
	}

	//*** XML -> PED -> PD_MovFinEmpresa ********************************************************************************	
	public static void XML_MovFinEmpresa(Element PED, DadosMovimentacaoFinanceira oMovFinanceira) {
	    Node MovFinEmpresa = PED.getOwnerDocument().createElement("PD_MovFinEmpresa");
	    try {
	    	
	    	Node CodEmpresa = PED.getOwnerDocument().createElement(         "CodEmpresa"         );
	    	Node MovFinMesRef = PED.getOwnerDocument().createElement(       "MovFinMesRef"       );
	    	Node VlrRolMesRef = PED.getOwnerDocument().createElement(       "VlrRolMesRef"       );
	    	Node VlrFNDCTMesRef = PED.getOwnerDocument().createElement(     "VlrFNDCTMesRef"     );
	    	Node VlrMMEMesRef = PED.getOwnerDocument().createElement(       "VlrMMEMesRef"       );
	    	Node VlrANEELMesRef = PED.getOwnerDocument().createElement(     "VlrANEELMesRef"     );
	    	Node SldMesAntMesRef = PED.getOwnerDocument().createElement(    "SldMesAntMesRef"    );
	    	Node LancANEELMesRef219 = PED.getOwnerDocument().createElement( "LancANEELMesRef219" );
	    	Node LancANEELMesRef316 = PED.getOwnerDocument().createElement( "LancANEELMesRef316" );
	    	Node VlrSELICMesRef = PED.getOwnerDocument().createElement(     "VlrSELICMesRef"     );
	    	Node SldTotPEDMesRef = PED.getOwnerDocument().createElement(    "SldTotPEDMesRef"    );
	    	
	    	CodEmpresa.setTextContent      ( Trata( oMovFinanceira.getCodEmpresa() ) );
	    	MovFinMesRef.setTextContent      ( Trata( oMovFinanceira.getMovFinMesRef() ) );
	    	VlrRolMesRef.setTextContent      ( Trata( oMovFinanceira.getVlrRolMesRefFormatado() ) );
	    	VlrFNDCTMesRef.setTextContent      ( Trata( oMovFinanceira.getVlrFNDCTMesRefFormatado() ) );
	    	VlrMMEMesRef.setTextContent      ( Trata( oMovFinanceira.getVlrMMEMesRefFormatado() ) );
	    	VlrANEELMesRef.setTextContent      ( Trata( oMovFinanceira.getVlrANEELMesRefFormatado() ) );
	    	SldMesAntMesRef.setTextContent      ( Trata( oMovFinanceira.getSldMesAntMesRefFormatado() ) );
	    	LancANEELMesRef219.setTextContent      ( Trata( oMovFinanceira.getLancANEELMesRef219Formatado() ) );
	    	LancANEELMesRef316.setTextContent      ( Trata( oMovFinanceira.getLancANEELMesRef316Formatado() ) );
	    	VlrSELICMesRef.setTextContent      ( Trata( oMovFinanceira.getVlrSELICMesRefFormatado() ) );
	    	SldTotPEDMesRef.setTextContent      ( Trata( oMovFinanceira.getSldTotPEDMesRefFormatado() ) );
	    	
	    	MovFinEmpresa.appendChild(CodEmpresa);
	    	MovFinEmpresa.appendChild(MovFinMesRef);
	    	MovFinEmpresa.appendChild(VlrRolMesRef);
	    	MovFinEmpresa.appendChild(VlrFNDCTMesRef);
	    	MovFinEmpresa.appendChild(VlrMMEMesRef);
	    	MovFinEmpresa.appendChild(VlrANEELMesRef);
	    	MovFinEmpresa.appendChild(SldMesAntMesRef);
	    	MovFinEmpresa.appendChild(LancANEELMesRef219);
	    	MovFinEmpresa.appendChild(LancANEELMesRef316);
	    	MovFinEmpresa.appendChild(VlrSELICMesRef);
	    	MovFinEmpresa.appendChild(SldTotPEDMesRef);
    	} catch (Exception e) {
    		MovFinEmpresa.setTextContent( Trata("Erro ao gerar a tag PED: " + e.getMessage()) );
    	}
    	PED.appendChild(MovFinEmpresa);	    	    	
	}
}
