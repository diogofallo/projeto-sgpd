package br.com.mfap.sgpd.XML.gestao.projeto.cadastro.custoentidade.model;

public class CustoEntidadeModel {
	private int id;
	private String idPrjEntidade;
	private double valor;
	private int idClasseContabil;
	private String des;
	private int status;
	private String ent;
	private boolean novo;
	private boolean alterado;

	public boolean isAlterado() {
		return alterado;
	}

	public void setAlterado(boolean alterado) {
		this.alterado = alterado;
	}

	public boolean isNovo() {
		return novo;
	}

	public void setNovo(boolean novo) {
		this.novo = novo;
	}

	public String getEnt() {
		return ent;
	}

	public void setEnt(String ent) {
		this.ent = ent;
	}

	public int getStatus() {
		return status;
	}

	public void setStatus(int status) {
		this.status = status;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getIdPrjEntidade() {
		return idPrjEntidade;
	}

	public void setIdPrjEntidade(String idPrjEntidade) {
		this.idPrjEntidade = idPrjEntidade;
	}

	public double getValor() {
		return valor;
	}

	public void setValor(double valor) {
			this.valor = valor;
	}

	public int getIdClasseContabil() {
		return idClasseContabil;
	}

	public void setIdClasseContabil(int idClasseContabil) {
		this.idClasseContabil = idClasseContabil;
	}

	public String getDes() {
		return des;
	}

	public void setDes(String des) {
		this.des = des;
	}
}
