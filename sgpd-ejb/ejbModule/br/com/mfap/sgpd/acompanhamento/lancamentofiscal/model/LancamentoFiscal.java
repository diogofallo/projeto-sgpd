package br.com.mfap.sgpd.acompanhamento.lancamentofiscal.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.persistence.Transient;

import br.com.mfap.sgpd.prj.cronogramafisico.model.PrjCicloProjeto;
import br.com.mfap.sgpd.prj.rubricaaneel.model.PrjRubricaMenor;

@Entity @Table(name="lancamento_fiscal") @SequenceGenerator(name="seq_id_lancamento_fiscal", sequenceName="seq_id_lancamento_fiscal")
public class LancamentoFiscal {
	@Id @Column(name="id") @GeneratedValue(generator="seq_id_lancamento_fiscal")
	private Integer id;
	
	@ManyToOne @JoinColumn(name="id_rubrica_menor")
	private PrjRubricaMenor rubricaMenor;
	
	@ManyToOne @JoinColumn(name="id_prj_ciclo_projeto")
	private PrjCicloProjeto prjCicloProjeto;
	
	@Column(name="mes")
	private Integer mes;
	
	@Column(name="valor_aprovador")
	private Double valorAprovado;
	
	@Transient
	private Double valorPrevisto;
	
	@Transient
	private Double valorRealizado;
	
	public LancamentoFiscal() { }

	public Integer getId() { return id; }
	public void setId(Integer id) { this.id = id; }

	public PrjRubricaMenor getRubricaMenor() { return rubricaMenor; }
	public void setRubricaMenor(PrjRubricaMenor rubricaMenor) { this.rubricaMenor = rubricaMenor; }

	public PrjCicloProjeto getPrjCicloProjeto() { return prjCicloProjeto; }
	public void setPrjCicloProjeto(PrjCicloProjeto prjCicloProjeto) { this.prjCicloProjeto = prjCicloProjeto; }
	
	public Integer getMes() { return mes; }
	public void setMes(Integer mes) { this.mes = mes; }

	public Double getValorAprovado() { return valorAprovado; }
	public void setValorAprovado(Double valorAprovado) { this.valorAprovado = valorAprovado; }

	public Double getValorPrevisto() { return valorPrevisto; }
	public void setValorPrevisto(Double valorPrevisto) { this.valorPrevisto = valorPrevisto; }

	public Double getValorRealizado() { return valorRealizado; }
	public void setValorRealizado(Double valorRealizado) { this.valorRealizado = valorRealizado; }
}