package br.com.mfap.sgpd.XML.projeto.exportacao.model;

import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;

public class DadosCusto {
	private String sCatContabil;
	public String getCatContabil() { return sCatContabil; }
	public void setCatContabil(String sCatContabil) { this.sCatContabil = sCatContabil; }	
	
	private Double nValor;
	public Double getValor() { return nValor; }
	public void setValor(Double nValor) { this.nValor = nValor; }
	public String getValorFormatado() { 
		DecimalFormat df = new DecimalFormat("#,##0.00");
		DecimalFormatSymbols dfs = new DecimalFormatSymbols();
		dfs.setDecimalSeparator(',');
		dfs.setGroupingSeparator('.');
		df.setDecimalFormatSymbols(dfs);		
		return df.format(nValor);
	}

	public DadosCusto() {
		sCatContabil = "";
		nValor = 0.0;
	}
}
