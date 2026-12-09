package br.com.mfap.sgpd.XML.gestao.projeto.exportacao.model;

import java.util.ArrayList;
import java.util.List;

import br.com.mfap.sgpd.XML.projeto.exportacao.model.DadosCusto;

public class DadosEquipeEmpresas {
	private String sCodEmpresa;
	private String sTipoEmpresa;
	private List<DadosEquipe> lEquipe;
	private List<DadosRecursos> lCusto;

	public List<DadosRecursos> getLCusto() {
		return lCusto;
	}

	public void setLCusto(List<DadosRecursos> custo) {
		lCusto = custo;
	}

	public String getSCodEmpresa() {
		return sCodEmpresa;
	}

	public void setSCodEmpresa(String codEmpresa) {
		sCodEmpresa = codEmpresa;
	}

	public String getSTipoEmpresa() {
		return sTipoEmpresa;
	}

	public void setSTipoEmpresa(String tipoEmpresa) {
		sTipoEmpresa = tipoEmpresa;
	}

	public List<DadosEquipe> getLEquipe() {
		return lEquipe;
	}

	public void setLEquipe(List<DadosEquipe> equipe) {
		lEquipe = equipe;
	}

	public DadosEquipeEmpresas() {
		sCodEmpresa = "";
		sTipoEmpresa = "";
		lEquipe = new ArrayList<DadosEquipe>();
		lCusto = new ArrayList<DadosRecursos>();
	}
}
