package br.com.mfap.sgpd.prj.palavrachave.model;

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

@Entity @Table(name="prj_palavra_chave") @SequenceGenerator(name="seq_id_prj_palavra_chave", sequenceName="seq_id_prj_palavra_chave")
public class PrjPalavraChave implements Serializable {
	@Id @Column(name="id") @GeneratedValue(generator="seq_id_prj_palavra_chave")
	private Integer id;
	
	@Column(name="descricao")
	private String descricao;
	
	@ManyToOne @JoinColumn(name="id_projeto")
	private PrjProjeto projeto;
	
	public PrjPalavraChave() { }
	
	public PrjPalavraChave(PrjProjeto projeto, String descricao) { 
		this.projeto = projeto;
		this.descricao = descricao;
	}

	public Integer getId() { return id; }
	public void setId(Integer id) { this.id = id; }

	public String getDescricao() { return descricao; }
	public void setDescricao(String descricao) { this.descricao = descricao; }

	public PrjProjeto getProjeto() { return projeto; }
	public void setProjeto(PrjProjeto projeto) { this.projeto = projeto; }
}
