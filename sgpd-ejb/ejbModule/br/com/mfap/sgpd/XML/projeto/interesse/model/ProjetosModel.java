/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.mfap.sgpd.XML.projeto.interesse.model;

/**
 *
 * @author pedropaulo
 */
public class ProjetosModel {

    private int id;
    private String numAneel;
    private String nome;
    private String titulo;
    private int tema;
    private String nomeTema;
    private int interesse;
    private String stringInteresse;
    private String observacao;


	public ProjetosModel(int id, String numAneel, String nome, String titulo,
			int tema, String nomeTema, int interesse, String stringInteresse,
			String observacao) {
		
		this.id = id;
		this.numAneel = numAneel;
		this.nome = nome;
		this.titulo = titulo;
		this.tema = tema;
		this.nomeTema = nomeTema;
		this.interesse = interesse;
		this.stringInteresse = stringInteresse;
		this.observacao = observacao;
	}



	public ProjetosModel() {}
	
	

	public String getObservacao() {
		return observacao;
	}

	public void setObservacao(String observacao) {
		this.observacao = observacao;
	}

	public void setStringInteresse(String stringInteresse) {
		this.stringInteresse = stringInteresse;
	}

	public int getInteresse() {
        return interesse;
    }

    public void setInteresse(int interesse) {
        this.interesse = interesse;
    }
        
    public String getStringInteresse() {
        return stringInteresse;
    }

    public void setStringInteresse(int stringInteresse) {
        if (stringInteresse==0) this.stringInteresse="Não";
        if (stringInteresse==1) this.stringInteresse="Sim";
        if (stringInteresse==2) this.stringInteresse="Não especificado";
        
    }

    public String getNomeTema() {
        return nomeTema;
    }

    public String getTitulo() {
        return titulo;
    }

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

    public String getNome() {
        return nome;
    }

    public String getNumAneel() {
        return numAneel;
    }

    public int getTema() {
        return tema;
    }

    public void setNomeTema(String nomeTema) {
        this.nomeTema = nomeTema;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }


    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setNumAneel(String numAneel) {
        this.numAneel = numAneel;
    }

    public void setTema(int tema) {
        this.tema = tema;
    }

    
}

