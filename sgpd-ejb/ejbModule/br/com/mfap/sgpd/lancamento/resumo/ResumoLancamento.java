package br.com.mfap.sgpd.lancamento.resumo;

import br.com.mfap.sgpd.prj.entidade.model.PrjProjetoEntidade;

public class ResumoLancamento {
	private PrjProjetoEntidade projetoEntidade;
	private Double valorPrj;
	private Double valorSgpd;
	
	public ResumoLancamento() { }

	public ResumoLancamento(PrjProjetoEntidade projetoEntidade, Double valorPrj, Double valorSgpd) {
		this.projetoEntidade = projetoEntidade;
		this.valorPrj = valorPrj;
		this.valorSgpd = valorSgpd;
	}
	
	public Integer getId() {
		return projetoEntidade.getId();
	}

	public PrjProjetoEntidade getProjetoEntidade() { return projetoEntidade; }
	public void setProjetoEntidade(PrjProjetoEntidade projetoEntidade) { this.projetoEntidade = projetoEntidade; }

	public Double getValorPrj() { return valorPrj; }
	public void setValorPrj(Double valorPrj) { this.valorPrj = valorPrj; }

	public Double getValorSgpd() { return valorSgpd; }
	public void setValorSgpd(Double valorSgpd) { this.valorSgpd = valorSgpd; }
}
