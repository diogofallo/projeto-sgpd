package br.com.mfap.sgpd.relatorio.entidade.model;

public class RelatorioEntidadeDados {
	private String entidade = "";
	private String nome_entidade = "";
	private String cnpj     = "";
	private String projeto  = "";
	private String coordenador = "";
	private String data;
	private double total_prev = 0;
	private int duracao = 0;
	private String sigla_entid = "";
	
	public RelatorioEntidadeDados(String entidade, String cnpj, String projeto, String sigla_entid, 
			String coordenador, double total_prev, String data, String nome_entidade, int duracao){
		this.entidade = entidade;
		this.cnpj = cnpj;
		this.projeto = projeto;
		this.coordenador = coordenador;
		this.total_prev  = total_prev;
		this.data        = data;
		this.nome_entidade = nome_entidade;
		this.duracao = duracao;
		this.sigla_entid = sigla_entid;
	}
	
	public RelatorioEntidadeDados() {

	}
	
	public String getEntidade() {
		return entidade;
	}

	public void setEntidade(String entidade) {
		this.entidade = entidade;
	}
	
	public String getNome_entidade() {
		return nome_entidade;
	}

	public void setNome_entidade(String nome_entidade) {
		this.nome_entidade = nome_entidade;
	}
	
	public String getCnpj() {
		return cnpj;
	}

	public void setCnpj(String cnpj) {
		this.cnpj = cnpj;
	}
	
	public String getProjeto() {
		return projeto;
	}

	public void setProjeto(String projeto) {
		this.projeto = projeto;
	}
	
	public String getCoordenador() {
		return coordenador;
	}

	public void setCoordenador(String coordenador) {
		this.coordenador = coordenador;
	}
	
	public double getTotal_prev() {
		return total_prev;
	}

	public void setTotal_prev(double total_prev) {
		this.total_prev = total_prev;
	}
	
	public String getData() {
		return data;
	}

	public void setData(String data) {
		this.data = data;
	}
	
	public int getDuracao() {
		return duracao;
	}

	public void setDuracao(int duracao) {
		this.duracao = duracao;
	}
	
	public String getSigla_entid() {
		return sigla_entid;
	}

	public void setSigla_entid(String sigla_entid) {
		this.sigla_entid = sigla_entid;
	}
	
}
