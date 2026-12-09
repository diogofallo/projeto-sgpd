package br.com.mfap.sgpd.relatorio.td_pub.model;

import java.util.Date;

public class RelatorioTitularizacaoDados {
	
	private String projeto  = "";
	private String nome = ""; 
	private String titulo = "";
	private String ano = "";
	private String universidade = "";
	
	
	public RelatorioTitularizacaoDados(String projeto, String nome, String titulo, 
			String ano, String universidade) {
		
		this.projeto  = projeto;
		this.nome = nome;
		this.titulo = titulo;
		this.ano = ano;
		this.universidade = universidade;
		
	}
	
	public RelatorioTitularizacaoDados() {
		
	}

	public String getProjeto() {
		return projeto;
	}

	public void setProjeto(String projeto) {
		this.projeto = projeto;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getTitulo() {
		return titulo;
	}

	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}

	public String getAno() {
		return ano;
	}

	public void setAno(String ano) {
		this.ano = ano;
	}

	public String getUniversidade() {
		return universidade;
	}

	public void setUniversidade(String universidade) {
		this.universidade = universidade;
	}
}
