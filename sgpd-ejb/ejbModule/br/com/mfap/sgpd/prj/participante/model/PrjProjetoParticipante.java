package br.com.mfap.sgpd.prj.participante.model;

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

import br.com.mfap.sgpd.acompanhamento.lancamentoeconomico.model.LancamentoRecursoHumano;
import br.com.mfap.sgpd.lancamento.recursohumano.model.DistribuicaoRecursoHumano;
import br.com.mfap.sgpd.prj.desembolso.model.PrjProjetoDesembolsoParticipante;
import br.com.mfap.sgpd.prj.entidade.model.PrjEntidade;
import br.com.mfap.sgpd.prj.pessoa.model.PrjPessoa;
import br.com.mfap.sgpd.prj.projeto.model.PrjProjeto;
import br.com.mfap.sgpd.prj.rubricaaneel.model.PrjRubricaMenor;

@Entity @Table(name="prj_projeto_participante") @SequenceGenerator(name="seq_id_prj_proj_participante", sequenceName="seq_id_prj_proj_participante")
public class PrjProjetoParticipante implements Serializable {
	@Id @Column(name="id") @GeneratedValue(generator="seq_id_prj_proj_participante")
	private Integer id;
	
	@ManyToOne @JoinColumn(name="id_projeto")
	private PrjProjeto projeto;
	
	@ManyToOne @JoinColumn(name="id_funcao_participante")
	private PrjFuncaoParticipante funcaParticipante;
	
	@ManyToOne @JoinColumn(name="id_pessoa")
	private PrjPessoa pessoa;
	
	@Column(name="custo_hora")
	private Double custoHora;
	
	@ManyToOne @JoinColumn(name="id_entidade_custeadora")
	private PrjEntidade entidadeCusteadora;
	
	@ManyToOne @JoinColumn(name="id_categoria_participante")
	private PrjCategoriaParticipante categoriaParticipante;
	
	@Column(name="fone")
	private String fone;
	
	@Column(name="fax")
	private String fax;
	
	@Column(name="email")
	private String email;
	
	@Column(name="flag")
	private String flag;
	
	@ManyToOne @JoinColumn(name="id_entidade_empregadora")
	private PrjEntidade entidadeEmpregadora;
	
	@ManyToOne @JoinColumn(name="id_rubrica_menor")
	private PrjRubricaMenor rubricaMenor;
	
	@OneToMany(mappedBy="projetoParticipante", cascade={CascadeType.ALL}, fetch=FetchType.LAZY)
	private List<PrjParticipanteEtapa> participanteEtapaList;
	
	@OneToMany(mappedBy="participante", fetch=FetchType.LAZY)
	private List<PrjProjetoDesembolsoParticipante> desembolsoParticipanteList;
	
	@OneToMany(mappedBy="participante", fetch=FetchType.LAZY)
	private List<DistribuicaoRecursoHumano> distribuicaoRecursoHumanoList;
	
	@OneToMany(mappedBy="recursoHumano", fetch=FetchType.LAZY)
	private List<LancamentoRecursoHumano> lancamentoRecursoHumanoList;
	
	public PrjProjetoParticipante() { 
		flag = "PRJ";
	}

	public Integer getId() { return id; }
	public void setId(Integer id) { this.id = id; }

	public PrjProjeto getProjeto() { return projeto; }
	public void setProjeto(PrjProjeto projeto) { this.projeto = projeto; }

	public PrjFuncaoParticipante getFuncaParticipante() { return funcaParticipante; }
	public void setFuncaParticipante(PrjFuncaoParticipante funcaParticipante) { this.funcaParticipante = funcaParticipante; }

	public PrjPessoa getPessoa() { return pessoa; }
	public void setPessoa(PrjPessoa pessoa) { this.pessoa = pessoa; }

	public Double getCustoHora() { return custoHora; }
	public void setCustoHora(Double custoHora) { this.custoHora = custoHora; }

	public PrjEntidade getEntidadeCusteadora() { return entidadeCusteadora; }
	public void setEntidadeCusteadora(PrjEntidade entidadeCusteadora) { this.entidadeCusteadora = entidadeCusteadora; }

	public PrjCategoriaParticipante getCategoriaParticipante() { return categoriaParticipante; }
	public void setCategoriaParticipante(PrjCategoriaParticipante categoriaParticipante) { this.categoriaParticipante = categoriaParticipante; }

	public String getFone() { return fone; }
	public void setFone(String fone) { this.fone = fone; }

	public String getFax() { return fax; }
	public void setFax(String fax) { this.fax = fax; }

	public String getEmail() { return email; }
	public void setEmail(String email) { this.email = email; }
	
	public String getFlag() { return flag; }
	public void setFlag(String flag) { this.flag = flag; }

	public PrjEntidade getEntidadeEmpregadora() { return entidadeEmpregadora; }
	public void setEntidadeEmpregadora(PrjEntidade entidadeEmpregadora) { this.entidadeEmpregadora = entidadeEmpregadora; }

	public PrjRubricaMenor getRubricaMenor() { return rubricaMenor; }
	public void setRubricaMenor(PrjRubricaMenor rubricaMenor) { this.rubricaMenor = rubricaMenor; }

	public List<PrjParticipanteEtapa> getParticipanteEtapaList() { return participanteEtapaList; }
	public void setParticipanteEtapaList(List<PrjParticipanteEtapa> participanteEtapaList) { this.participanteEtapaList = participanteEtapaList; }

	public List<PrjProjetoDesembolsoParticipante> getDesembolsoParticipanteList() { return desembolsoParticipanteList; }
	public void setDesembolsoParticipanteList(List<PrjProjetoDesembolsoParticipante> desembolsoParticipanteList) { this.desembolsoParticipanteList = desembolsoParticipanteList; }
	
	public List<DistribuicaoRecursoHumano> getDistribuicaoRecursoHumanoList() { return distribuicaoRecursoHumanoList; }
	public void setDistribuicaoRecursoHumanoList(List<DistribuicaoRecursoHumano> distribuicaoRecursoHumanoList) { this.distribuicaoRecursoHumanoList = distribuicaoRecursoHumanoList; }
	
	public List<LancamentoRecursoHumano> getLancamentoRecursoHumanoList() { return lancamentoRecursoHumanoList; }
	public void setLancamentoRecursoHumanoList(List<LancamentoRecursoHumano> lancamentoRecursoHumanoList) { this.lancamentoRecursoHumanoList = lancamentoRecursoHumanoList; }

	public Double getCustoTotal() {
		if(this.getDesembolsoParticipanteList() == null) {
			return null;
		} else {
			double d = 0;
			
			for(PrjProjetoDesembolsoParticipante dp : this.getDesembolsoParticipanteList()) {
				d += dp.getQuantidade();
			}
			
			return d * custoHora;
		}
	}
	
	public boolean equals(Object o) {
		if(o instanceof PrjProjetoParticipante) {
			PrjProjetoParticipante p = (PrjProjetoParticipante) o;
			if(p.getId().equals(id)) {
				return true;
			}
		}
		
		return false;
	}
}
