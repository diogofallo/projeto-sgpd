package br.com.mfap.sgpd.XML.projeto.inic_execucao.model;

import java.util.Date;

public class InicExecProjetoModel {
	
	private int id;
	private int id_usuario;
    private Date dataInicio;
    private int  id_fktipo_compartilhamento;
    private String numAneel;
    private String nome;
    private String tpCompartilhamento;
    private String obs;

    public InicExecProjetoModel() {
    }

    public InicExecProjetoModel(int id_fkprojeto, Date dataInicio, int id_fktipo_compartilhamento, String numAneel,
            String nome, String tpCompartilhamento, String dataInicioT, String obs, int id_usuario) {

        this.id = id_fkprojeto;
        this.dataInicio = dataInicio;
        this.id_fktipo_compartilhamento = id_fktipo_compartilhamento;
        this.numAneel = numAneel;
        this.nome = nome;
        this.tpCompartilhamento = tpCompartilhamento;
        this.obs = obs;
        this.id_usuario = id_usuario;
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
    
    public Date getDataInicio() {
        return dataInicio;
    }

    public void setDataInicio(Date dataInicio) {
        this.dataInicio = dataInicio;
    }

    public int getId_fktipo_compartilhamento() {
        return id_fktipo_compartilhamento;
    }

    public void setId_fktipo_compartilhamento(int id_fktipo_compartilhamento) {
        this.id_fktipo_compartilhamento = id_fktipo_compartilhamento;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getNumAneel() {
        return numAneel;
    }

    public void setNumAneel(String numAneel) {
        this.numAneel = numAneel;
    }

    public String getTpCompartilhamento() {
        return tpCompartilhamento;
    }

    public void setTpCompartilhamento(String tpCompartilhamento) {
        this.tpCompartilhamento = tpCompartilhamento;
    }
    
    public String getObs() {
        return obs;
    }

    public void setObs(String obs) {
        this.obs = obs;
    }
}
