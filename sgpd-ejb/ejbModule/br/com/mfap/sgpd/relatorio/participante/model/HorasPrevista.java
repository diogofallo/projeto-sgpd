package br.com.mfap.sgpd.relatorio.participante.model;

import java.io.Serializable;

public class HorasPrevista implements Serializable{
	private String periodo;
	private String projeto;
	private String nome_projeto;
	private String entidade;
	private double horas_prev;	
	private double horas_pag_prev;
	private double custo_horas;
	
	public double getCusto_horas() {
		return custo_horas;
	}

	public void setCusto_horas(double custo_horas) {
		this.custo_horas = custo_horas;
	}

	public HorasPrevista(String periodo, String projeto , String nome_projeto, String entidade, double horas_prev, 
			double horas_pag_prev) {
		this.periodo = periodo;
		this.projeto = projeto;
		this.nome_projeto = nome_projeto;
		this.entidade = entidade;
		this.horas_prev = horas_prev;
		this.horas_pag_prev = horas_pag_prev;
	}
	
	public HorasPrevista() {
		this.periodo = "";
		this.projeto = "";
		this.nome_projeto = "";
		this.entidade = "";
		this.horas_prev = 0;
		this.horas_pag_prev = 0;
	}

	public String getPeriodo() {
		return periodo;
	}

	public void setPeriodo(String periodo) {
		this.periodo = periodo;
	}
	
	public String getProjeto() {
		return projeto;
	}

	public void setProjeto(String projeto) {
		this.projeto = projeto;
	}
	
	public String getEntidade() {
		return entidade;
	}

	public void setEntidade(String entidade) {
		this.entidade = entidade;
	}
	
	public double getHoras_prev() {
		return horas_prev;
	}

	public void setHoras_prev(double horas_prev) {
		this.horas_prev = horas_prev;
	}

	public double getHoras_pag_prev() {
		return horas_pag_prev;
	}

	public void setHoras_pag_prev(double horas_pag_prev) {
		this.horas_pag_prev = horas_pag_prev;
	}

	public String getNome_projeto() {
		return nome_projeto;
	}

	public void setNome_projeto(String nome_projeto) {
		this.nome_projeto = nome_projeto;
	}
	
}
