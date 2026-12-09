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
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

@Entity @Table(name="prj_etapa_projeto") @SequenceGenerator(name="seq_id_prj_etapa_projeto", sequenceName="seq_id_prj_etapa_projeto")
public class PrjEtapaProjeto implements Serializable {
	@Id @Column(name="id") @GeneratedValue(generator="seq_id_prj_etapa_projeto")
	private Integer id;
	
	@ManyToOne @JoinColumn(name="id_ciclo")
	private PrjCicloProjeto ciclo;
	
	@Column(name="numero_etapa")
	private Integer numeroEtapa;
	
	@Column(name="nome")
	private String nome;
	
	@Column(name="descricao")
	private String descricao;
	
	@Column(name="texto_produto")
	private String textoProduto;
	
	@OneToMany(mappedBy="etapa", cascade={CascadeType.ALL}, fetch=FetchType.LAZY)
	private List<PrjCronogramaFisico> cronogramaFisicoList;
	
	public PrjEtapaProjeto() { }

	public PrjEtapaProjeto(PrjCicloProjeto ciclo, Integer numeroEtapa, String nome, String descricao, String textoProduto) {
		this.ciclo = ciclo;
		this.numeroEtapa = numeroEtapa;
		this.nome = nome;
		this.descricao = descricao;
		this.textoProduto = textoProduto;
	}

	public Integer getId() { return id; }
	public void setId(Integer id) { this.id = id; }

	public PrjCicloProjeto getCiclo() { return ciclo; }
	public void setCiclo(PrjCicloProjeto ciclo) { this.ciclo = ciclo; }

	public Integer getNumeroEtapa() { return numeroEtapa; }
	public void setNumeroEtapa(Integer numeroEtapa) { this.numeroEtapa = numeroEtapa; }

	public String getNome() { return nome; }
	public void setNome(String nome) { this.nome = nome; }

	public String getDescricao() { return descricao; }
	public void setDescricao(String descricao) { this.descricao = descricao; }

	public String getTextoProduto() { return textoProduto; }
	public void setTextoProduto(String textoProduto) { this.textoProduto = textoProduto; }

	public List<PrjCronogramaFisico> getCronogramaFisicoList() { return cronogramaFisicoList; }
	public void setCronogramaFisicoList(List<PrjCronogramaFisico> cronogramaFisicoList) { this.cronogramaFisicoList = cronogramaFisicoList; }
	
	public boolean equals(Object o) {
		if(o instanceof PrjEtapaProjeto) {
			PrjEtapaProjeto e = (PrjEtapaProjeto)o;
			if(e.getId().equals(id)) {
				return true;
			}
		}
		
		return false;
	}
	
	public int hashCode() {
		if(id == null)
			return super.hashCode();
		else
			return id;
	}
}
