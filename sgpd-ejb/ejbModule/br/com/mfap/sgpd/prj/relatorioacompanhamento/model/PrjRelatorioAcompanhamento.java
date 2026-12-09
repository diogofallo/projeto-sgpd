package br.com.mfap.sgpd.prj.relatorioacompanhamento.model;

import java.io.Serializable;
import java.util.List;

import javax.persistence.Basic;
import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.Lob;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

import br.com.mfap.sgpd.prj.cronogramafisico.model.PrjCicloProjeto;

@Entity @Table(name="prj_relatorio_acompanhamento") @SequenceGenerator(name="seq_id_pk_prj_relat_acomp", sequenceName="seq_id_pk_prj_relat_acomp")
public class PrjRelatorioAcompanhamento implements Serializable {
	@Id @Column(name="id") @GeneratedValue(generator="seq_id_pk_prj_relat_acomp")
	private Integer id;
	
	@ManyToOne @JoinColumn(name="id_ciclo_projeto")
	private PrjCicloProjeto cicloProjeto;
	
	@Column(name="numero_relatorio")
	private Integer numeroRelatorio;
	
	@Column(name="ajustes")
	private String ajustes;
	
	@Lob @Basic(optional=true, fetch=FetchType.LAZY) @Column(name="justificativas", columnDefinition="CLOB")
	private String justificativas;
	
	@Column(name="enviado")
	private String enviado;
	
	@Column(name="orcamento_realizado")
	private Double orcamentoRealizado;
	
	@OneToMany(mappedBy="relatorioAcompanhamento", cascade={CascadeType.ALL}, fetch=FetchType.LAZY)
	private List<PrjEtapaRelatorio> etapaRelatorioList;
	
	public PrjRelatorioAcompanhamento() { }

	public Integer getId() { return id; }
	public void setId(Integer id) { this.id = id; }

	public PrjCicloProjeto getCicloProjeto() { return cicloProjeto; }
	public void setCicloProjeto(PrjCicloProjeto cicloProjeto) { this.cicloProjeto = cicloProjeto; }

	public Integer getNumeroRelatorio() { return numeroRelatorio; }
	public void setNumeroRelatorio(Integer numeroRelatorio) { this.numeroRelatorio = numeroRelatorio; }

	public String getAjustes() { return ajustes; }
	public void setAjustes(String ajustes) { this.ajustes = ajustes; }

	public String getJustificativas() { return justificativas; }
	public void setJustificativas(String justificativas) { this.justificativas = justificativas; }

	public String getEnviado() { return enviado; }
	public void setEnviado(String enviado) { this.enviado = enviado; }

	public Double getOrcamentoRealizado() { return orcamentoRealizado; }
	public void setOrcamentoRealizado(Double orcamentoRealizado) { this.orcamentoRealizado = orcamentoRealizado; }

	public List<PrjEtapaRelatorio> getEtapaRelatorioList() { return etapaRelatorioList; }
	public void setEtapaRelatorioList(List<PrjEtapaRelatorio> etapaRelatorioList) { this.etapaRelatorioList = etapaRelatorioList; }
}