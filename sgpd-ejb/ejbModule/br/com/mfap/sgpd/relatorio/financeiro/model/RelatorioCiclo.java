package br.com.mfap.sgpd.relatorio.financeiro.model;

import java.util.Date;

public class RelatorioCiclo {
	private String ciclo;
	
	private Date datainicio;
	
	public RelatorioCiclo(String ciclo, Date datainicio) {
		this.ciclo = ciclo;
		this.datainicio = datainicio;
	}
	public RelatorioCiclo() {
		this.ciclo = "";
		this.datainicio = null;
	}
	public String getCiclo() {
		return ciclo;
	}
	public void setCiclo(String ciclo) {
		this.ciclo = ciclo;
	}
	public Date getDataInicio() {
		return datainicio;
	}
	public void setDataInicio(Date datainicio) {
		this.datainicio = datainicio;
	}

}
