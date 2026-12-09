package br.com.mfap.sgpd.prj.cronogramafisico.model;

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
import javax.persistence.OneToOne;
import javax.persistence.OrderBy;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

import br.com.mfap.sgpd.cadastro.cicloprojeto.model.CicloProjeto;
import br.com.mfap.sgpd.prj.projeto.model.PrjProjeto;
import br.com.mfap.sgpd.prj.relatorioacompanhamento.model.PrjRelatorioAcompanhamento;

@Entity @Table(name="prj_ciclo_projeto") @SequenceGenerator(name="seq_id_prj_ciclo_projeto", sequenceName="seq_id_prj_ciclo_projeto")
public class PrjCicloProjeto implements Serializable {
	@Id @Column(name="id") @GeneratedValue(generator="seq_id_prj_ciclo_projeto")
	private Integer id;
	
	@ManyToOne @JoinColumn(name="id_projeto")
	private PrjProjeto projeto;
	
	@Column(name="numero_ciclo")
	private Integer numeroCiclo;
	
	@Column(name="ano")
	private Integer ano;

	@OneToOne(mappedBy="prjCicloProjeto")
	private CicloProjeto cicloProjeto; 
	
	@OneToMany(mappedBy="ciclo", cascade={CascadeType.ALL}, fetch=FetchType.LAZY)
	@OrderBy("numeroEtapa")
	private List<PrjEtapaProjeto> etapaList;
	
	@OneToMany(mappedBy="cicloProjeto", cascade={CascadeType.ALL}, fetch=FetchType.LAZY)
	private List<PrjRelatorioAcompanhamento> relatorioAcompanhamentoList;
	
	@OneToMany(mappedBy="cicloProjeto", cascade={CascadeType.ALL}, fetch=FetchType.LAZY)
	private List<PrjValorRubricaCicloEntidade> valorRubricaCicloEntidadeList;
	
	public PrjCicloProjeto() { }

	public PrjCicloProjeto(PrjProjeto projeto, Integer numeroCiclo, Integer ano) {
		this.projeto = projeto;
		this.numeroCiclo = numeroCiclo;
		this.ano = ano;
	}

	public Integer getId() { return id; }
	public void setId(Integer id) { this.id = id; }

	public PrjProjeto getProjeto() { return projeto; }
	public void setProjeto(PrjProjeto projeto) { this.projeto = projeto; }

	public Integer getNumeroCiclo() { return numeroCiclo; }
	public void setNumeroCiclo(Integer numeroCiclo) { this.numeroCiclo = numeroCiclo; }

	public Integer getAno() { return ano; }
	public void setAno(Integer ano) { this.ano = ano; }

	public List<PrjEtapaProjeto> getEtapaList() { return etapaList; }
	public void setEtapaList(List<PrjEtapaProjeto> etapaList) { this.etapaList = etapaList; }

	public CicloProjeto getCicloProjeto() { return cicloProjeto; }
	public void setCicloProjeto(CicloProjeto cicloProjeto) { this.cicloProjeto = cicloProjeto; }

	public List<PrjRelatorioAcompanhamento> getRelatorioAcompanhamentoList() { return relatorioAcompanhamentoList; }
	public void setRelatorioAcompanhamentoList(List<PrjRelatorioAcompanhamento> relatorioAcompanhamentoList) { this.relatorioAcompanhamentoList = relatorioAcompanhamentoList; }

	public List<PrjValorRubricaCicloEntidade> getValorRubricaCicloEntidadeList() { return valorRubricaCicloEntidadeList; }
	public void setValorRubricaCicloEntidadeList(List<PrjValorRubricaCicloEntidade> valorRubricaCicloEntidadeList) { this.valorRubricaCicloEntidadeList = valorRubricaCicloEntidadeList; }
	
	public boolean equals(Object o) {
		if(o instanceof PrjCicloProjeto) {
			PrjCicloProjeto c = (PrjCicloProjeto) o;
			if(c.getId().equals(id)) {
				return true;
			}
		}
		
		return false;
	}
}
