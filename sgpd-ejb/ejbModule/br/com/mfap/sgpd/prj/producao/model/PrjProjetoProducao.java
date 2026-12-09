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
import javax.persistence.ManyToOne;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

import br.com.mfap.sgpd.prj.projeto.model.PrjProjeto;

/**
 * @author Rodrigo
 *
 */
@Entity @Table(name="prj_projeto_producao") @SequenceGenerator(name="seq_id_prj_projeto_producao", sequenceName="seq_id_prj_projeto_producao")
public class PrjProjetoProducao implements Serializable {
	@Id @Column(name="id") @GeneratedValue(generator="seq_id_prj_projeto_producao")
	private Integer id;
	
	@ManyToOne @JoinColumn(name="id_projeto")
	private PrjProjeto projeto;
	
	@ManyToOne @JoinColumn(name="id_tipo_produto")
	private PrjTipoProduto tipoProduto;
	
	@Lob @Column(name="justificativa_relatorio_final") @Basic(fetch=FetchType.LAZY)
	private String justificativaRelatorioFinal;
	
	public PrjProjetoProducao() { }
	
	public PrjProjetoProducao(PrjProjeto projeto, PrjTipoProduto tipoProduto, String justificativaRelatorioFinal) { 
		this.projeto = projeto;
		this.tipoProduto = tipoProduto;
		this.justificativaRelatorioFinal = justificativaRelatorioFinal;
	}

	public Integer getId() { return id; }
	public void setId(Integer id) { this.id = id; }

	public PrjProjeto getProjeto() { return projeto; }
	public void setProjeto(PrjProjeto projeto) { this.projeto = projeto; }

	public PrjTipoProduto getTipoProduto() { return tipoProduto; }
	public void setTipoProduto(PrjTipoProduto tipoProduto) { this.tipoProduto = tipoProduto; }

	public String getJustificativaRelatorioFinal() { return justificativaRelatorioFinal; }
	public void setJustificativaRelatorioFinal(String justificativaRelatorioFinal) { this.justificativaRelatorioFinal = justificativaRelatorioFinal; }
}
