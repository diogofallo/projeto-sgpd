package br.com.mfap.sgpd.XML.projeto.cadastro.entidade.model;

public class ProjetoEntidade {
	private String idfuncao;
	private String identidade;
	private int idprojeto;
	private String razaosocial;
	private String funcao;
	private int id;
	private int statusentidade;
	public String getIdfuncao() {
		return idfuncao;
	}
	public void setIdfuncao(String idfuncao) {
		this.idfuncao = idfuncao;
	}
	public String getIdentidade() {
		return identidade;
	}
	public void setIdentidade(String identidade) {
		this.identidade = identidade;
	}
	public int getIdprojeto() {
		return idprojeto;
	}
	public void setIdprojeto(int idprojeto) {
		this.idprojeto = idprojeto;
	}
	public String getRazaosocial() {
		return razaosocial;
	}
	public void setRazaosocial(String razaosocial) {
		this.razaosocial = razaosocial;
	}
	public String getFuncao() {
		return funcao;
	}
	public void setFuncao(String funcao) {
		this.funcao = funcao;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public ProjetoEntidade(){
		id=0;
	}
	public int getStatusentidade() {
		return statusentidade;
	}
	public void setStatusentidade(int statusentidade) {
		this.statusentidade = statusentidade;
	}
	

}
