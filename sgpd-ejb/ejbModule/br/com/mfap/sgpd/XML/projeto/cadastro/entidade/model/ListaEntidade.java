package br.com.mfap.sgpd.XML.projeto.cadastro.entidade.model;

public class ListaEntidade {
	private String identidade;
	private String razaosocial;
	private int status; //0-Salvo, 1-Novo, 2-Excluido, 3-Alterado
	public String getIdentidade() {
		return identidade;
	}
	public void setIdentidade(String identidade) {
		this.identidade = identidade;
	}
	public String getRazaosocial() {
		return razaosocial;
	}
	public void setRazaosocial(String razaosocial) {
		this.razaosocial = razaosocial;
	}
	public ListaEntidade(){}
	public ListaEntidade(String identidade, String razaosocial) {
		this.identidade = identidade;
		this.razaosocial = razaosocial;
	}
	public ListaEntidade(String identidade, String razaosocial, int status) {
		this.identidade = identidade;
		this.razaosocial = razaosocial;
		this.status = status;
	}
	public int getStatus() {
		return status;
	}
	public void setStatus(int status) {
		this.status = status;
	}

}
