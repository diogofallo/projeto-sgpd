package br.com.mfap.sgpd.XML.projeto.cadastro.recursos.model;

public class ProjetoRecursos {
	private int id;
	private String identidade;
	private String razaosocial;
	private String idexecutora;
	private String executora;
	private String idcc;
	private String cc;
	private Double valor;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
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
	public String getIdexecutora() {
		return idexecutora;
	}
	public void setIdexecutora(String idexecutora) {
		this.idexecutora = idexecutora;
	}
	public String getExecutora() {
		return executora;
	}
	public void setExecutora(String executora) {
		this.executora = executora;
	}
	public String getIdcc() {
		return idcc;
	}
	public void setIdcc(String idcc) {
		this.idcc = idcc;
	}
	public String getCc() {
		return cc;
	}
	public void setCc(String cc) {
		this.cc = cc;
	}
	public Double getValor() {
		return valor;
	}
	public void setValor(Double valor) {
		this.valor = valor;
	}
	public ProjetoRecursos(){}
}
