package br.com.mfap.sgpd.XML.projeto.exportacao.action;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

import br.com.mfap.sgpd.XML.projeto.exportacao.model.DadosProjeto;
import enove.Util;

public class ProjetoExportacao_ProjetoGeral {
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
			PED.setAttribute("Tipo", "PROJETOPED");
			PED.setAttribute("CodigoEmpresa", oProjeto.getCodEmpresa());
			XML_ProjetoBase(PED, oProjeto);
			XML_Equipe(PED, oProjeto);
			XML_Recursos(PED, oProjeto);
	    } catch (Exception e) {
	    	PED.setTextContent( Trata("Erro ao gerar a tag PED: " + e.getMessage()) );
	    }
		Documento.appendChild(PED);	    
	}

	//*** XML -> PED -> PD_ProjetoBase ********************************************************************************	
	public static void XML_ProjetoBase(Element PED, DadosProjeto oProjeto) {
	    Node ProjetoBase = PED.getOwnerDocument().createElement("PD_ProjetoBase");
	    try {
	    	
	    	Node AvIniANEEL = PED.getOwnerDocument().createElement(       "AvIniANEEL"       );
	    	Node Titulo = PED.getOwnerDocument().createElement(           "Titulo"           );
	    	Node Duracao = PED.getOwnerDocument().createElement(          "Duracao"          );
	    	Node Segmento = PED.getOwnerDocument().createElement(         "Segmento"         );
	    	Node CodTema = PED.getOwnerDocument().createElement(          "CodTema"          );
	    	Node OutroTema = PED.getOwnerDocument().createElement(        "OutroTema"        );
	    	Node FaseInovacao = PED.getOwnerDocument().createElement(     "FaseInovacao"     );
	    	Node TipoProduto = PED.getOwnerDocument().createElement(      "TipoProduto"      );
	    	Node DescricaoProduto = PED.getOwnerDocument().createElement( "DescricaoProduto" );
	    	Node Motivacao = PED.getOwnerDocument().createElement(        "Motivacao"        );
	    	Node Originalidade = PED.getOwnerDocument().createElement(    "Originalidade"    );
	    	Node Aplicabilidade = PED.getOwnerDocument().createElement(   "Aplicabilidade"   );
	    	Node Relevancia = PED.getOwnerDocument().createElement(       "Relevancia"       );
	    	Node RazoabCustos = PED.getOwnerDocument().createElement(     "RazoabCustos"     );
	    	Node PesqCorrelata = PED.getOwnerDocument().createElement(    "PesqCorrelata"    );
	    	
	    	AvIniANEEL.setTextContent      ( Trata( oProjeto.getAvIniANEEL() ) );  // "S" (Sim) "N" (Não)
	    	Titulo.setTextContent          ( Trata( oProjeto.getTitulo() ) ); // Título do projeto (max 200 caracteres)
	    	Duracao.setTextContent         ( Trata( String.valueOf(oProjeto.getDuracao()) ) ); // Duração em meses (max 60)
	    	Segmento.setTextContent        ( Trata( oProjeto.getSegmento() ) ); // "G" (Geração) "T" (Transmissão "D" Distribuição "C" (Comercialização) "X" (Indefinido" 
	    	CodTema.setTextContent         ( Trata( String.valueOf(oProjeto.getTemaId()) ) ); // Um dos códigos de Temas ANEEL
	    	OutroTema.setTextContent       ( Trata( oProjeto.getTemaOutro() ) );  // Se o tema for outro (Max 200 caracteres) senão EXCLUIR 
	    	FaseInovacao.setTextContent    ( Trata( oProjeto.getFaseInovacao() ) ); // "PB" "PA" "DE" "CS" "LP" "IM"
	    	TipoProduto.setTextContent     ( Trata( oProjeto.getTipoProduto() ) ); // "CM" "SW" "SM" "MS" "CD" "ME"
	    	DescricaoProduto.setTextContent( Trata( oProjeto.getDescricaoProduto() ) );  // (max 300 caracteres)
	    	Motivacao.setTextContent       ( Trata( oProjeto.getMotivacao() ) );  // (max 1000 caracteres)
	    	Originalidade.setTextContent   ( Trata( oProjeto.getOriginalidade() ) );  // (max 1000 caracteres)
	    	Aplicabilidade.setTextContent  ( Trata( oProjeto.getAplicabilidade() ) );  // (max 1000 caracteres)
	    	Relevancia.setTextContent      ( Trata( oProjeto.getRelevancia() ) );  // (max 1000 caracteres)
	    	RazoabCustos.setTextContent    ( Trata( oProjeto.getRazoabCustos() ) );  // (max 1000 caracteres)
	    	PesqCorrelata.setTextContent   ( Trata( oProjeto.getPesqCorrelata() ) );  // (max 1000 caracteres)
	    	
	    	ProjetoBase.appendChild(AvIniANEEL);
	    	ProjetoBase.appendChild(Titulo);
	    	ProjetoBase.appendChild(Duracao);
	    	ProjetoBase.appendChild(Segmento);
	    	ProjetoBase.appendChild(CodTema);
	    	ProjetoBase.appendChild(OutroTema); //Alteracao Aneel: if (oProjeto.getTemaOutro().length() > 0) 
	    	XML_ProjetoBase_SubTemas(ProjetoBase, oProjeto);	    	
	    	ProjetoBase.appendChild(FaseInovacao);
	    	ProjetoBase.appendChild(TipoProduto);
	    	ProjetoBase.appendChild(DescricaoProduto);
	    	ProjetoBase.appendChild(Motivacao);
	    	ProjetoBase.appendChild(Originalidade);
	    	ProjetoBase.appendChild(Aplicabilidade);
	    	ProjetoBase.appendChild(Relevancia);
	    	ProjetoBase.appendChild(RazoabCustos);
	    	ProjetoBase.appendChild(PesqCorrelata);
    	} catch (Exception e) {
    		ProjetoBase.setTextContent( Trata("Erro ao gerar a tag PED: " + e.getMessage()) );
    	}
    	PED.appendChild(ProjetoBase);	    	    	
	}
	//*** XML -> PED -> PD_ProjetoBase -> Subtemas ********************************************************************
	public static void XML_ProjetoBase_SubTemas(Node ProjetoBase, DadosProjeto oProjeto) {
	    Node Subtemas = ProjetoBase.getOwnerDocument().createElement("Subtemas");
	    Node Subtema;
	    Node CodSubtema;
	    Node OutroSubtema;
	    try {
	    	for (int x=0;x<oProjeto.getSubTemas().size();x++) { // Deve ter no minimo 1 e no maximo 5 subtemas !!!!!
	    		Subtema = ProjetoBase.getOwnerDocument().createElement("Subtema");
	    		CodSubtema = ProjetoBase.getOwnerDocument().createElement("CodSubtema");
	    		OutroSubtema = ProjetoBase.getOwnerDocument().createElement("OutroSubtema");
	    		CodSubtema.setTextContent   ( Trata( oProjeto.getSubTemas().get(x).getCodSubTema() ) ); // Um dos códigos de Temas ANEEL
	    		OutroSubtema.setTextContent ( Trata( oProjeto.getSubTemas().get(x).getOutroSubTema() ) );  // Se o tema for outro (Max 200 caracteres) senão EXCLUIR
	    		Subtema.appendChild(CodSubtema);
	    		Subtema.appendChild(OutroSubtema); //Alteração Aneel: if (oProjeto.getSubTemas().get(x).getOutroSubTema().length()>0) 
	    		Subtemas.appendChild(Subtema);	    		
	    	}
		} catch (Exception e) {
			Subtemas.setTextContent( Trata("Erro ao gerar a tag Subtemas: " + e.getMessage()) );
		}
    	ProjetoBase.appendChild(Subtemas);
	}

	//*** XML -> PED -> PD_Equipe *************************************************************************************
	public static void XML_Equipe(Element PED, DadosProjeto oProjeto) {
	    Node ProjetoEquipe = PED.getOwnerDocument().createElement("PD_Equipe");
	    try {
	    	XML_ProjetoEquipe_Empresas(ProjetoEquipe, oProjeto); //Proponente ou Cooperada
	    	XML_ProjetoEquipe_Executoras(ProjetoEquipe, oProjeto); //Executora ou Parceira
		} catch (Exception e) {
			ProjetoEquipe.setTextContent( Trata("Erro ao gerar a tag PD_Equipe: " + e.getMessage()) );
		}
    	PED.appendChild(ProjetoEquipe);
	}
	//*** XML -> PED -> PD_Equipe -> Empresas *************************************************************************
	public static void XML_ProjetoEquipe_Empresas(Node ProjetoEquipe, DadosProjeto oProjeto) { //Proponente ou Cooperada
	    Node Empresas = ProjetoEquipe.getOwnerDocument().createElement("Empresas");
	    Node Empresa;
	    Node CodEmpresa;
	    Node TipoEmpresa;	    
	    try {
	    	for (int x=0;x<oProjeto.getEquipeEmpresas().size();x++) {
	    		Empresa = ProjetoEquipe.getOwnerDocument().createElement("Empresa");
	    		CodEmpresa = ProjetoEquipe.getOwnerDocument().createElement("CodEmpresa");
	    		TipoEmpresa = ProjetoEquipe.getOwnerDocument().createElement("TipoEmpresa");
	    		CodEmpresa.setTextContent   ( Trata( oProjeto.getEquipeEmpresas().get(x).getCodEmpresa() ) ); // Empresa que fará o envio (formato 9999)
	    		TipoEmpresa.setTextContent ( Trata( oProjeto.getEquipeEmpresas().get(x).getTipoEmpresa() ) );   // "P" (Proponente) "C" (Cooperada) Só pode ter uma(1) proponente
	    		Empresa.appendChild(CodEmpresa);
	    		Empresa.appendChild(TipoEmpresa);
	    		XML_ProjetoEquipe_Empresas_Equipe(Empresa, x, oProjeto);
	    		Empresas.appendChild(Empresa);
	    		
	    	}
		} catch (Exception e) {
			Empresas.setTextContent( Trata("Erro ao gerar a tag Empresas: " + e.getMessage()) );
		}
    	ProjetoEquipe.appendChild(Empresas);
	}
	//*** XML -> PED -> PD_Equipe -> Empresas -> Equipe ***************************************************************
	public static void XML_ProjetoEquipe_Empresas_Equipe(Node Empresa, int nEmpresa, DadosProjeto oProjeto) {
	    Node Equipe = Empresa.getOwnerDocument().createElement("Equipe");
	    Node EquipeEmpresa;
	    Node NomeMbEqEmp;
	    Node CpfMbEqEmp;	    
	    Node TitulacaoMbEqEmp;
	    Node FuncaoMbEqEmp;
	    try {
	    	for (int x=0;x<oProjeto.getEquipeEmpresas().get(nEmpresa).getEquipe().size();x++) {
	    		EquipeEmpresa = Empresa.getOwnerDocument().createElement("EquipeEmpresa");
	    		NomeMbEqEmp = Empresa.getOwnerDocument().createElement("NomeMbEqEmp");
	    		CpfMbEqEmp = Empresa.getOwnerDocument().createElement("CpfMbEqEmp");
	    		TitulacaoMbEqEmp = Empresa.getOwnerDocument().createElement("TitulacaoMbEqEmp");
	    		FuncaoMbEqEmp = Empresa.getOwnerDocument().createElement("FuncaoMbEqEmp");
	    		NomeMbEqEmp.setTextContent   ( Trata( oProjeto.getEquipeEmpresas().get(nEmpresa).getEquipe().get(x).getNomeMb() ) );     // (max 200 caracteres) 
	    		CpfMbEqEmp.setTextContent ( Trata( oProjeto.getEquipeEmpresas().get(nEmpresa).getEquipe().get(x).getCpfMb() ) );       // Fomato: 99999999999 (11 digitos)
	    		TitulacaoMbEqEmp.setTextContent ( Trata( oProjeto.getEquipeEmpresas().get(nEmpresa).getEquipe().get(x).getTitulacaoMb() ) ); // "DO" "ME "ES" "SU" "TE"
	    		FuncaoMbEqEmp.setTextContent ( Trata( oProjeto.getEquipeEmpresas().get(nEmpresa).getEquipe().get(x).getFuncaoMb() ) );    // "CO" "GE" "PE" "AT" "AB" "AA" Só pode ter um Gerente "GE"
	    		EquipeEmpresa.appendChild(NomeMbEqEmp);
	    		EquipeEmpresa.appendChild(CpfMbEqEmp);
	    		EquipeEmpresa.appendChild(TitulacaoMbEqEmp);
	    		EquipeEmpresa.appendChild(FuncaoMbEqEmp);
	    		Equipe.appendChild(EquipeEmpresa);
	    		
	    	}
		} catch (Exception e) {
			Equipe.setTextContent( Trata("Erro ao gerar a tag Empresas-Equipe: " + e.getMessage()) );
		}
    	Empresa.appendChild(Equipe);
	}

	//*** XML -> PED -> PD_Equipe -> Executoras ***********************************************************************
	public static void XML_ProjetoEquipe_Executoras(Node ProjetoEquipe, DadosProjeto oProjeto) { //Executora ou Parceira
	    Node Executoras = ProjetoEquipe.getOwnerDocument().createElement("Executoras");
	    Node Executora;
	    Node CNPJExec;
	    Node RazaoSocialExec;	    	    
	    Node UfExec;
	    try {
	    	for (int x=0;x<oProjeto.getEquipeExecutoras().size();x++) { // Se nao tiver executoras, mantem so o "<Executoras>" mas vazia
	    		Executora = ProjetoEquipe.getOwnerDocument().createElement("Executora");
	    		CNPJExec = ProjetoEquipe.getOwnerDocument().createElement("CNPJExec");
	    		RazaoSocialExec = ProjetoEquipe.getOwnerDocument().createElement("RazaoSocialExec");
	    		UfExec = ProjetoEquipe.getOwnerDocument().createElement("UfExec");
	    		CNPJExec.setTextContent   ( Trata( oProjeto.getEquipeExecutoras().get(x).getCNPJExec() ) );       // Fomato: 99999999999999 (14 digitos)
	    		RazaoSocialExec.setTextContent   ( Trata( oProjeto.getEquipeExecutoras().get(x).getRazaoSocialExec() ) ); // (max 200 caracteres)
	    		UfExec.setTextContent   ( Trata( oProjeto.getEquipeExecutoras().get(x).getUfExec() ) );             // UF (2 caracteres)
	    		Executora.appendChild(CNPJExec);
	    		Executora.appendChild(RazaoSocialExec);
	    		Executora.appendChild(UfExec);
	    		XML_ProjetoEquipe_Executoras_Equipe(Executora, x, oProjeto);
	    		Executoras.appendChild(Executora);
	    	}
		} catch (Exception e) {
			Executoras.setTextContent( Trata("Erro ao gerar a tag Executoras: " + e.getMessage()) );
		}
    	ProjetoEquipe.appendChild(Executoras);
	}
	//*** XML -> PED -> PD_Equipe -> Executoras -> Equipe *************************************************************
	public static void XML_ProjetoEquipe_Executoras_Equipe(Node Executora, int nExecutora, DadosProjeto oProjeto) {
	    Node Equipe = Executora.getOwnerDocument().createElement("Equipe");
	    Node EquipeEmpresa;
	    Node NomeMbEqExec;
	    Node BRMbEqExec;	    
	    Node DocMbEqExec;
	    Node TitulacaoMbEqExec;
	    Node FuncaoMbEqExec;
	    try {
	    	for (int x=0;x<oProjeto.getEquipeExecutoras().get(nExecutora).getEquipe().size();x++) {
	    		EquipeEmpresa = Executora.getOwnerDocument().createElement("EquipeExec");
	    		NomeMbEqExec = Executora.getOwnerDocument().createElement("NomeMbEqExec");
	    		BRMbEqExec = Executora.getOwnerDocument().createElement("BRMbEqExec");
	    		DocMbEqExec = Executora.getOwnerDocument().createElement("DocMbEqExec");
	    		TitulacaoMbEqExec = Executora.getOwnerDocument().createElement("TitulacaoMbEqExec");
	    		FuncaoMbEqExec = Executora.getOwnerDocument().createElement("FuncaoMbEqExec");
	    		NomeMbEqExec.setTextContent   ( Trata( oProjeto.getEquipeExecutoras().get(nExecutora).getEquipe().get(x).getNomeMb() ) );     // (max 200 caracteres)
	    		BRMbEqExec.setTextContent ( Trata( oProjeto.getEquipeExecutoras().get(nExecutora).getEquipe().get(x).getBRMb() ) );         // Nac. Brasileira "S" (Sim) "N" (Não)
	    		DocMbEqExec.setTextContent ( Trata( oProjeto.getEquipeExecutoras().get(nExecutora).getEquipe().get(x).getDocMb() ) );        // Se Nac Brasil 99999999999 (11 caracteres) senão max 20 caracteres
	    		TitulacaoMbEqExec.setTextContent ( Trata( oProjeto.getEquipeExecutoras().get(nExecutora).getEquipe().get(x).getTitulacaoMb() ) ); // "DO" "ME "ES" "SU" "TE"
	    		FuncaoMbEqExec.setTextContent ( Trata( oProjeto.getEquipeExecutoras().get(nExecutora).getEquipe().get(x).getFuncaoMb() ) );    // "CO" "GE" "PE" "AT" "AB" "AA" Só pode ter um Coordenador "CO"
	    		EquipeEmpresa.appendChild(NomeMbEqExec);
	    		EquipeEmpresa.appendChild(BRMbEqExec);
	    		EquipeEmpresa.appendChild(DocMbEqExec);
	    		EquipeEmpresa.appendChild(TitulacaoMbEqExec);
	    		EquipeEmpresa.appendChild(FuncaoMbEqExec);
	    		Equipe.appendChild(EquipeEmpresa);	    		
	    	}
		} catch (Exception e) {
			Equipe.setTextContent( Trata("Erro ao gerar a tag Empresas-Equipe: " + e.getMessage()) );
		}
    	Executora.appendChild(Equipe);
	}

	//*** XML -> PED -> PD_Recursos ***********************************************************************************
	public static void XML_Recursos(Element PED, DadosProjeto oProjeto) {
	    Node ProjetoRecursos = PED.getOwnerDocument().createElement("PD_Recursos");
	    try {
	    	XML_ProjetoRecursos_Empresa(ProjetoRecursos, oProjeto);
	    	XML_ProjetoRecursos_Parceira(ProjetoRecursos, oProjeto);
		} catch (Exception e) {
			ProjetoRecursos.setTextContent( Trata("Erro ao gerar a tag PD_Recursos: " + e.getMessage()) );
		}
    	PED.appendChild(ProjetoRecursos);
	}
	//*** XML -> PED -> PD_Recursos -> RecursoEmpresa *****************************************************************
	public static void XML_ProjetoRecursos_Empresa(Node ProjetoRecursos, DadosProjeto oProjeto) {
		Node RecursoEmpresa;
	    Node CodEmpresa;
	    try {
	    	for (int x=0;x<oProjeto.getRecursoEmpresa().size();x++) {
	    		RecursoEmpresa = ProjetoRecursos.getOwnerDocument().createElement("RecursoEmpresa");
	    		CodEmpresa = ProjetoRecursos.getOwnerDocument().createElement("CodEmpresa");
	    		CodEmpresa.setTextContent   ( Trata( oProjeto.getRecursoEmpresa().get(x).getCodEmpresa() ) );
	    		RecursoEmpresa.appendChild(CodEmpresa); // Empresa que fará o envio (formato 9999)
	    		XML_ProjetoRecursos_Empresa_DestExecutora(RecursoEmpresa, x, oProjeto);
	    		XML_ProjetoRecursos_Empresa_DestPropria(RecursoEmpresa, x, oProjeto);
	    		ProjetoRecursos.appendChild(RecursoEmpresa);
	    	}
		} catch (Exception e) {
			RecursoEmpresa = ProjetoRecursos.getOwnerDocument().createElement("RecursoEmpresa");
			RecursoEmpresa.setTextContent( Trata("Erro ao gerar a tag Recursos - Empresa: " + e.getMessage()) );
			ProjetoRecursos.appendChild(RecursoEmpresa);
		}
	}
	//*** XML -> PED -> PD_Recursos -> RecursoEmpresa -> DestRecursoExec **********************************************
	public static void XML_ProjetoRecursos_Empresa_DestExecutora(Node RecursoEmpresa, int nEmpresa, DadosProjeto oProjeto) {
		Node DestRecursosExec;
	    Node CNPJExec;
	    try {
	    	for (int x=0;x<oProjeto.getRecursoEmpresa().get(nEmpresa).getDestRecursosExec().size();x++) {
	    		DestRecursosExec = RecursoEmpresa.getOwnerDocument().createElement("DestRecursosExec");
	    		CNPJExec = RecursoEmpresa.getOwnerDocument().createElement("CNPJExec");
	    		CNPJExec.setTextContent   ( Trata( oProjeto.getRecursoEmpresa().get(nEmpresa).getDestRecursosExec().get(x).getCNPJ() ) );
	    		DestRecursosExec.appendChild(CNPJExec);
	    		XML_ProjetoRecursos_Empresa_DestExecutora_Custo(DestRecursosExec, nEmpresa, x, oProjeto);
	    		RecursoEmpresa.appendChild(DestRecursosExec);
	    	}
		} catch (Exception e) {
			DestRecursosExec = RecursoEmpresa.getOwnerDocument().createElement("DestRecursosExec");
			DestRecursosExec.setTextContent( Trata("Erro ao gerar a tag Recursos - Empresa - DestinoExecutora: " + e.getMessage()) );
			RecursoEmpresa.appendChild(DestRecursosExec);
		}
	}
	//*** XML -> PED -> PD_Recursos -> RecursoEmpresa -> DestRecursoExec -> CustoCatContabilExec **********************
	public static void XML_ProjetoRecursos_Empresa_DestExecutora_Custo(Node DestRecursosExec, int nOrigem, int nDestino, DadosProjeto oProjeto) {
		Node CustoCatContabilExec;
	    Node CatContabil;
	    Node CustoExec;
	    try {
	    	for (int x=0;x<oProjeto.getRecursoEmpresa().get(nOrigem).getDestRecursosExec().get(nDestino).getCusto().size();x++) {
	    		CustoCatContabilExec = DestRecursosExec.getOwnerDocument().createElement("CustoCatContabilExec");
	    		CatContabil = DestRecursosExec.getOwnerDocument().createElement("CatContabil");
	    		CustoExec = DestRecursosExec.getOwnerDocument().createElement("CustoExec");
	    		CatContabil.setTextContent   ( Trata( oProjeto.getRecursoEmpresa().get(nOrigem).getDestRecursosExec().get(nDestino).getCusto().get(x).getCatContabil() ) );
	    		CustoExec.setTextContent   ( Trata( oProjeto.getRecursoEmpresa().get(nOrigem).getDestRecursosExec().get(nDestino).getCusto().get(x).getValorFormatado() ) );
	    		CustoCatContabilExec.appendChild(CatContabil);
	    		CustoCatContabilExec.appendChild(CustoExec);
	    		DestRecursosExec.appendChild(CustoCatContabilExec);
	    	}
		} catch (Exception e) {
			CustoCatContabilExec = DestRecursosExec.getOwnerDocument().createElement("CustoCatContabilExec");
			CustoCatContabilExec.setTextContent( Trata("Erro ao gerar a tag Recursos - Empresa - DestinoExecutora - Custo: " + e.getMessage()) );
			DestRecursosExec.appendChild(CustoCatContabilExec);
		}
	}
	//*** XML -> PED -> PD_Recursos -> RecursoEmpresa -> DestRecursoPropria *******************************************
	public static void XML_ProjetoRecursos_Empresa_DestPropria(Node RecursoEmpresa, int nEmpresa, DadosProjeto oProjeto) {
		Node DestRecursosEmp;
	    try {
	    	for (int x=0;x<oProjeto.getRecursoEmpresa().get(nEmpresa).getDestRecursosEmp().size();x++) {
	    		DestRecursosEmp = RecursoEmpresa.getOwnerDocument().createElement("DestRecursosEmp");
	    		XML_ProjetoRecursos_Empresa_DestPropria_Custo(DestRecursosEmp, nEmpresa, x, oProjeto);
	    		RecursoEmpresa.appendChild(DestRecursosEmp);
	    	}
		} catch (Exception e) {
			DestRecursosEmp = RecursoEmpresa.getOwnerDocument().createElement("DestRecursosEmp");
			DestRecursosEmp.setTextContent( Trata("Erro ao gerar a tag Recursos - Empresa - DestinoPropria: " + e.getMessage()) );
			RecursoEmpresa.appendChild(DestRecursosEmp);
		}
	}
	//*** XML -> PED -> PD_Recursos -> RecursoEmpresa -> DestRecursoExec -> CustoCatContabilExec **********************
	public static void XML_ProjetoRecursos_Empresa_DestPropria_Custo(Node DestRecursosEmp, int nOrigem, int nDestino, DadosProjeto oProjeto) {
		Node CustoCatContabilEmp;
	    Node CatContabil;
	    Node CustoEmp;
	    try {
	    	for (int x=0;x<oProjeto.getRecursoEmpresa().get(nOrigem).getDestRecursosEmp().get(nDestino).getCusto().size();x++) {
	    		CustoCatContabilEmp = DestRecursosEmp.getOwnerDocument().createElement("CustoCatContabilEmp");
	    		CatContabil = DestRecursosEmp.getOwnerDocument().createElement("CatContabil");
	    		CustoEmp = DestRecursosEmp.getOwnerDocument().createElement("CustoEmp");
	    		CatContabil.setTextContent   ( Trata( oProjeto.getRecursoEmpresa().get(nOrigem).getDestRecursosEmp().get(nDestino).getCusto().get(x).getCatContabil() ) );
	    		CustoEmp.setTextContent   ( Trata( oProjeto.getRecursoEmpresa().get(nOrigem).getDestRecursosEmp().get(nDestino).getCusto().get(x).getValorFormatado() ) );
	    		CustoCatContabilEmp.appendChild(CatContabil);
	    		CustoCatContabilEmp.appendChild(CustoEmp);
	    		DestRecursosEmp.appendChild(CustoCatContabilEmp);
	    	}
		} catch (Exception e) {
			CustoCatContabilEmp = DestRecursosEmp.getOwnerDocument().createElement("CustoCatContabilEmp");
			CustoCatContabilEmp.setTextContent( Trata("Erro ao gerar a tag Recursos - Empresa - DestinoPropria - Custo: " + e.getMessage()) );
			DestRecursosEmp.appendChild(CustoCatContabilEmp);
		}
	}
	
	//*** XML -> PED -> PD_Recursos -> RecursoParceira ****************************************************************
	public static void XML_ProjetoRecursos_Parceira(Node ProjetoRecursos, DadosProjeto oProjeto) {
	    Node RecursoParceira;
	    Node CNPJParc;
	    try {
	    	for (int x=0;x<oProjeto.getRecursoParceira().size();x++) {
	    		for (int y=0;y<oProjeto.getRecursoParceira().get(x).getDestRecursosExec().size();y++) {//Alteração Aneel
		    		RecursoParceira = ProjetoRecursos.getOwnerDocument().createElement("RecursoParceira");
		    		CNPJParc = ProjetoRecursos.getOwnerDocument().createElement("CNPJParc");
		    		CNPJParc.setTextContent   ( Trata( oProjeto.getRecursoParceira().get(x).getCNPJParc() ) );
		    		RecursoParceira.appendChild(CNPJParc);
		    		XML_ProjetoRecursos_Parceira_DestExecutora(RecursoParceira, x, y, oProjeto);
		    		ProjetoRecursos.appendChild(RecursoParceira);	    			
	    		}//Alteração Aneel
	    	}
		} catch (Exception e) {
			RecursoParceira = ProjetoRecursos.getOwnerDocument().createElement("RecursoParceira");
			RecursoParceira.setTextContent( Trata("Erro ao gerar a tag Recursos - Parceira: " + e.getMessage()) );
			ProjetoRecursos.appendChild(RecursoParceira);
		}
	}
	//*** XML -> PED -> PD_Recursos -> RecursoParceira -> DestRecursoExec *********************************************
	public static void XML_ProjetoRecursos_Parceira_DestExecutora(Node RecursoParceira, int nEmpresa, int nDestino, DadosProjeto oProjeto) {
		Node DestRecursosExec;
	    Node CNPJExec;
	    try {
	    	//for (int x=0;x<oProjeto.getRecursoParceira().get(nEmpresa).getDestRecursosExec().size();x++) { //Alteração Aneel
	    		DestRecursosExec = RecursoParceira.getOwnerDocument().createElement("DestRecursosExec");
	    		CNPJExec = RecursoParceira.getOwnerDocument().createElement("CNPJExec");
	    		//CNPJExec.setTextContent   ( Trata( oProjeto.getRecursoParceira().get(x).getCNPJParc() ) );
	    		CNPJExec.setTextContent ( Trata( oProjeto.getRecursoParceira().get(nEmpresa).getDestRecursosExec().get(nDestino).getCNPJ() ) );
	    		DestRecursosExec.appendChild(CNPJExec);
	    		XML_ProjetoRecursos_Parceira_DestExecutora_Custo(DestRecursosExec, nEmpresa, nDestino, oProjeto);
	    		RecursoParceira.appendChild(DestRecursosExec);
	    	//} //Alteração Aneel
		} catch (Exception e) {
			DestRecursosExec = RecursoParceira.getOwnerDocument().createElement("DestRecursosExec");
			DestRecursosExec.setTextContent( Trata("Erro ao gerar a tag Recursos - Parceira - DestinoExecutora: " + e.getMessage()) );
			RecursoParceira.appendChild(DestRecursosExec);
		}
	}
	//*** XML -> PED -> PD_Recursos -> RecursoEmpresa -> DestRecursoExec -> CustoCatContabilExec **********************
	public static void XML_ProjetoRecursos_Parceira_DestExecutora_Custo(Node DestRecursosExec, int nOrigem, int nDestino, DadosProjeto oProjeto) {
		Node CustoCatContabilExec;
	    Node CatContabil;
	    Node CustoExec;
	    try {
	    	for (int x=0;x<oProjeto.getRecursoParceira().get(nOrigem).getDestRecursosExec().get(nDestino).getCusto().size();x++) {
	    		CustoCatContabilExec = DestRecursosExec.getOwnerDocument().createElement("CustoCatContabilExec");
	    		CatContabil = DestRecursosExec.getOwnerDocument().createElement("CatContabil");
	    		CustoExec = DestRecursosExec.getOwnerDocument().createElement("CustoExec");
	    		CatContabil.setTextContent   ( Trata( oProjeto.getRecursoParceira().get(nOrigem).getDestRecursosExec().get(nDestino).getCusto().get(x).getCatContabil() ) );
	    		CustoExec.setTextContent   ( Trata( oProjeto.getRecursoParceira().get(nOrigem).getDestRecursosExec().get(nDestino).getCusto().get(x).getValorFormatado() ) );
	    		CustoCatContabilExec.appendChild(CatContabil);
	    		CustoCatContabilExec.appendChild(CustoExec);
	    		DestRecursosExec.appendChild(CustoCatContabilExec);
	    	}
		} catch (Exception e) {
			CustoCatContabilExec = DestRecursosExec.getOwnerDocument().createElement("CustoCatContabilExec");
			CustoCatContabilExec.setTextContent( Trata("Erro ao gerar a tag Recursos - Parceira - DestinoExecutora - Custo: " + e.getMessage()) );
			DestRecursosExec.appendChild(CustoCatContabilExec);
		}
	}
}
