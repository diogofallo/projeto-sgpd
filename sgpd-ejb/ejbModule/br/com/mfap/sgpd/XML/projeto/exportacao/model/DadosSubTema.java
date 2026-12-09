package br.com.mfap.sgpd.XML.projeto.exportacao.model;

public class DadosSubTema {
	private String sCodSubTema;
	public String getCodSubTema() { return sCodSubTema; }
	public void setCodSubTema(String sCodSubTema) { this.sCodSubTema = sCodSubTema; }	
	
	private String sOutroSubTema;
	public String getOutroSubTema() { return sOutroSubTema; }
	public void setOutroSubTema(String sOutroSubTema) { this.sOutroSubTema = sOutroSubTema; }

	public DadosSubTema(){
		sCodSubTema = "";
		sOutroSubTema = "";
	}
}
