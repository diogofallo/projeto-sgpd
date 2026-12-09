package br.com.mfap.sgpd.relatorio.financeiro.model;

import java.io.Serializable;

public class Fisico implements Serializable{
	private String periodo;
	
	private double inv;
	
	private double desp;
	
	public Fisico(String periodo, double inv, double desp) {
		this.periodo = periodo;
		this.inv = inv;
		this.desp = desp;
	}
	public Fisico() {
		this.periodo = "";
		this.inv = 0;
		this.desp = 0;
	}
	public String getPeriodo() {
		return periodo;
	}
	public void setPeriodo(String periodo) {
		this.periodo = periodo;
	}
	public double getInv() {
		return inv;
	}
	public void setInv(double inv) {
		this.inv = inv;
	}
	public double getDesp() {
		return desp;
	}
	public void setDesp(double desp) {
		this.desp = desp;
	}
}
