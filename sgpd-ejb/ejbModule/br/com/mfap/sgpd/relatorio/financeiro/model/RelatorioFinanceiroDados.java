package br.com.mfap.sgpd.relatorio.financeiro.model;

import java.util.Date;

public class RelatorioFinanceiroDados {
	private double mop_prev = 0;
	private double mop_real = 0;
	private double inv_prev = 0;
	private double inv_real = 0;
	private double desp_prev = 0;
	private double desp_real = 0;
	private String periodo = "";
	private java.util.Date data;
	
	public RelatorioFinanceiroDados(double mop_prev, double mop_real, double inv_prev,
			double inv_real, double desp_prev, double desp_real,
			String periodo, Date data, String ciclo) {
		this.mop_prev = mop_prev;
		this.mop_real = mop_real;
		this.inv_prev = inv_prev;
		this.inv_real = inv_real;
		this.desp_prev = desp_prev;
		this.desp_real = desp_real;
		this.periodo = periodo;
		this.data = data;
	}
	
	public RelatorioFinanceiroDados() {

	}

	public double getMop_prev() {
		return mop_prev;
	}

	public void setMop_prev(double mop_prev) {
		this.mop_prev = mop_prev;
	}

	public double getMop_real() {
		return mop_real;
	}

	public void setMop_real(double mop_real) {
		this.mop_real = mop_real;
	}

	public double getInv_prev() {
		return inv_prev;
	}

	public void setInv_prev(double inv_prev) {
		this.inv_prev = inv_prev;
	}

	public double getInv_real() {
		return inv_real;
	}

	public void setInv_real(double inv_real) {
		this.inv_real = inv_real;
	}

	public double getDesp_prev() {
		return desp_prev;
	}

	public void setDesp_prev(double desp_prev) {
		this.desp_prev = desp_prev;
	}

	public double getDesp_real() {
		return desp_real;
	}

	public void setDesp_real(double desp_real) {
		this.desp_real = desp_real;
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
