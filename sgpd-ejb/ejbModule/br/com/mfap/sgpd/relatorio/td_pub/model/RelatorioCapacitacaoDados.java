package br.com.mfap.sgpd.relatorio.td_pub.model;


public class RelatorioCapacitacaoDados {
	
	private String projeto    = "";
	private String descricao  = "";
	private double qtd_colab = 0;
	private double qtd_hshomens = 0;
	
	public RelatorioCapacitacaoDados(String projeto, String descricao, double qtd_colab, 
			double qtd_hshomens) {		
		
		this.projeto    = projeto;
		this.descricao  = descricao;
		this.qtd_colab  = qtd_colab;
		this.qtd_hshomens = qtd_hshomens;
		
	}
	
	public RelatorioCapacitacaoDados() {
		
	}

	public String getProjeto() {
		return projeto;
	}

	public void setProjeto(String projeto) {
		this.projeto = projeto;
	}

	public String getDescricao() {
		return descricao;
	}

	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}

	public double getQtd_colab() {
		return qtd_colab;
	}

	public void setQtd_colab(double qtd_colab) {
		this.qtd_colab = qtd_colab;
	}

	public double getQtd_hshomens() {
		return qtd_hshomens;
	}

	public void setQtd_hshomens(double qtd_hshomens) {
		this.qtd_hshomens = qtd_hshomens;
	}		
	
}
