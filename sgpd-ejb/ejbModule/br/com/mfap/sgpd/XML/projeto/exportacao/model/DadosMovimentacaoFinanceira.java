package br.com.mfap.sgpd.XML.projeto.exportacao.model;

import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;

public class DadosMovimentacaoFinanceira {
	private int nId;
	public int getId() { return nId; }
	public void setId(int nId) { this.nId = nId; }

	private String sCodEmpresa;
	public String getCodEmpresa() { return sCodEmpresa; }
	public void setCodEmpresa(String sCodEmpresa) { this.sCodEmpresa = sCodEmpresa; }

	private String sTipoMovFinanceira;
	public String getTipoMovFinanceira() { return sTipoMovFinanceira; }
	public void setTipoMovFinanceira(String sTipoMovFinanceira) { this.sTipoMovFinanceira = sTipoMovFinanceira; }
	
	private String sMovFinMesRef;
	public String getMovFinMesRef() { return sMovFinMesRef; }
	public void setMovFinMesRef(String sMovFinMesRef) { this.sMovFinMesRef = sMovFinMesRef; }
	
	private Double nVlrRolMesRef;
	public Double getVlrRolMesRef() { return nVlrRolMesRef; }
	public void setVlrRolMesRef(Double nVlrRolMesRef) { this.nVlrRolMesRef = nVlrRolMesRef; }
	public String getVlrRolMesRefFormatado() { 
		DecimalFormat df = new DecimalFormat("#,##0.00");
		DecimalFormatSymbols dfs = new DecimalFormatSymbols();
		dfs.setDecimalSeparator(',');
		dfs.setGroupingSeparator('.');
		df.setDecimalFormatSymbols(dfs);		
		return df.format(nVlrRolMesRef);
	}
	
	private Double nVlrFNDCTMesRef;
	public Double getVlrFNDCTMesRef() { return nVlrFNDCTMesRef; }
	public void setVlrFNDCTMesRef(Double nVlrFNDCTMesRef) { this.nVlrFNDCTMesRef = nVlrFNDCTMesRef; }
	public String getVlrFNDCTMesRefFormatado() { 
		DecimalFormat df = new DecimalFormat("#,##0.00");
		DecimalFormatSymbols dfs = new DecimalFormatSymbols();
		dfs.setDecimalSeparator(',');
		dfs.setGroupingSeparator('.');
		df.setDecimalFormatSymbols(dfs);		
		return df.format(nVlrFNDCTMesRef);
	}
	
	private Double nVlrMMEMesRef;
	public Double getVlrMMEMesRef() { return nVlrMMEMesRef; }
	public void setVlrMMEMesRef(Double nVlrMMEMesRef) { this.nVlrMMEMesRef = nVlrMMEMesRef; }
	public String getVlrMMEMesRefFormatado() { 
		DecimalFormat df = new DecimalFormat("#,##0.00");
		DecimalFormatSymbols dfs = new DecimalFormatSymbols();
		dfs.setDecimalSeparator(',');
		dfs.setGroupingSeparator('.');
		df.setDecimalFormatSymbols(dfs);		
		return df.format(nVlrMMEMesRef);
	}

	private Double nVlrANEELMesRef;	
	public Double getVlrANEELMesRef() { return nVlrANEELMesRef; }
	public void setVlrANEELMesRef(Double nVlrANEELMesRef) { this.nVlrANEELMesRef = nVlrANEELMesRef; }
	public String getVlrANEELMesRefFormatado() { 
		DecimalFormat df = new DecimalFormat("#,##0.00");
		DecimalFormatSymbols dfs = new DecimalFormatSymbols();
		dfs.setDecimalSeparator(',');
		dfs.setGroupingSeparator('.');
		df.setDecimalFormatSymbols(dfs);		
		return df.format(nVlrANEELMesRef);
	}

	private Double nSldMesAntMesRef;
	public Double getSldMesAntMesRef() { return nSldMesAntMesRef; }
	public void setSldMesAntMesRef(Double nSldMesAntMesRef) { this.nSldMesAntMesRef = nSldMesAntMesRef; }
	public String getSldMesAntMesRefFormatado() { 
		DecimalFormat df = new DecimalFormat("#,##0.00");
		DecimalFormatSymbols dfs = new DecimalFormatSymbols();
		dfs.setDecimalSeparator(',');
		dfs.setGroupingSeparator('.');
		df.setDecimalFormatSymbols(dfs);		
		return df.format(nSldMesAntMesRef);
	}

	private Double nLancANEELMesRef219;
	public Double getLancANEELMesRef219() { return nLancANEELMesRef219; }
	public void setLancANEELMesRef219(Double nLancANEELMesRef219) { this.nLancANEELMesRef219 = nLancANEELMesRef219; }
	public String getLancANEELMesRef219Formatado() { 
		DecimalFormat df = new DecimalFormat("#,##0.00");
		DecimalFormatSymbols dfs = new DecimalFormatSymbols();
		dfs.setDecimalSeparator(',');
		dfs.setGroupingSeparator('.');
		df.setDecimalFormatSymbols(dfs);		
		return df.format(nLancANEELMesRef219);
	}

	private Double nLancANEELMesRef316;
	public Double getLancANEELMesRef316() { return nLancANEELMesRef316; }
	public void setLancANEELMesRef316(Double nLancANEELMesRef316) { this.nLancANEELMesRef316 = nLancANEELMesRef316; }
	public String getLancANEELMesRef316Formatado() { 
		DecimalFormat df = new DecimalFormat("#,##0.00");
		DecimalFormatSymbols dfs = new DecimalFormatSymbols();
		dfs.setDecimalSeparator(',');
		dfs.setGroupingSeparator('.');
		df.setDecimalFormatSymbols(dfs);		
		return df.format(nLancANEELMesRef316);
	}
	
	private Double nVlrSELICMesRef;
	public Double getVlrSELICMesRef() { return nVlrSELICMesRef; }
	public void setVlrSELICMesRef(Double nVlrSELICMesRef) { this.nVlrSELICMesRef = nVlrSELICMesRef; }
	public String getVlrSELICMesRefFormatado() { 
		DecimalFormat df = new DecimalFormat("#,##0.00");
		DecimalFormatSymbols dfs = new DecimalFormatSymbols();
		dfs.setDecimalSeparator(',');
		dfs.setGroupingSeparator('.');
		df.setDecimalFormatSymbols(dfs);		
		return df.format(nVlrSELICMesRef);
	}
	
	private Double nSldTotPEDMesRef;
	public Double getSldTotPEDMesRef() { return nSldTotPEDMesRef; }
	public void setSldTotPEDMesRef(Double nSldTotPEDMesRef) { this.nSldTotPEDMesRef = nSldTotPEDMesRef; }
	public String getSldTotPEDMesRefFormatado() { 
		DecimalFormat df = new DecimalFormat("#,##0.00");
		DecimalFormatSymbols dfs = new DecimalFormatSymbols();
		dfs.setDecimalSeparator(',');
		dfs.setGroupingSeparator('.');
		df.setDecimalFormatSymbols(dfs);		
		return df.format(nSldTotPEDMesRef);
	}
	
	public DadosMovimentacaoFinanceira(){
		nId = 0;
		sCodEmpresa = "";
		sTipoMovFinanceira = "";
		sMovFinMesRef = "";
		nVlrRolMesRef = 0.0;
		nVlrFNDCTMesRef = 0.0;
		nVlrMMEMesRef = 0.0;
		nVlrANEELMesRef = 0.0;
		nSldMesAntMesRef = 0.0;
		nLancANEELMesRef219 = 0.0;
		nLancANEELMesRef316 = 0.0;
		nVlrSELICMesRef = 0.0;
		nSldTotPEDMesRef = 0.0;		
	}
}
