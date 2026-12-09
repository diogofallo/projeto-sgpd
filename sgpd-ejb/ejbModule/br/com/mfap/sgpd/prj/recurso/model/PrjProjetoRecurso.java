package br.com.mfap.sgpd.prj.recurso.model;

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

import br.com.mfap.sgpd.lancamento.recursofisico.model.DistribuicaoRecursoFisico;
import br.com.mfap.sgpd.lancamento.recursofisico.model.DistribuicaoRecursoFisicoCusteadora;
import br.com.mfap.sgpd.prj.desembolso.model.PrjProjetoDesembolsoRecurso;
import br.com.mfap.sgpd.prj.projeto.model.PrjProjeto;
import br.com.mfap.sgpd.prj.rubricaaneel.model.PrjRubricaMenor;
import br.com.mfap.sgpd.cadastro.centrocusto.model.TipoCentroCusto;
import br.com.mfap.sgpd.util.StringManager;

@Entity @Table(name="prj_projeto_recurso") @SequenceGenerator(name="seq_id_prj_projeto_recurso", sequenceName="seq_id_prj_projeto_recurso")
public class PrjProjetoRecurso implements Serializable {
	@Id @Column(name="id") @GeneratedValue(generator="seq_id_prj_projeto_recurso")
	private Integer id;
	
	@ManyToOne @JoinColumn(name="id_projeto")
	private PrjProjeto projeto;

	@Column(name="origem_recurso")
	private String origemRecurso;
	
	@Column(name="quantidade")
	private Integer quantidade;
	
	@Column(name="custo_total")
	private Double custoTotal;
	
	@ManyToOne @JoinColumn(name="id_rubrica_menor")
	private PrjRubricaMenor rubricaMenor;
	
	@Column(name="descricao")
	private String descricao;
	
	@Column(name="justificativa")
	private String justificativa;
	
	@Column(name="saldo")
	private Integer saldo;

	@ManyToOne @JoinColumn(name="id_tipo_centro_custo")
	private TipoCentroCusto tipocentrocusto;
	
	@OneToMany(mappedBy="projetoRecurso", cascade={CascadeType.ALL}, fetch=FetchType.LAZY)
	private List<PrjRecursoEtapa> recursoEtapaList;
	
	@OneToMany(mappedBy="recurso", fetch=FetchType.LAZY)
	private List<PrjProjetoDesembolsoRecurso> desembolsoRecursoList;
	
	@OneToMany(mappedBy="recurso", fetch=FetchType.LAZY)
	private List<DistribuicaoRecursoFisico> distribuicaoRecursoFisicoList;
	
	@OneToMany(mappedBy="projetoRecurso", fetch=FetchType.LAZY)
	private List<DistribuicaoRecursoFisicoCusteadora> distribuicaoRecursoFisicoCusteadoraList;
	
	public PrjProjetoRecurso() { }

	public Integer getId() { return id; }
	public void setId(Integer id) { this.id = id; }

	public PrjProjeto getProjeto() { return projeto; }
	public void setProjeto(PrjProjeto projeto) { this.projeto = projeto; }

	public String getOrigemRecurso() { return origemRecurso; }
	public void setOrigemRecurso(String origemRecurso) { this.origemRecurso = origemRecurso; }

	public Integer getQuantidade() { return quantidade; }
	public void setQuantidade(Integer quantidade) { this.quantidade = quantidade; }

	public Double getCustoTotal() { return custoTotal; }
	public void setCustoTotal(Double custoTotal) { this.custoTotal = custoTotal; }

	public PrjRubricaMenor getRubricaMenor() { return rubricaMenor; }
	public void setRubricaMenor(PrjRubricaMenor rubricaMenor) { this.rubricaMenor = rubricaMenor; }

	public String getDescricao() { return descricao; }
	public void setDescricao(String descricao) { this.descricao = descricao; }

	public String getDescricaoLimite200() {
		if (descricao == null)
			return(null);
		else if (descricao.length()>200)
			return StringManager.Left(descricao,200) + "...";
		else
			return StringManager.Left(descricao,200);  
	}
	public void setDescricaoLimite200(String descricao) { }

	public String getJustificativa() { return justificativa; }
	public void setJustificativa(String justificativa) { this.justificativa = justificativa; }

	public Integer getSaldo() { return saldo; }
	public void setSaldo(Integer saldo) { this.saldo = saldo; }

	public TipoCentroCusto getTipoCentroCusto() { return tipocentrocusto; }
	public void setTipoCentroCusto(TipoCentroCusto tipocentrocusto) { this.tipocentrocusto = tipocentrocusto; }

	public List<PrjRecursoEtapa> getRecursoEtapaList() { return recursoEtapaList; }
	public void setRecursoEtapaList(List<PrjRecursoEtapa> recursoEtapaList) { this.recursoEtapaList = recursoEtapaList; }

	public List<PrjProjetoDesembolsoRecurso> getDesembolsoRecursoList() { return desembolsoRecursoList; }
	public void setDesembolsoRecursoList(List<PrjProjetoDesembolsoRecurso> desembolsoRecursoList) { this.desembolsoRecursoList = desembolsoRecursoList; }
	
	public List<DistribuicaoRecursoFisico> getDistribuicaoRecursoFisicoList() { return distribuicaoRecursoFisicoList; }
	public void setDistribuicaoRecursoFisicoList(List<DistribuicaoRecursoFisico> distribuicaoRecursoFisicoList) { this.distribuicaoRecursoFisicoList = distribuicaoRecursoFisicoList; }
	
	public List<DistribuicaoRecursoFisicoCusteadora> getDistribuicaoRecursoFisicoCusteadoraList() { return distribuicaoRecursoFisicoCusteadoraList; }
	public void setDistribuicaoRecursoFisicoCusteadoraList(List<DistribuicaoRecursoFisicoCusteadora> distribuicaoRecursoFisicoCusteadoraList) { this.distribuicaoRecursoFisicoCusteadoraList = distribuicaoRecursoFisicoCusteadoraList; }

	public boolean equals(Object o) {
		if(o instanceof PrjProjetoRecurso) {
			PrjProjetoRecurso pr = (PrjProjetoRecurso)o;
			if(pr.getId().equals(id)) {
				return true;
			}
		}
		
		return false;
	}
}
