package br.com.mfap.sgpd.prj.rubricaaneel.model;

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

@Entity @Table(name="prj_projeto_obs_rubrica") @SequenceGenerator(name="seq_id_prj_projeto_obs_rubrica", sequenceName="seq_id_prj_projeto_obs_rubrica")
public class PrjProjetoObservacaoRubrica implements Serializable {
	@Id @Column(name="id") @GeneratedValue(generator="seq_id_prj_projeto_obs_rubrica")
	private Integer id;
	
	@ManyToOne @JoinColumn(name="id_projeto")
	private PrjProjeto projeto;
	
	@ManyToOne @JoinColumn(name="id_rubrica_aneel")
	private PrjRubricaAneel rubricaAneel;
	
	@Column(name="observacao")
	private String observacao;
	
	public PrjProjetoObservacaoRubrica() { }

	public Integer getId() { return id; }
	public void setId(Integer id) { this.id = id; }

	public PrjProjeto getProjeto() { return projeto; }
	public void setProjeto(PrjProjeto projeto) { this.projeto = projeto; }

	public PrjRubricaAneel getRubricaAneel() { return rubricaAneel; }
	public void setRubricaAneel(PrjRubricaAneel rubricaAneel) { this.rubricaAneel = rubricaAneel; }

	public String getObservacao() { return observacao; }
	public void setObservacao(String observacao) { this.observacao = observacao; }
}
