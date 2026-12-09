package br.com.mfap.sgpd.relatorio.resumo.model;

public class RelatorioResumoDados {
	private String nome_fantasia;
	private String nome;
	private String cordenador;
	private String gerente;
	private int duracao;
	public RelatorioResumoDados(String nome_fantasia, String nome,
			String cordenador, String gerente, int duracao) {
		super();
		this.nome_fantasia = nome_fantasia;
		this.nome = nome;
		this.cordenador = cordenador;
		this.gerente = gerente;
		this.duracao = duracao;
	}
	public RelatorioResumoDados() {
		super();
		this.nome_fantasia = "";
		this.nome = "";
		this.cordenador = "";
		this.gerente = "";
		this.duracao = 0;
	}
	public String getNome_fantasia() {
		return nome_fantasia;
	}
	public void setNome_fantasia(String nome_fantasia) {
		this.nome_fantasia = nome_fantasia;
	}
	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}
	public String getCordenador() {
		return cordenador;
	}
	public void setCordenador(String cordenador) {
		this.cordenador = cordenador;
	}
	public String getGerente() {
		return gerente;
	}
	public void setGerente(String gerente) {
		this.gerente = gerente;
	}
	public int getDuracao() {
		return duracao;
	}
	public void setDuracao(int duracao) {
		this.duracao = duracao;
	}
	

}
