package br.com.mfap.sgpd.acompanhamento.titularizacao.model;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

import br.com.mfap.sgpd.prj.cronogramafisico.model.PrjCicloProjeto;
import br.com.mfap.sgpd.prj.entidade.model.PrjEntidade;
import br.com.mfap.sgpd.prj.pessoa.model.PrjPessoa;

@Entity @Table(name="titularizacao") @SequenceGenerator(name="seq_id_titularizacao", sequenceName="seq_id_titularizacao")
public class Titularizacao implements Serializable {
	@Id @Column(name="id") @GeneratedValue(generator="seq_id_titularizacao")
	private Integer id;
	
	@Column(name="mes")
	private Integer mes;
	
	@Column(name="area_pesquisa")
	private String areaPesquisa;
	
	@Column(name="titulo_trabalho")
	private String tituloTrabalho;
	
	@Column(name="data_conclusao")
	private Date dataConclusao;
	
	@ManyToOne @JoinColumn(name="id_prj_ciclo_projeto")
	private PrjCicloProjeto prjCicloProjeto;
	
	@ManyToOne @JoinColumn(name="id_prj_tit_capacitacao")
	private PrjTituloCapacitacao tituloCapacitacao;
	
	@ManyToOne @JoinColumn(name="id_prj_pessoa")
	private PrjPessoa participante;
	
	@ManyToOne @JoinColumn(name="id_prj_entidade")
	private PrjEntidade entidade;	
	
	public Titularizacao() { }

	public Integer getId() { return id;}
	public void setId(Integer id) {
		this.id = id;
	}

	public PrjCicloProjeto getPrjCicloProjeto() { return prjCicloProjeto; }
	public void setPrjCicloProjeto(PrjCicloProjeto prjCicloProjeto) { 
		this.prjCicloProjeto = prjCicloProjeto; 
	}
	
	public PrjTituloCapacitacao getTituloCapacitacao() { return tituloCapacitacao; }
	public void setTituloCapacitacao(PrjTituloCapacitacao tituloCapacitacao) {
		this.tituloCapacitacao = tituloCapacitacao;
	}
	
	public PrjEntidade getEntidade() { return entidade; }
	public void setEntidade(PrjEntidade entidade) {
		this.entidade = entidade;
	}
	
	public PrjPessoa getParticipante() { return participante; }
	public void setParticipante(PrjPessoa participante) {
		this.participante = participante;
	}
	
	public Integer getMes(){ return mes; }
	public void setMes(Integer mes) {
		this.mes = mes;
	}
	
	public String getAreaPesquisa() { return areaPesquisa; }
	public void setAreaPesquisa(String areaPesquisa) {
		this.areaPesquisa = areaPesquisa;
	}
	
	public String getTituloTrabalho() { return tituloTrabalho; }
	public void setTituloTrabalho(String tituloTrabalho) {
		this.tituloTrabalho = tituloTrabalho;
	}
	
	public Date getDataConclusao() { return dataConclusao; }
    public void setDataConclusao(Date dataConclusao) {
        this.dataConclusao = dataConclusao;
    }
}
