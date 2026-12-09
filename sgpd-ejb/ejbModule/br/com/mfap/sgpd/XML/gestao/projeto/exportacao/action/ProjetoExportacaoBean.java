package br.com.mfap.sgpd.XML.gestao.projeto.exportacao.action;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

import br.com.mfap.sgpd.XML.gestao.projeto.exportacao.model.DadosProjeto;

import enove.Util;

public class ProjetoExportacaoBean {
	private static String Trata(String Entrada) {
		return Entrada;
	}

	public static void XMLProjetoBase(){
		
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
		    XML_Gestao(Documento, oProjeto);
		    Documento.getDocumentElement().normalize();
		    return Util.getStringFromDocument(Documento).getBytes(Util.ISO8859());
	    } catch (Exception e) {
	    	return (("Erro ao montar XML: " + e.getMessage()).getBytes(Util.ISO8859()));
	    }	    
	}
	
	// XML tag de cabeçalho
	public static void XML_Gestao(Document Documento, DadosProjeto oProjeto){
		Element Gestao = (Element)Documento.createElement("PED");
		try {
			Gestao.setAttribute("Tipo", "PROJETOGESTAO");
			Gestao.setAttribute("CodigoEmpresa", oProjeto.getSCodEmpresa());
			XML_ProjetoBase(Gestao, oProjeto);
		}catch (Exception e) {
			Gestao.setTextContent( Trata("Erro ao gerar a tag PED: " + e.getMessage()) );
		}
		Documento.appendChild(Gestao);	
	}
	
	//  XML -> PED -> PD_ProjetoGesta
	public static void XML_ProjetoBase(Element PED, DadosProjeto oProjeto){
		Node ProjetoBase = PED.getOwnerDocument().createElement("PD_ProjetoGestao");
		Node Duracao;
		Node CpfGerente;
		try{
			XML_Empresas(ProjetoBase, oProjeto);
			XML_Atividades(ProjetoBase, oProjeto);
			Duracao = PED.getOwnerDocument().createElement("Duracao");
			CpfGerente = PED.getOwnerDocument().createElement("CpfGerente");
			Duracao.setTextContent   ( Trata(String.valueOf(oProjeto.getNDuracao()) ) );
			CpfGerente.setTextContent   ( Trata( oProjeto.getSCpfGerente() ) );
			ProjetoBase.appendChild(Duracao);
			ProjetoBase.appendChild(CpfGerente);
			PED.appendChild(ProjetoBase);
		}catch (Exception e) {
			PED.setTextContent( Trata("Erro ao gerar a tag : PD_ProjetoGestao" + e.getMessage()) );
		}
	}
	
	//  XML -> PED -> PD_ProjetoGestao -> Empresas
	public static void XML_Empresas(Node PD_ProjetoGestao, DadosProjeto oProjeto){
		Node Empresas = PD_ProjetoGestao.getOwnerDocument().createElement("Empresas");
		Node Empresa;
		Node TipoEmpresa;
		Node CodEmpresa;
		try{
			for (int i=0; i < oProjeto.getLEquipeEmpresas().size(); i++){
		    		Empresa = PD_ProjetoGestao.getOwnerDocument().createElement("Empresa");
		    		CodEmpresa = PD_ProjetoGestao.getOwnerDocument().createElement("CodEmpresa");
		    		TipoEmpresa = PD_ProjetoGestao.getOwnerDocument().createElement("TipoEmpresa");
		    		CodEmpresa.setTextContent   ( Trata( oProjeto.getLEquipeEmpresas().get(i).getSCodEmpresa() ) ); // Empresa que fará o envio (formato 9999)
		    		TipoEmpresa.setTextContent ( Trata( oProjeto.getLEquipeEmpresas().get(i).getSTipoEmpresa() ) );   // "P" (Proponente) "C" (Cooperada) Só pode ter uma(1) proponente
		    		Empresa.appendChild(CodEmpresa);
		    		Empresa.appendChild(TipoEmpresa);
		    		XML_ProjetoEquipe_Empresas_Equipe(Empresa, i, oProjeto);
		    		XML_ProjetoEquipe_Empresas_Custos(Empresa, i, oProjeto);
		    		Empresas.appendChild(Empresa);
		    	}
			} catch (Exception e) {
				Empresas.setTextContent( Trata("Erro ao gerar a tag Empresas: " + e.getMessage()) );
			}
			PD_ProjetoGestao.appendChild(Empresas);
	}
	
	//*** XML -> PED -> PD_Equipe -> Empresas -> Equipe ***************************************************************
	public static void XML_ProjetoEquipe_Empresas_Equipe(Node Empresa, int nEmpresa, DadosProjeto oProjeto) {
	    Node Equipe = Empresa.getOwnerDocument().createElement("Equipe");
	    Node EquipeGestao;
	    Node NomeMbEqEmp;
	    Node CpfMbEqEmp;	    
	    try {
	    	for (int x=0;x<oProjeto.getLEquipeEmpresas().get(nEmpresa).getLEquipe().size();x++) {
	    		EquipeGestao = Empresa.getOwnerDocument().createElement("EquipeGestao");
	    		NomeMbEqEmp = Empresa.getOwnerDocument().createElement("NomeMbEqEmp");
	    		CpfMbEqEmp = Empresa.getOwnerDocument().createElement("CpfMbEqEmp");
	    		NomeMbEqEmp.setTextContent   ( Trata( oProjeto.getLEquipeEmpresas().get(nEmpresa).getLEquipe().get(x).getSNomeMb() ) );     // (max 200 caracteres) 
	    		CpfMbEqEmp.setTextContent ( Trata( oProjeto.getLEquipeEmpresas().get(nEmpresa).getLEquipe().get(x).getSCpfMb() ) );       // Fomato: 99999999999 (11 digitos)
	    		EquipeGestao.appendChild(NomeMbEqEmp);
	    		EquipeGestao.appendChild(CpfMbEqEmp);
	    		Equipe.appendChild(EquipeGestao);
	    	}
		} catch (Exception e) {
			Equipe.setTextContent( Trata("Erro ao gerar a tag Empresas-Equipe: " + e.getMessage()) );
		}
    	Empresa.appendChild(Equipe);
	}
	
	//*** XML -> PED -> PD_Equipe -> Empresas -> custos ***************************************************************
	public static void XML_ProjetoEquipe_Empresas_Custos(Node Empresa, int nEmpresa, DadosProjeto oProjeto) {
	    Node CustosContabeis = Empresa.getOwnerDocument().createElement("CustosContabeis");
	    Node CustoCatContabil;
	    Node CategoriaContabil;
	    Node CustoEmpresa;	    
	    try {
	    	for (int x=0;x<oProjeto.getLEquipeEmpresas().get(nEmpresa).getLCusto().size();x++) {
	    		CustoCatContabil = Empresa.getOwnerDocument().createElement("CustoCatContabil");
	    		CategoriaContabil = Empresa.getOwnerDocument().createElement("CategoriaContabil");
	    		CustoEmpresa = Empresa.getOwnerDocument().createElement("CustoEmpresa");
	    		CategoriaContabil.setTextContent   ( Trata( oProjeto.getLEquipeEmpresas().get(nEmpresa).getLCusto().get(x).getSCodContabil() ) );
	    		CustoEmpresa.setTextContent ( Trata( String.valueOf(oProjeto.getLEquipeEmpresas().get(nEmpresa).getLCusto().get(x).getNCusto() ) ) );  
	    		CustoCatContabil.appendChild(CategoriaContabil);
	    		CustoCatContabil.appendChild(CustoEmpresa);
	    		CustosContabeis.appendChild(CustoCatContabil);
	    	}
		} catch (Exception e) {
			CustosContabeis.setTextContent( Trata("Erro ao gerar a tag Empresas-Equipe: " + e.getMessage()) );
		}
    	Empresa.appendChild(CustosContabeis);
	}
	
	//*** XML -> PED -> PD_ProjetoGestao -> atividades **********************
	public static void XML_Atividades(Node PD_ProjetoGestao, DadosProjeto oProjeto){
		Node Atividades = PD_ProjetoGestao.getOwnerDocument().createElement("Atividades");
		Node Atividade;
		Node TipoAtividade;
		Node DescAtividade;
		Node CustoAtividade;
		try{
			for(int i=0;i<oProjeto.getLAtividades().size();i++){
				Atividade = PD_ProjetoGestao.getOwnerDocument().createElement("Atividade");
				TipoAtividade = PD_ProjetoGestao.getOwnerDocument().createElement("TipoAtividade");
				DescAtividade = PD_ProjetoGestao.getOwnerDocument().createElement("DescAtividade");
				CustoAtividade = PD_ProjetoGestao.getOwnerDocument().createElement("CustoAtividade");
				TipoAtividade.setTextContent ( Trata( String.valueOf(oProjeto.getLAtividades().get(i).getSCodAtividade() ) ) );
				DescAtividade.setTextContent ( Trata( String.valueOf(oProjeto.getLAtividades().get(i).getSDescricaoAtividade() ) ) );  
				CustoAtividade.setTextContent ( Trata( String.valueOf(oProjeto.getLAtividades().get(i).getNValor() ) ) );  
				Atividade.appendChild(TipoAtividade);
				Atividade.appendChild(DescAtividade);
				Atividade.appendChild(CustoAtividade);
				Atividades.appendChild(Atividade);
			}
			}catch (Exception e) {
				Atividades.setTextContent( Trata("Erro ao gerar a tag Empresas-Equipe: " + e.getMessage()) );
			}
			PD_ProjetoGestao.appendChild(Atividades);
		}
}
