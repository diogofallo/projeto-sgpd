package br.com.mfap.sgpd.cadastro.ciclo.model;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

@Entity @Table(name="ciclo_submissao") @SequenceGenerator(name="seq_id_ciclo_submissao", sequenceName="seq_id_ciclo_submissao")
public class CicloSubmissao implements Serializable {
	@Id @Column(name="id") @GeneratedValue(generator="seq_id_ciclo_submissao")
	private Integer id;
	
	@OneToOne @JoinColumn(name="id_ciclo")
	private Ciclo ciclo;
	
	@Column(name="proposta_recebida_interna")
	private Integer propostaRecebidaInterna;
	
	@Column(name="proposta_recebida_externa")
	private Integer propostaRecebidaExterna;
	
	@Column(name="proposta_aprovada_interna")
	private Integer propostaAprovadaInterna;
	
	@Column(name="proposta_aprovada_externa")
	private Integer propostaAprovadaExterna;
	
	@Column(name="submissao1_enviados_novos")
	private Integer submissao1EnviadosNovos;
	
	@Column(name="submissao1_enviados_anda")
	private Integer submissao1EnviadosAnda;
	
	@Column(name="submissao1_aprovados_novos")
	private Integer submissao1AprovadosNovos;
	
	@Column(name="submissao1_aprovados_anda")
	private Integer submissao1AprovadosAnda;
	
	@Column(name="submissao1_reprovados_novos")
	private Integer submissao1ReprovadosNovos;
	
	@Column(name="submissao1_reprovados_anda")
	private Integer submissao1ReprovadosAnda;
	
	@Column(name="submissao1_revisao_novos")
	private Integer submissao1RevisaoNovos;
	
	@Column(name="submissao1_revisao_anda")
	private Integer submissao1RevisaoAnda;
	
	@Column(name="submissao2_enviados_novos")
	private Integer submissao2EnviadosNovos;
	
	@Column(name="submissao2_enviados_anda")
	private Integer submissao2EnviadosAnda;
	
	@Column(name="submissao2_aprovados_novos")
	private Integer submissao2AprovadosNovos;
	
	@Column(name="submissao2_aprovados_anda")
	private Integer submissao2AprovadosAnda;
	
	@Column(name="submissao2_reprovados_novos")
	private Integer submissao2ReprovadosNovos;
	
	@Column(name="submissao2_reprovados_anda")
	private Integer submissao2ReprovadosAnda;
	
	@Column(name="execucao_projetos_novos")
	private Integer execucaoProjetosNovos;
	
	@Column(name="execucao_projetos_anda")
	private Integer execucaoProjetosAnda;
	
	public CicloSubmissao() { }

	public Integer getId() { return id; }
	public void setId(Integer id) { this.id = id; }

	public Ciclo getCiclo() { return ciclo; }
	public void setCiclo(Ciclo ciclo) { this.ciclo = ciclo; }

	public Integer getPropostaRecebidaInterna() { return propostaRecebidaInterna; }
	public void setPropostaRecebidaInterna(Integer propostaRecebidaInterna) { this.propostaRecebidaInterna = propostaRecebidaInterna; }

	public Integer getPropostaRecebidaExterna() { return propostaRecebidaExterna; }
	public void setPropostaRecebidaExterna(Integer propostaRecebidaExterna) { this.propostaRecebidaExterna = propostaRecebidaExterna; }

	public Integer getPropostaAprovadaInterna() { return propostaAprovadaInterna; }
	public void setPropostaAprovadaInterna(Integer propostaAprovadaInterna) { this.propostaAprovadaInterna = propostaAprovadaInterna; }

	public Integer getPropostaAprovadaExterna() { return propostaAprovadaExterna; }
	public void setPropostaAprovadaExterna(Integer propostaAprovadaExterna) { this.propostaAprovadaExterna = propostaAprovadaExterna; }

	public Integer getSubmissao1EnviadosNovos() { return submissao1EnviadosNovos; }
	public void setSubmissao1EnviadosNovos(Integer submissao1EnviadosNovos) { this.submissao1EnviadosNovos = submissao1EnviadosNovos; }

	public Integer getSubmissao1EnviadosAnda() { return submissao1EnviadosAnda; }
	public void setSubmissao1EnviadosAnda(Integer submissao1EnviadosAnda) { this.submissao1EnviadosAnda = submissao1EnviadosAnda; }

	public Integer getSubmissao1AprovadosNovos() { return submissao1AprovadosNovos; }
	public void setSubmissao1AprovadosNovos(Integer submissao1AprovadosNovos) { this.submissao1AprovadosNovos = submissao1AprovadosNovos; }

	public Integer getSubmissao1AprovadosAnda() { return submissao1AprovadosAnda; }
	public void setSubmissao1AprovadosAnda(Integer submissao1AprovadosAnda) { this.submissao1AprovadosAnda = submissao1AprovadosAnda; }

	public Integer getSubmissao1ReprovadosNovos() { return submissao1ReprovadosNovos; }
	public void setSubmissao1ReprovadosNovos(Integer submissao1ReprovadosNovos) { this.submissao1ReprovadosNovos = submissao1ReprovadosNovos; }
	
	public Integer getSubmissao1ReprovadosAnda() { return submissao1ReprovadosAnda; }
	public void setSubmissao1ReprovadosAnda(Integer submissao1ReprovadosAnda) { this.submissao1ReprovadosAnda = submissao1ReprovadosAnda; }

	public Integer getSubmissao1RevisaoNovos() { return submissao1RevisaoNovos; }
	public void setSubmissao1RevisaoNovos(Integer submissao1RevisaoNovos) { this.submissao1RevisaoNovos = submissao1RevisaoNovos; }

	public Integer getSubmissao1RevisaoAnda() { return submissao1RevisaoAnda; }
	public void setSubmissao1RevisaoAnda(Integer submissao1RevisaoAnda) { this.submissao1RevisaoAnda = submissao1RevisaoAnda; }

	public Integer getSubmissao2EnviadosNovos() { return submissao2EnviadosNovos; }
	public void setSubmissao2EnviadosNovos(Integer submissao2EnviadosNovos) { this.submissao2EnviadosNovos = submissao2EnviadosNovos; }

	public Integer getSubmissao2EnviadosAnda() { return submissao2EnviadosAnda; }
	public void setSubmissao2EnviadosAnda(Integer submissao2EnviadosAnda) { this.submissao2EnviadosAnda = submissao2EnviadosAnda; }

	public Integer getSubmissao2AprovadosNovos() { return submissao2AprovadosNovos; }
	public void setSubmissao2AprovadosNovos(Integer submissao2AprovadosNovos) { this.submissao2AprovadosNovos = submissao2AprovadosNovos; }

	public Integer getSubmissao2AprovadosAnda() { return submissao2AprovadosAnda; }
	public void setSubmissao2AprovadosAnda(Integer submissao2AprovadosAnda) { this.submissao2AprovadosAnda = submissao2AprovadosAnda; }

	public Integer getSubmissao2ReprovadosNovos() { return submissao2ReprovadosNovos; }
	public void setSubmissao2ReprovadosNovos(Integer submissao2ReprovadosNovos) { this.submissao2ReprovadosNovos = submissao2ReprovadosNovos; }

	public Integer getSubmissao2ReprovadosAnda() { return submissao2ReprovadosAnda; }
	public void setSubmissao2ReprovadosAnda(Integer submissao2ReprovadosAnda) { this.submissao2ReprovadosAnda = submissao2ReprovadosAnda; }

	public Integer getExecucaoProjetosNovos() { return execucaoProjetosNovos; }
	public void setExecucaoProjetosNovos(Integer execucaoProjetosNovos) { this.execucaoProjetosNovos = execucaoProjetosNovos; }

	public Integer getExecucaoProjetosAnda() { return execucaoProjetosAnda; }
	public void setExecucaoProjetosAnda(Integer execucaoProjetosAnda) { this.execucaoProjetosAnda = execucaoProjetosAnda; }   
}