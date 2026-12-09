package br.com.mfap.sgpd.XML.gestao.projeto.exportacao.model;

public class DadosRecursos {
	private String sCodContabil;
	private double nCusto;

	public String getSCodContabil() {
		return sCodContabil;
	}

	public void setSCodContabil(String codContabil) {
		sCodContabil = codContabil;
	}

	public double getNCusto() {
		return nCusto;
	}

	public void setNCusto(double nCusto) {
		this.nCusto = nCusto;
	}

	public DadosRecursos() {
		sCodContabil = "";
		nCusto = 0.0;
	}
}
