package br.com.mfap.sgpd.XML.projeto.cadastro.participante.model;

public class ProjetoParticipante {
	private int id;
	private String idfuncao;
	private String funcao;
	private String idtitulo;
	private String titulo;
	private String identidade;
	private String razaosocial;
	private String idpessoa;
	private String nome;
	private int status;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getIdfuncao() {
		return idfuncao;
	}
	public void setIdfuncao(String idfuncao) {
		this.idfuncao = idfuncao;
	}
	public String getFuncao() {
		return funcao;
	}
	public void setFuncao(String funcao) {
		this.funcao = funcao;
	}
	public String getIdtitulo() {
		return idtitulo;
	}
	public void setIdtitulo(String idtitulo) {
		this.idtitulo = idtitulo;
	}
	public String getTitulo() {
		return titulo;
	}
	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}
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
	public String getIdpessoa() {
		return idpessoa;
	}
	public void setIdpessoa(String idpessoa) {
		this.idpessoa = idpessoa;
	}
	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}
	public ProjetoParticipante() {
	}
	public int getStatus() {
		return status;
	}
	public void setStatus(int status) {
		this.status = status;
	}

}
