package br.com.mfap.sgpd.relatorio.fisico.model;

public class RelatorioFisicoDados {
	private String nome;
	private String produto;
	private String ciclo;
	private String etapa;
	private String duracao;
	private String complemento;
	private int mes;
	
	private String periodo;
	private double previsto;
	private double realizado;
	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}
	public String getProduto() {
		return produto;
	}
	public void setProduto(String produto) {
		this.produto = produto;
	}
	public String getCiclo() {
		return ciclo;
	}
	public void setCiclo(String ciclo) {
		this.ciclo = ciclo;
	}
	public String getEtapa() {
		return etapa;
	}
	public void setEtapa(String etapa) {
		this.etapa = etapa;
	}
	public String getDuracao() {
		return duracao;
	}
	public void setDuracao(String duracao) {
		this.duracao = duracao;
	}
	public String getPeriodo() {
		return periodo;
	}
	public void setPeriodo(String periodo) {
		this.periodo = periodo;
	}
	public double getPrevisto() {
		return previsto;
	}
	public void setPrevisto(double previsto) {
		this.previsto = previsto;
	}
	public double getRealizado() {
		return realizado;
	}
	public void setRealizado(double realizado) {
		this.realizado = realizado;
	}
	public int getMes() {
		return mes;
	}
	public void setMes(int mes) {
		this.mes = mes;
	}
	public String getComplemento() {
		return complemento;
	}
	public void setComplemento(String complemento) {
		this.complemento = complemento;
	}
	public RelatorioFisicoDados(String nome, String produto, String ciclo,
			String etapa, String duracao, String periodo, double previsto,
			double realizado) {
		this.nome = nome;
		this.produto = produto;
		this.ciclo = ciclo;
		this.etapa = etapa;
		this.duracao = duracao;
		this.periodo = periodo;
		this.previsto = previsto;
		this.realizado = realizado;
	}
	
	public RelatorioFisicoDados() {
		this.nome = "";
		this.produto = "";
		this.ciclo = "";
		this.etapa = "";
		this.duracao = "";
		this.periodo = "";
		this.previsto = 0;
		this.realizado = 0;
	}
}
