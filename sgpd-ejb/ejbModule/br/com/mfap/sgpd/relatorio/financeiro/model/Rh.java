package br.com.mfap.sgpd.relatorio.financeiro.model;

import java.io.Serializable;

public class Rh implements Serializable{
	private String periodo;
	
	private double proprio;
	
	private double terceiro;
	
	public Rh(String periodo, double proprio, double terceiro) {
		this.periodo = periodo;
		this.proprio = proprio;
		this.terceiro = terceiro;
	}
	public Rh() {
		this.periodo = "";
		this.proprio = 0;
		this.terceiro = 0;
	}
	public String getPeriodo() {
		return periodo;
	}
	public void setPeriodo(String periodo) {
		this.periodo = periodo;
	}
	public double getProprio() {
		return proprio;
	}
	public void setProprio(double proprio) {
		this.proprio = proprio;
	}
	public double getTerceiro() {
		return terceiro;
	}
	public void setTerceiro(double terceiro) {
		this.terceiro = terceiro;
	}
}
