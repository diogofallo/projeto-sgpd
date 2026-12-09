package br.com.mfap.sgpd.prj.risco.model;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

import br.com.mfap.sgpd.prj.projeto.model.PrjProjeto;

@Entity @Table(name="prj_classificacao_risco") @SequenceGenerator(name="seq_id_prj_classificacao_risco", sequenceName="seq_id_prj_classificacao_risco")
public class PrjClassificacaoRisco implements Serializable {
	@Id @Column(name="id") @GeneratedValue(generator="seq_id_prj_classificacao_risco")
	private Integer id;
	
	@ManyToOne @JoinColumn(name="id_projeto")
	private PrjProjeto projeto;
	
	@ManyToOne @JoinColumn(name="id_tipo_risco")
	private PrjTipoRisco tipoRisco;
	
	@ManyToOne @JoinColumn(name="id_probabilidade_risco")
	private PrjProbabilidadeRisco probabilidadeRisco;
	
	public PrjClassificacaoRisco() { }
	
	public PrjClassificacaoRisco(PrjProjeto projeto, PrjTipoRisco tipoRisco, PrjProbabilidadeRisco probabilidadeRisco) {
		this.projeto = projeto;
		this.tipoRisco = tipoRisco;
		this.probabilidadeRisco = probabilidadeRisco;
	}

	public Integer getId() { return id; }
	public void setId(Integer id) { this.id = id; }

	public PrjProjeto getProjeto() { return projeto; }
	public void setProjeto(PrjProjeto projeto) { this.projeto = projeto; }

	public PrjTipoRisco getTipoRisco() { return tipoRisco; }
	public void setTipoRisco(PrjTipoRisco tipoRisco) { this.tipoRisco = tipoRisco; }

	public PrjProbabilidadeRisco getProbabilidadeRisco() { return probabilidadeRisco; }
	public void setProbabilidadeRisco(PrjProbabilidadeRisco probabilidadeRisco) { this.probabilidadeRisco = probabilidadeRisco; }
}
