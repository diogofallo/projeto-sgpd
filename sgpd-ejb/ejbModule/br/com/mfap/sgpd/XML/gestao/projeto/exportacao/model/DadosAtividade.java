package br.com.mfap.sgpd.XML.gestao.projeto.exportacao.model;

public class DadosAtividade {
	private String sCodAtividade;
	private String sDescricaoAtividade;
	private Double nValor;

	public String getSCodAtividade() {
		return sCodAtividade;
	}

	public void setSCodAtividade(String codAtividade) {
		sCodAtividade = codAtividade;
	}

	public String getSDescricaoAtividade() {
		return sDescricaoAtividade;
	}

	public void setSDescricaoAtividade(String descricaoAtividade) {
		sDescricaoAtividade = descricaoAtividade;
	}

	public Double getNValor() {
		return nValor;
	}

	public void setNValor(Double valor) {
		nValor = valor;
	}

	public DadosAtividade() {
		sCodAtividade = "";
		sDescricaoAtividade = "";
		nValor = 0.0;
	}
}
