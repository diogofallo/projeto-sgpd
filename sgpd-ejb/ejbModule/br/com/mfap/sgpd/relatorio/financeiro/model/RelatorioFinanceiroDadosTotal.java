package br.com.mfap.sgpd.relatorio.financeiro.model;

public class RelatorioFinanceiroDadosTotal {
	private String Descricao;
	private double Valor = 0;
	private double Percentual = 0;
	public RelatorioFinanceiroDadosTotal(String descricao, double valor,
			double percentual) {
		Descricao = descricao;
		Valor = valor;
		Percentual = percentual;
	}
	public String getDescricao() {
		return Descricao;
	}
	public void setDescricao(String descricao) {
		Descricao = descricao;
	}
	public double getValor() {
		return Valor;
	}
	public void setValor(double valor) {
		Valor = valor;
	}
	public double getPercentual() {
		return Percentual;
	}
	public void setPercentual(double percentual) {
		Percentual = percentual;
	}
}
