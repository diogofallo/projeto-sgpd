package br.com.mfap.sgpd.XML.projeto.exportacao.model;

import java.util.ArrayList;
import java.util.List;

public class DadosEquipeExecutoras {
	private String sCNPJExec;
	public String getCNPJExec() { return sCNPJExec; }
	public void setCNPJExec(String sCNPJExec) { this.sCNPJExec = sCNPJExec; }	
	
	private String sRazaoSocialExec;
	public String getRazaoSocialExec() { return sRazaoSocialExec; }
	public void setRazaoSocialExec(String sRazaoSocialExec) { this.sRazaoSocialExec = sRazaoSocialExec; }

	private String sUfExec;
	public String getUfExec() { return sUfExec; }
	public void setUfExec(String sUfExec) { this.sUfExec = sUfExec; }

	List<DadosEquipe> Equipe;
	public List<DadosEquipe> getEquipe() { return Equipe; }
	public void setEquipe(List<DadosEquipe> Equipe) { this.Equipe = Equipe; }

	public DadosEquipeExecutoras(){
		sCNPJExec = "";
		sRazaoSocialExec = "";
		sUfExec = "";
		Equipe = new ArrayList<DadosEquipe>();		
	}
}
