package br.com.mfap.sgpd.XML.projeto.prorrogacao.model;

import java.util.Date;

public class ProjetosDuracaoModel {
	
	 private int id;
	 private Date dataCad;
	 private int duracao;
	    
	 public ProjetosDuracaoModel() {}
	    
	 public ProjetosDuracaoModel(int id,Date dataCad, int duracao) {
		 this.id = id;
		 this.dataCad = dataCad;
	     this.duracao = duracao;
	 }
	 
	 public int getId() {
		return id;
	 }

	 public void setId(int id) {
		this.id = id;
	 }
	 
	 public Date getDataCad() {
		return dataCad;
	 }

	 public void setDataCad(Date dataCad) {
		this.dataCad = dataCad;
	 }

	 public int getDuracao() {
		return duracao;
	 }

	 public void setDuracao(int duracao) {
		this.duracao = duracao;
	 }

}
