package br.com.mfap.sgpd.XML.gestao.programa.programaped.model;

import java.util.Date;

public class ProgramaPedModel {
	private String identidade;
	private String razaosocial;
	private String nomecomposto;
	private Date datainicial;
	private Date datafinal;
	private String justificativas;
	private String objetivos;
	private int id;
	private int status;
	
	
	public ProgramaPedModel(String identidade, String razaosocial,
			String nomecomposto, Date datainicial, Date datafinal,
			String justificativas, String objetivos, int id, int status) {
		
		this.identidade = identidade;
		this.razaosocial = razaosocial;
		this.nomecomposto = nomecomposto;
		this.datainicial = datainicial;
		this.datafinal = datafinal;
		this.justificativas = justificativas;
		this.objetivos = objetivos;
		this.id = id;
		this.status = status;
	}



	public ProgramaPedModel(){}
	
	
	
	public String getNomecomposto() {
		return nomecomposto;
	}

	public void setNomecomposto(String nomecomposto) {
		this.nomecomposto = nomecomposto;
	}

	public Date getDatainicial() {
		return datainicial;
	}

	public void setDatainicial(Date datainicial) {
		this.datainicial = datainicial;
	}

	public Date getDatafinal() {
		return datafinal;
	}

	public void setDatafinal(Date datafinal) {
		this.datafinal = datafinal;
	}

	public String getJustificativas() {
		return justificativas;
	}

	public void setJustificativas(String justificativas) {
		this.justificativas = justificativas;
	}

	public String getObjetivos() {
		return objetivos;
	}

	public void setObjetivos(String objetivos) {
		this.objetivos = objetivos;
	}

	public String getIdentidade() {
		return identidade;
	}

	public void setIdentidade(String identidade) {
		this.identidade = identidade;
	}

	public String getRazaosocial() {
		return razaosocial;
	}

	public void setRazaosocial(String razaosocial) {
		this.razaosocial = razaosocial;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public int getStatus() {
		return status;
	}

	public void setStatus(int status) {
		this.status = status;
	}
	
	

	
	
}
