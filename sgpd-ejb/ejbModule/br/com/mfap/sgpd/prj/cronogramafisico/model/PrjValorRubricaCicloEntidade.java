package br.com.mfap.sgpd.prj.cronogramafisico.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

import br.com.mfap.sgpd.prj.entidade.model.PrjProjetoEntidade;
import br.com.mfap.sgpd.prj.rubricaaneel.model.PrjRubricaAneel;

@Entity @Table(name="prj_vlr_rubrica_ciclo_entidade") @SequenceGenerator(name="seq_id_prj_vlr_rub_ciclo_ent", sequenceName="seq_id_prj_vlr_rub_ciclo_ent") 
public class PrjValorRubricaCicloEntidade {
	@Id @Column(name="id") @GeneratedValue(generator="seq_id_prj_vlr_rub_ciclo_ent")
	private Integer id;
	
	@ManyToOne @JoinColumn(name="id_projeto_entidade")
	private PrjProjetoEntidade projetoEntidade;
	
	@ManyToOne @JoinColumn(name="id_rubrica_aneel")
	private PrjRubricaAneel rubricaAneel;
	
	@ManyToOne @JoinColumn(name="id_ciclo_projeto")
	private PrjCicloProjeto cicloProjeto;
	
	@Column(name="total")
	private Double total;
	
	public PrjValorRubricaCicloEntidade() { }

	public Integer getId() { return id; }
	public void setId(Integer id) { this.id = id; }

	public PrjProjetoEntidade getProjetoEntidade() { return projetoEntidade; }
	public void setProjetoEntidade(PrjProjetoEntidade projetoEntidade) { this.projetoEntidade = projetoEntidade; }

	public PrjRubricaAneel getRubricaAneel() { return rubricaAneel; }
	public void setRubricaAneel(PrjRubricaAneel rubricaAneel) { this.rubricaAneel = rubricaAneel; }

	public PrjCicloProjeto getCicloProjeto() { return cicloProjeto; }
	public void setCicloProjeto(PrjCicloProjeto cicloProjeto) { this.cicloProjeto = cicloProjeto; }

	public Double getTotal() { return total; }
	public void setTotal(Double total) { this.total = total; }
}
