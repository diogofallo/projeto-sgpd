package br.com.mfap.sgpd.prj.producao.model;

import java.io.Serializable;

import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.Lob;
import javax.persistence.OneToOne;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

import br.com.mfap.sgpd.prj.projeto.model.PrjProjeto;

@Entity @Table(name="prj_especificacao_producao") @SequenceGenerator(name="seq_id_prj_espec_producao", sequenceName="seq_id_prj_espec_producao")
public class PrjEspecificacaoProducao implements Serializable {
	@Id @Column(name="id") @GeneratedValue(generator="seq_id_prj_espec_producao")
	private Integer id;
	
	@Lob @Basic(optional=true, fetch=FetchType.LAZY) @Column(name="descricao")
	private String descricao;
	
	@OneToOne @JoinColumn(name="id_projeto")
	private PrjProjeto projeto;
	
	public PrjEspecificacaoProducao() { }
	
	public PrjEspecificacaoProducao(PrjProjeto projeto, String descricao) { 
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
