package br.com.mfap.sgpd.prj.relatorioacompanhamento.model;

import java.io.Serializable;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

import br.com.mfap.sgpd.prj.cronogramafisico.model.PrjEtapaProjeto;

@Entity @Table(name="prj_etapa_relatorio") @SequenceGenerator(name="seq_id_prj_etapa_relatorio", sequenceName="seq_id_prj_etapa_relatorio")
public class PrjEtapaRelatorio implements Serializable {
	@Id @Column(name="id") @GeneratedValue(generator="seq_id_prj_etapa_relatorio")
	private Integer id;
	
	@ManyToOne @JoinColumn(name="id_etapa_projeto")
	private PrjEtapaProjeto etapaProjeto;
	
	@ManyToOne @JoinColumn(name="id_relatorio_acompanhamento")
	private PrjRelatorioAcompanhamento relatorioAcompanhamento;
	
	@Column(name="produto_entregue")
	private String produtoEntregue;
	
	@Column(name="justificativa")
	private String justificativa;
	
	@OneToMany(mappedBy="etapaRelatorio", cascade={CascadeType.ALL}, fetch=FetchType.LAZY)
	private List<PrjCronogramaEtapaRelatorio> cronogramaEtapaRelatorioList;
	
	public PrjEtapaRelatorio() { }

	public Integer getId() { return id; }
	public void setId(Integer id) { this.id = id; }

	public PrjEtapaProjeto getEtapaProjeto() { return etapaProjeto; }
	public void setEtapaProjeto(PrjEtapaProjeto etapaProjeto) { this.etapaProjeto = etapaProjeto; }

	public PrjRelatorioAcompanhamento getRelatorioAcompanhamento() { return relatorioAcompanhamento; }
	public void setRelatorioAcompanhamento(PrjRelatorioAcompanhamento relatorioAcompanhamento) { this.relatorioAcompanhamento = relatorioAcompanhamento; }
	
	public String getProdutoEntregue() { return produtoEntregue; }
	public void setProdutoEntregue(String produtoEntregue) { this.produtoEntregue = produtoEntregue; }

	public String getJustificativa() { return justificativa; }
	public void setJustificativa(String justificativa) { this.justificativa = justificativa; }

	public List<PrjCronogramaEtapaRelatorio> getCronogramaEtapaRelatorioList() { return cronogramaEtapaRelatorioList; }
	public void setCronogramaEtapaRelatorioList(List<PrjCronogramaEtapaRelatorio> cronogramaEtapaRelatorioList) { this.cronogramaEtapaRelatorioList = cronogramaEtapaRelatorioList; }
}