package br.com.mfap.sgpd.XML.projeto.prorrogacao.model;

import java.util.Date;

public class PdProjetoProrrogacaoModel {
	
	private int id;
	private int id_usuario;
	private int novaDuracao;
	private int duracaoAtual;
	private int duracao;
	
	private Date dataCad;
	private Date dataAlt;
    private Date dataIncio;
    
	private String nomeProjeto;
	private String obs;

    public PdProjetoProrrogacaoModel() {
    }
    
    public PdProjetoProrrogacaoModel(int id, int id_usuario, int novaDuracao, int duracaoAtual, 
    		Date dataAlt, Date dataInicio,String obs, Date dataCad, int duracao){
    		
    	this.id = id;
    	this.id_usuario = id_usuario;
    	this.novaDuracao = novaDuracao;
    	this.duracaoAtual = duracaoAtual;
    	this.dataAlt = dataAlt;
    	this.dataIncio = dataInicio;
    	this.dataCad = dataCad;
	    this.duracao = duracao;
    	
    }
    
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }
    
    public int getId_usuario() {
        return id_usuario;
    }

    public void setId_usuario(int id_usuario) {
        this.id_usuario = id_usuario;
    }
     
    public int getNovaDuracao() {
		return novaDuracao;
	}

	public void setNovaDuracao(int novaDuracao) {
		this.novaDuracao = novaDuracao;
	}
    
	public int getDuracaoAtual() {
		return duracaoAtual;
	}

	public void setDuracaoAtual(int duracaoAtual) {
		this.duracaoAtual = duracaoAtual;
	}
	
	public Date getDataIncio() {
		return dataIncio;
	}

	public void setDataIncio(Date dataIncio) {
		this.dataIncio = dataIncio;
	}
	
	public Date getDataAlt() {
		return dataAlt;
	}

	public void setDataAlt(Date dataAlt) {
		this.dataAlt = dataAlt;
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
	
    public String getObs() {
        return obs;
    }

    public void setObs(String obs) {
        this.obs = obs;
    }

	public String getNomeProjeto() {
		return nomeProjeto;
	}

	public void setNomeProjeto(String nomeProjeto) {
		this.nomeProjeto = nomeProjeto;
	}
}
