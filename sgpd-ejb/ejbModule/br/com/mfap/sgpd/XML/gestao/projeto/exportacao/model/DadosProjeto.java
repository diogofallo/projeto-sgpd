package br.com.mfap.sgpd.XML.gestao.projeto.exportacao.model;

import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;

public class DadosProjeto {

	private int nId;
	private int nDuracao;
	private int nNovaDuracao;
	private String sCodEmpresa;
	private String sTitulo;
	private String sCpfGerente;
	private String sCodProjeto;
	private Timestamp dDataIniProjeto;
	private List<DadosEquipeEmpresas> lEquipeEmpresas;
	private List<DadosAtividade> lAtividades;

	public int getNId() {
		return nId;
	}

	public void setNId(int id) {
		nId = id;
	}

	public int getNDuracao() {
		return nDuracao;
	}

	public void setNDuracao(int duracao) {
		nDuracao = duracao;
	}

	public int getNNovaDuracao() {
		return nNovaDuracao;
	}

	public void setNNovaDuracao(int novaDuracao) {
		nNovaDuracao = novaDuracao;
	}

	public String getSTitulo() {
		return sTitulo;
	}

	public void setSTitulo(String titulo) {
		sTitulo = titulo;
	}

	public String getSCpfGerente() {
		return sCpfGerente;
	}

	public void setSCpfGerente(String cpfGerente) {
		sCpfGerente = cpfGerente;
	}

	public String getSCodProjeto() {
		return sCodProjeto;
	}

	public void setSCodProjeto(String codProjeto) {
		sCodProjeto = codProjeto;
	}

	public List<DadosEquipeEmpresas> getLEquipeEmpresas() {
		return lEquipeEmpresas;
	}

	public void setLEquipeEmpresas(List<DadosEquipeEmpresas> equipeEmpresas) {
		lEquipeEmpresas = equipeEmpresas;
	}

	public List<DadosAtividade> getLAtividades() {
		return lAtividades;
	}

	public void setLAtividades(List<DadosAtividade> atividades) {
		lAtividades = atividades;
	}
	
	public Timestamp getDDataIniProjeto() {
		return dDataIniProjeto;
	}

	public void setDDataIniProjeto(Timestamp dataIniProjeto) {
		dDataIniProjeto = dataIniProjeto;
	}

	public String getSCodEmpresa() {
		return sCodEmpresa;
	}

	public void setSCodEmpresa(String codEmpresa) {
		sCodEmpresa = codEmpresa;
	}
	
	public String getDDataIniProjetoFormatado() {
		if (dDataIniProjeto == null)
			return "";
		else
			return new SimpleDateFormat("ddMMyyyy").format(dDataIniProjeto); 
	}

	public DadosProjeto() {
		nId = 0;
		nDuracao = 0;
		nNovaDuracao = 0;
		sTitulo = "";
		sCodProjeto = "";
		sCpfGerente = "";
		lEquipeEmpresas = new ArrayList<DadosEquipeEmpresas>();
		lAtividades = new ArrayList<DadosAtividade>();
	}
}
