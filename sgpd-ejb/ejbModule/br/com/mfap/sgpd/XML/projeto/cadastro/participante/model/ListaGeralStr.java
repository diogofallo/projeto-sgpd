package br.com.mfap.sgpd.XML.projeto.cadastro.participante.model;

public class ListaGeralStr {
	private String id;
	private String descricao;
	private String tipo;
	private int status;
	public ListaGeralStr(String id, String descricao, String tipo) {
		this.id = id;
		this.descricao = descricao;
		this.tipo = tipo;
	}
	public ListaGeralStr(String id, String descricao) {
		this.id = id;
		this.descricao = descricao;
	}
	public String getId() {
		return id;
	}
	public ListaGeralStr(String id, String descricao, int status) {
		this.id = id;
		this.descricao = descricao;
		this.status = status;
	}
	public void setId(String id) {
		this.id = id;
	}
	public String getDescricao() {
		return descricao;
	}
	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}
	public ListaGeralStr() {
	}
	public String getTipo() {
		return tipo;
	}
	public void setTipo(String tipo) {
		this.tipo = tipo;
	}
	public int getStatus() {
		return status;
	}
	public void setStatus(int status) {
		this.status = status;
	}

}
