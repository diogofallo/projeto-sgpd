package br.com.mfap.sgpd.XML.cadastro.tipoproduto.model;

public class TipoProdutoModel {
	private int id;
	private String codigo;
	private String descricao;
	private String user;
	private String comentario;
	private int xml;

	public String getUser() {
		return user;
	}

	public void setUser(String user) {
		this.user = user;
	}

	public String getComentario() {
		return comentario;
	}

	public void setComentario(String comentario) {
		this.comentario = comentario;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getCodigo() {
		return codigo;
	}

	public void setCodigo(String codigo) {
		this.codigo = codigo;
	}

	public String getDescricao() {
		return descricao;
	}

	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}

	public int getXml() {
		return xml;
	}

	public void setXml(int xml) {
		this.xml = xml;
	}

	public TipoProdutoModel(){
	}

	public void clear() {
		id = 0;
		codigo = "";
		descricao = "";
		comentario = "";
		user = "";
		xml = 0;
	}
}
