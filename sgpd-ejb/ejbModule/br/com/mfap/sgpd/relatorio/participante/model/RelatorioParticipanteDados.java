package br.com.mfap.sgpd.relatorio.participante.model;

import java.util.Date;

public class RelatorioParticipanteDados {
	
	private String periodo  = "";
	private String projeto  = "";
	private String entidade = ""; 
	private double horas_prev = 0 ;
	private double horas_real = 0;
	private double horas_pag_prev = 0;
	private double horas_pag_real = 0;
	private double custo_hora = 0;
	private double horas_exed = 0;
	private Date data;
	
	public RelatorioParticipanteDados(String projeto, String entidade, String periodo, double horas_prev,
			 double horas_real, double horas_pag_prev, double horas_pag_real, Date data) {
		
		this.projeto  = projeto;
		this.entidade = entidade;
		this.periodo  = periodo;
		this.horas_prev = horas_prev;
		this.horas_real = horas_real;
		this.horas_pag_prev = horas_pag_prev;
        this.horas_pag_real = horas_pag_real;
        this.data = data;
		
	}
	
	public RelatorioParticipanteDados() {
		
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

	public String getPeriodo() {
		return periodo;
	}

	public void setPeriodo(String periodo) {
		this.periodo = periodo;
	}

	public double getHoras_prev() {
		return horas_prev;
	}

	public void setHoras_prev(double horas_prev) {
		this.horas_prev = horas_prev;
	}

	public double getHoras_real() {
		return horas_real;
	}

	public void setHoras_real(double horas_real) {
		this.horas_real = horas_real;
	}

	public double getHoras_pag_prev() {
		return horas_pag_prev;
	}

	public void setHoras_pag_prev(double horas_pag_prev) {
		this.horas_pag_prev = horas_pag_prev;
	}

	public double getHoras_pag_real() {
		return horas_pag_real;
	}

	public void setHoras_pag_real(double horas_pag_real) {
		this.horas_pag_real = horas_pag_real;
	}

	public double getCusto_hora() {
		return custo_hora;
	}

	public void setCusto_hora(double custo_hora) {
		this.custo_hora = custo_hora;
	}

	public double getHoras_exed() {
		return horas_exed;
	}

	public void setHoras_exed(double horas_exed) {
		this.horas_exed = horas_exed;
	}

	public Date getData() {
		return data;
	}

	public void setData(Date data) {
		this.data = data;
	}
	
}
