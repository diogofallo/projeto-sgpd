package br.com.mfap.sgpd.XML.projeto.exportacao.model;

import java.util.ArrayList;
import java.util.List;

public class DadosEquipeEmpresas {
	private String sCodEmpresa;
	public String getCodEmpresa() { return sCodEmpresa; }
	public void setCodEmpresa(String sCodEmpresa) { this.sCodEmpresa = sCodEmpresa; }	
	
	private String sTipoEmpresa;
	public String getTipoEmpresa() { return sTipoEmpresa; }
	public void setTipoEmpresa(String sTipoEmpresa) { this.sTipoEmpresa = sTipoEmpresa; }

	List<DadosEquipe> Equipe;
	public List<DadosEquipe> getEquipe() { return Equipe; }
	public void setEquipe(List<DadosEquipe> Equipe) { this.Equipe = Equipe; }

	public DadosEquipeEmpresas(){
		sCodEmpresa = "";
		sTipoEmpresa = "";
		Equipe = new ArrayList<DadosEquipe>();
	}
}
