package br.com.mfap.sgpd.prj.beneficio.model;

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
@Entity @Table(name="PRJ_PROJETO_BENEFICIO") @SequenceGenerator(name="seq_id_prj_projeto_beneficio", sequenceName="seq_id_prj_projeto_beneficio")
public class PrjProjetoBeneficio implements Serializable {
	@Id @Column(name="id") @GeneratedValue(generator="seq_id_prj_projeto_beneficio")
	private Integer id;

	@ManyToOne @JoinColumn(name="ID_PROJETO")
	private PrjProjeto projeto;

	@ManyToOne @JoinColumn(name="ID_BENEFICIO")
	private PrjBeneficio beneficio;
	
	@Lob @Basic(optional=true, fetch=FetchType.LAZY) @Column(name="complemento")
	private String complemento;
	
	@Column(name="quantidade_beneficio")
	private Integer quantidadeBeneficio;
	
	@Lob @Column(name="justificativa_relatorio_final") @Basic(fetch=FetchType.LAZY)
	private String justificativaRelatorioFinal;

	public PrjProjetoBeneficio() { }
	
	public PrjProjetoBeneficio(PrjProjeto projeto, PrjBeneficio beneficio, String complemento, Integer quantidadeBeneficio, String justificativaRelatorioFinal) { 
		this.projeto = projeto;
		this.beneficio = beneficio;
		this.complemento = complemento;
		this.quantidadeBeneficio = quantidadeBeneficio;
		this.justificativaRelatorioFinal = justificativaRelatorioFinal;
	}

	public Integer getId() { return id; }
	public void setId(Integer id) { this.id = id; }

	public PrjProjeto getProjeto() { return projeto; }
	public void setProjeto(PrjProjeto projeto) { this.projeto = projeto; }

	public PrjBeneficio getBeneficio() { return beneficio; }
	public void setBeneficio(PrjBeneficio beneficio) { this.beneficio = beneficio; }

	public String getComplemento() { return complemento; }
	public void setComplemento(String complemento) { this.complemento = complemento; }

	public Integer getQuantidadeBeneficio() { return quantidadeBeneficio; }
	public void setQuantidadeBeneficio(Integer quantidadeBeneficio) { this.quantidadeBeneficio = quantidadeBeneficio; }

	public String getJustificativaRelatorioFinal() { return justificativaRelatorioFinal; }
	public void setJustificativaRelatorioFinal(String justificativaRelatorioFinal) { this.justificativaRelatorioFinal = justificativaRelatorioFinal; }
}
