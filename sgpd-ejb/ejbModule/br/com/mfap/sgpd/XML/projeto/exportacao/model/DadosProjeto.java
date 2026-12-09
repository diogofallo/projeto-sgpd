package br.com.mfap.sgpd.XML.projeto.exportacao.model;

import java.util.List;
import java.util.ArrayList;

import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import enove.Util;

public class DadosProjeto {
	
	private int nId;
	public int getId() { return nId; }
	public void setId(int nId) { this.nId = nId; }
	
	private int nDuracao;
	public int getDuracao() { return nDuracao; }
	public void setDuracao(int nDuracao) { this.nDuracao = nDuracao; }
	
	private int nNovaDuracao;
	public int getNovaDuracao() { return nNovaDuracao; }
	public void setNovaDuracao(int nNovaDuracao) { this.nNovaDuracao = nNovaDuracao; }

	private String sTitulo;
	public String getTitulo() { return sTitulo; }
	public void setTitulo(String sTitulo) { this.sTitulo = sTitulo; }	
	
	private String sCodProjeto;
	public String getCodProjeto() { return sCodProjeto; }
	public void setCodProjeto(String sCodProjeto) { this.sCodProjeto = sCodProjeto; }
	
	private String sDirPropIntProjeto;
	public String getDirPropIntProjeto() { return sDirPropIntProjeto; }
	public void setDirPropIntProjeto(String sDirPropIntProjeto) { this.sDirPropIntProjeto = sDirPropIntProjeto; }	

	private String sInteresse;
	public String getInteresse() { return sInteresse; }
	public void setInteresse(String sInteresse) { this.sInteresse = sInteresse; }	

	private Timestamp dDataIniProjeto;
	public Timestamp getDataIniProjeto() { return dDataIniProjeto; }
	public void setDataIniProjeto(Timestamp dDataIniProjeto) { this.dDataIniProjeto = dDataIniProjeto; }
	public String getDataIniProjetoFormatado() {
		if (dDataIniProjeto == null)
			return "";
		else
			return new SimpleDateFormat("ddMMyyyy").format(dDataIniProjeto); 
	}
	
	private String sDescricaoProduto;
	public String getDescricaoProduto() { return sDescricaoProduto; }
	public void setDescricaoProduto(String sDescricaoProduto) { this.sDescricaoProduto = sDescricaoProduto; }
	
	private String sMotivacao;
	public String getMotivacao() { return sMotivacao; }
	public void setMotivacao(String sMotivacao) { this.sMotivacao = sMotivacao; }
	
	private String sOriginalidade;
	public String getOriginalidade() { return sOriginalidade; }
	public void setOriginalidade(String sOriginalidade) { this.sOriginalidade = sOriginalidade; }
	
	private String sAplicabilidade;
	public String getAplicabilidade() { return sAplicabilidade; }
	public void setAplicabilidade(String sAplicabilidade) { this.sAplicabilidade = sAplicabilidade; }
	
	private String sRelevancia;
	public String getRelevancia() { return sRelevancia; }
	public void setRelevancia(String sRelevancia) { this.sRelevancia = sRelevancia; }
	
	private String sRazoabCustos;
	public String getRazoabCustos() { return sRazoabCustos; }
	public void setRazoabCustos(String sRazoabCustos) { this.sRazoabCustos = sRazoabCustos; }
	
	private String sPesqCorrelata;
	public String getPesqCorrelata() { return sPesqCorrelata; }
	public void setPesqCorrelata(String sPesqCorrelata) { this.sPesqCorrelata = sPesqCorrelata; }
	
	private String sSegmento;
	public String getSegmento() { return sSegmento; }
	public void setSegmento(String sSegmento) { this.sSegmento = sSegmento; }

	private String sTemaId;
	public String getTemaId() { return sTemaId; }
	public void setTemaId(String sTemaId) { this.sTemaId = sTemaId; }
	
	private String sTemaOutro;
	public String getTemaOutro() { return sTemaOutro; }
	public void setTemaOutro(String sTemaOutro) { this.sTemaOutro = sTemaOutro; }

	private String sAvIniANEEL;
	public String getAvIniANEEL() { return sAvIniANEEL; }
	public void setAvIniANEEL(String sAvIniANEEL) { this.sAvIniANEEL = sAvIniANEEL; }

	private String sFaseInovacao;
	public String getFaseInovacao() { return sFaseInovacao; }
	public void setFaseInovacao(String sFaseInovacao) { this.sFaseInovacao = sFaseInovacao; }

	private String sTipoProduto;
	public String getTipoProduto() { return sTipoProduto; }
	public void setTipoProduto(String sTipoProduto) { this.sTipoProduto = sTipoProduto; }

	private String sCodEmpresa;
	public String getCodEmpresa() { return Util.RightStr("NDEF" + sCodEmpresa, 4); }
	public void setCodEmpresa(String sCodEmpresa) { this.sCodEmpresa = sCodEmpresa; }

	private String sTipoProjeto;
	public String getTipoProjeto() { return sTipoProjeto; }
	public void setTipoProjeto(String sTipoProjeto) { this.sTipoProjeto = sTipoProjeto; }

	List<DadosSubTema> SubTemas;
	public List<DadosSubTema> getSubTemas() { return SubTemas; }
	public void setSubTemas(List<DadosSubTema> SubTemas) { this.SubTemas = SubTemas; }

	List<DadosEquipeEmpresas> EquipeEmpresas;
	public List<DadosEquipeEmpresas> getEquipeEmpresas() { return EquipeEmpresas; }
	public void setEquipeEmpresas(List<DadosEquipeEmpresas> EquipeEmpresas) { this.EquipeEmpresas = EquipeEmpresas; }

	List<DadosEquipeExecutoras> EquipeExecutoras;
	public List<DadosEquipeExecutoras> getEquipeExecutoras() { return EquipeExecutoras; }
	public void setEquipeExecutoras(List<DadosEquipeExecutoras> EquipeExecutoras) { this.EquipeExecutoras = EquipeExecutoras; }

	List<DadosRecursoEmpresa> RecursoEmpresa;
	public List<DadosRecursoEmpresa> getRecursoEmpresa() { return RecursoEmpresa; }
	public void setRecursoEmpresa(List<DadosRecursoEmpresa> RecursoEmpresa) { this.RecursoEmpresa = RecursoEmpresa; }

	List<DadosRecursoParceira> RecursoParceira;
	public List<DadosRecursoParceira> getRecursoParceira() { return RecursoParceira; }
	public void setRecursoParceira(List<DadosRecursoParceira> RecursoParceira) { this.RecursoParceira = RecursoParceira; }

	public DadosProjeto(){
		nId = 0;
		nDuracao = 0;
		sTitulo = "";
		sDescricaoProduto = "";
		sMotivacao = "";
		sOriginalidade = "";
		sAplicabilidade = "";
		sRelevancia = "";
		sRazoabCustos = "";
		sPesqCorrelata = "";
		sSegmento = "";
		sTemaId = "";
		sTemaOutro = "";
		sAvIniANEEL = "";
		sFaseInovacao = "";
		sTipoProduto = "";
		sCodEmpresa = "";
		sTipoProduto = "";
		sCodEmpresa = "";
		sTipoProjeto = "";
		SubTemas = new ArrayList<DadosSubTema>();
		EquipeEmpresas = new ArrayList<DadosEquipeEmpresas>();
		EquipeExecutoras = new ArrayList<DadosEquipeExecutoras>();
		RecursoEmpresa = new ArrayList<DadosRecursoEmpresa>();
		RecursoParceira = new ArrayList<DadosRecursoParceira>();
		sCodProjeto = "";
		sDirPropIntProjeto="";
		dDataIniProjeto = null;
	}
}
