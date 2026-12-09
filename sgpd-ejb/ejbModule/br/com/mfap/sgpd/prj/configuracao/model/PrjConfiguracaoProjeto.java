package br.com.mfap.sgpd.prj.configuracao.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

import br.com.mfap.sgpd.prj.projeto.model.PrjProjeto;

@Entity @Table(name="prj_configuracao_projeto") @SequenceGenerator(name="seq_id_prj_config_projeto", sequenceName="seq_id_prj_config_projeto")
public class PrjConfiguracaoProjeto {
	@Id @Column(name="id") @GeneratedValue(generator="seq_id_prj_config_projeto")
	private Integer id;
	
	@ManyToOne @JoinColumn(name="id_projeto")
	private PrjProjeto projeto;
	
	@Column(name="identificador_prj")
	private Integer identificadorPrj;
	
	@Column(name="descricao")
	private String descricao;
	
	@Column(name="valor")
	private String valor;
	
	public PrjConfiguracaoProjeto() { }

	public Integer getId() { return id; }
	public void setId(Integer id) { this.id = id; }

	public PrjProjeto getProjeto() { return projeto; }
	public void setProjeto(PrjProjeto projeto) { this.projeto = projeto; }

	public Integer getIdentificadorPrj() { return identificadorPrj; }
	public void setIdentificadorPrj(Integer identificadorPrj) { this.identificadorPrj = identificadorPrj; }

	public String getDescricao() { return descricao; }
	public void setDescricao(String descricao) { this.descricao = descricao; }

	public String getValor() { return valor; }
	public void setValor(String valor) { this.valor = valor; }
}
