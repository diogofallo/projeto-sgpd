package br.com.mfap.sgpd.relatorio.fiscal.model;

import java.util.Date;

public class RelatorioFiscalDados {
	private double total_prev = 0;
	private double total_real = 0;
	private double total_aprov = 0;
	private String periodo = "";
	private Date data;
	
	public RelatorioFiscalDados(double total_prev, double total_real, double total_aprov,
			String periodo, Date data, String ciclo) {
		this.total_prev  = total_prev;
		this.total_real  = total_real;
		this.total_aprov = total_aprov;
		this.periodo = periodo;
		this.data = data;
	}
	
	public RelatorioFiscalDados() {

	}

	public double getTotal_prev() {
		return total_prev;
	}

	public void setTotal_prev(double total_prev) {
		this.total_prev = total_prev;
	}

	public double getTotal_real() {
		return total_real;
	}

	public void setTotal_real(double total_real) {
		this.total_real = total_real;
	}

	public double getTotal_aprov() {
		return total_aprov;
	}

	public void setTotal_aprov(double total_aprov) {
		this.total_aprov = total_aprov;
	}

	public String getPeriodo() {
		return periodo;
	}

	public void setPeriodo(String periodo) {
		this.periodo = periodo;
	}

	public java.util.Date getData() {
		return data;
	}

	public void setData(java.util.Date data) {
		this.data = data;
	}

}
