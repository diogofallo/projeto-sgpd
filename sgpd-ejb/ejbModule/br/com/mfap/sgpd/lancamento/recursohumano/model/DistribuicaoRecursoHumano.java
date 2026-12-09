package br.com.mfap.sgpd.lancamento.recursohumano.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

import br.com.mfap.sgpd.cadastro.classecontabil.model.ClasseContabil;
import br.com.mfap.sgpd.prj.cronogramafisico.model.PrjCicloProjeto;
import br.com.mfap.sgpd.prj.entidade.model.PrjProjetoEntidade;
import br.com.mfap.sgpd.prj.participante.model.PrjProjetoParticipante;

@Entity @Table(name="distribuicao_recurso_humano") @SequenceGenerator(name="seq_id_dist_recurso_humano", sequenceName="seq_id_dist_recurso_humano")
public class DistribuicaoRecursoHumano {
	@Id @Column(name="id") @GeneratedValue(generator="seq_id_dist_recurso_humano")
	private Integer id;
	
	@ManyToOne @JoinColumn(name="id_projeto_entidade")
	private PrjProjetoEntidade projetoEntidade;
	
	@ManyToOne @JoinColumn(name="id_participante")
	private PrjProjetoParticipante participante;
	
	@ManyToOne @JoinColumn(name="id_ciclo_projeto")
	private PrjCicloProjeto prjCicloProjeto;
	
	@ManyToOne @JoinColumn(name="id_classe_contabil")
	private ClasseContabil classeContabil;

	@Column(name="custeadora")
	private String custeadora;
	
	@Column(name="valor")
	private Double valor;
	
	public DistribuicaoRecursoHumano() { }

	public Integer getId() { return id; }
	public void setId(Integer id) { this.id = id; }

	public PrjProjetoEntidade getProjetoEntidade() { return projetoEntidade; }
	public void setProjetoEntidade(PrjProjetoEntidade projetoEntidade) { this.projetoEntidade = projetoEntidade; }

	public PrjProjetoParticipante getParticipante() { return participante; }
	public void setParticipante(PrjProjetoParticipante participante) { this.participante = participante; }

	public PrjCicloProjeto getPrjCicloProjeto() { return prjCicloProjeto; }
	public void setPrjCicloProjeto(PrjCicloProjeto prjCicloProjeto) { this.prjCicloProjeto = prjCicloProjeto; }
	
	public String getCusteadora() { return custeadora; }
	public void setCusteadora(String custeadora) { this.custeadora = custeadora; }

	public ClasseContabil getClasseContabil() { return classeContabil; }
	public void setClasseContabil(ClasseContabil classeContabil) { this.classeContabil = classeContabil; }

	public Double getValor() { return valor; }
	public void setValor(Double valor) { this.valor = valor; }
	
	public boolean isBCusteadora() { return custeadora != null && custeadora.equals("S"); }
	public void setBCusteadora(boolean custeadora) { this.custeadora = (custeadora ? "S" : "N"); }
}
