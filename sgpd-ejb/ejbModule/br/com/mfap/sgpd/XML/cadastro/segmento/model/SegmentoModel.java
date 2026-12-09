package br.com.mfap.sgpd.XML.cadastro.segmento.model;

public class SegmentoModel  {
	private int id;
	private String codigo;
	private String descricao;
	private String user;
	private String comentario;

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

	public SegmentoModel() {
	}

	public void clear() {
		id = 0;
		codigo = "";
		descricao = "";
		comentario = "";
	}
}
