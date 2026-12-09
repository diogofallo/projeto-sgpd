package br.com.mfap.sgpd.lancamento.recursofisico.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

import br.com.mfap.sgpd.prj.cronogramafisico.model.PrjCicloProjeto;
import br.com.mfap.sgpd.prj.entidade.model.PrjProjetoEntidade;
import br.com.mfap.sgpd.prj.recurso.model.PrjProjetoRecurso;

@Entity @Table(name="dist_recurso_fisico_custeador") @SequenceGenerator(name="seq_id_dist_rec_fis_custeador", sequenceName="seq_id_dist_rec_fis_custeador")
public class DistribuicaoRecursoFisicoCusteadora {
	@Id @Column(name="id") @GeneratedValue(generator="seq_id_dist_rec_fis_custeador")
	private Integer id;
	
	@ManyToOne @JoinColumn(name="id_projeto_recurso")
	private PrjProjetoRecurso projetoRecurso;
	
	@ManyToOne @JoinColumn(name="id_projeto_entidade")
	private PrjProjetoEntidade projetoEntidade;
	
	@ManyToOne @JoinColumn(name="id_prj_ciclo_projeto")
	private PrjCicloProjeto prjCicloProjeto;
	
	@Column(name="custeadora")
	private String custeadora;
	
	@Column(name="valor")
	private Double valor;
	
	public DistribuicaoRecursoFisicoCusteadora() { }

	public Integer getId() { return id; }
	public void setId(Integer id) { this.id = id; }

	public PrjProjetoRecurso getProjetoRecurso() { return projetoRecurso; }
	public void setProjetoRecurso(PrjProjetoRecurso projetoRecurso) { this.projetoRecurso = projetoRecurso; }

	public PrjProjetoEntidade getProjetoEntidade() { return projetoEntidade; }
	public void setProjetoEntidade(PrjProjetoEntidade projetoEntidade) { this.projetoEntidade = projetoEntidade; }

	public PrjCicloProjeto getPrjCicloProjeto() { return prjCicloProjeto; }
	public void setPrjCicloProjeto(PrjCicloProjeto prjCicloProjeto) { this.prjCicloProjeto = prjCicloProjeto; }

	public String getCusteadora() { return custeadora; }
	public void setCusteadora(String custeadora) { this.custeadora = custeadora; }
	
	public boolean isBCusteadora() { return custeadora != null && custeadora.equals("S"); }
	public void setBCusteadora(boolean custeadora) { this.custeadora = custeadora ? "S" : "N"; }

	public Double getValor() { return valor; }
	public void setValor(Double valor) { this.valor = valor; }
}
