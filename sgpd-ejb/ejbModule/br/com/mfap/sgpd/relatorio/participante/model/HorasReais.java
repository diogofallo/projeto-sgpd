package br.com.mfap.sgpd.relatorio.participante.model;

import java.io.Serializable;

public class HorasReais implements Serializable{
	private String periodo;
	private String projeto;
	private String nome_projeto;
	private String entidade;
	private double horas_real;	
	private double horas_pag_real;
	private double custo_horas;
	
	public HorasReais(String periodo, String projeto , String nome_projeto, String entidade, 
			double horas_real, double horas_pag_real) {
		this.periodo = periodo;
		this.projeto = projeto;
		this.nome_projeto = nome_projeto;
		this.entidade = entidade;
		this.horas_real = horas_real;
		this.horas_pag_real = horas_pag_real;
	}
	
	public HorasReais() {
		this.periodo = "";
		this.projeto = "";
		this.nome_projeto = "";
		this.entidade = "";
		this.horas_real = 0;
		this.horas_pag_real = 0;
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
	
	public double getHoras_real() {
		return horas_real;
	}

	public void setHoras_real(double horas_real) {
		this.horas_real = horas_real;
	}

	public double getHoras_pag_real() {
		return horas_pag_real;
	}

	public void setHoras_pag_real(double horas_pag_real) {
		this.horas_pag_real = horas_pag_real;
	}

	public double getCusto_horas() {
		return custo_horas;
	}

	public void setCusto_horas(double custo_horas) {
		this.custo_horas = custo_horas;
	}

	public String getNome_projeto() {
		return nome_projeto;
	}

	public void setNome_projeto(String nome_projeto) {
		this.nome_projeto = nome_projeto;
	}
	
}
