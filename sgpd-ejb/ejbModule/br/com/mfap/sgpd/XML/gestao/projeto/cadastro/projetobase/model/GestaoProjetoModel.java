package br.com.mfap.sgpd.XML.gestao.projeto.cadastro.projetobase.model;

public class GestaoProjetoModel {
	private int id;
	private int duracao;
	private String idGerente;
	private String nome;
	private String titulo;
	private String codanell;
	private boolean novo;

	public boolean isNovo() {
		return novo;
	}

	public void setNovo(boolean novo) {
		this.novo = novo;
	}

	public String getTitulo() {
		return titulo;
	}

	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getCodanell() {
		return codanell;
	}

	public void setCodanell(String codanell) {
		this.codanell = codanell;
	}

	public int getDuracao() {
		return duracao;
	}

	public void setDuracao(int duracao) {
		this.duracao = duracao;
	}

	public String getIdGerente() {
		return idGerente;
	}

	public void setIdGerente(String idGerente) {
		this.idGerente = idGerente;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}
	
	public GestaoProjetoModel() {
		nome="";
		duracao=0;
		id=0;
		idGerente="";
		titulo="";
		codanell="";
	}
}
