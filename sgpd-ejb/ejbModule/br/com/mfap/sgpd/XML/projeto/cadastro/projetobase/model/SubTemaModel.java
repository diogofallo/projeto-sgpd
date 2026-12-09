package br.com.mfap.sgpd.XML.projeto.cadastro.projetobase.model;

public class SubTemaModel {
	private int id;
	private String descricao;
	private String outro;
	
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getDescricao() {
		return descricao;
	}
	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}
	public String getOutro() {
		return outro;
	}
	public void setOutro(String outro) {
		this.outro = outro;
	}

	public SubTemaModel(int id, String descricao, String outro) {
		this.id = id;
		this.descricao = descricao;
		this.outro = outro;
	}
	public SubTemaModel() {
	}
}
