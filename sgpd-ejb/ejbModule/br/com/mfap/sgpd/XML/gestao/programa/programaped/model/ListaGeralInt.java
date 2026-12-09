package br.com.mfap.sgpd.XML.gestao.programa.programaped.model;

public class ListaGeralInt {

	private int id;
	private String nome;
	private String codigo;
	
	public ListaGeralInt(int id, String nome, String codigo) {
		super();
		this.id = id;
		this.nome = nome; // Descrição
		this.codigo = codigo;
	}
	
	public ListaGeralInt() {
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getCodigo() {
		return codigo;
	}

	public void setCodigo(String codigo) {
		this.codigo = codigo;
	}
	
	
	
	
}
