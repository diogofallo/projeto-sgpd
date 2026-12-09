package br.com.mfap.sgpd.XML.projeto.exportacao.model;

public class DadosEquipe {
	private String sNomeMb;
	public String getNomeMb() { return sNomeMb; }
	public void setNomeMb(String sNomeMb) { this.sNomeMb = sNomeMb; }	
	
	private String sCpfMb;
	public String getCpfMb() { return sCpfMb; }
	public void setCpfMb(String sCpfMb) { this.sCpfMb = sCpfMb; }

	private String sBRMb;
	public String getBRMb() { return sBRMb; }
	public void setBRMb(String sBRMb) { this.sBRMb = sBRMb; }

	private String sDocMb;
	public String getDocMb() { return sDocMb; }
	public void setDocMb(String sDocMb) { this.sDocMb = sDocMb; }

	private String sTitulacaoMb;
	public String getTitulacaoMb() { return sTitulacaoMb; }
	public void setTitulacaoMb(String sTitulacaoMb) { this.sTitulacaoMb = sTitulacaoMb; }

	private String sFuncaoMb;
	public String getFuncaoMb() { return sFuncaoMb; }
	public void setFuncaoMb(String sFuncaoMb) { this.sFuncaoMb = sFuncaoMb; }

	public DadosEquipe(){
		sNomeMb = "";
		sCpfMb = "";
		sBRMb = "";
		sDocMb = "";
		sTitulacaoMb = "";
		sFuncaoMb = "";
	}
}
