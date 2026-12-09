package br.com.mfap.sgpd.prj.desembolso.model;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

import br.com.mfap.sgpd.prj.cronogramafisico.model.PrjCronogramaFisico;
import br.com.mfap.sgpd.prj.recurso.model.PrjProjetoRecurso;

@Entity @Table(name="prj_projeto_desembolso_recurso") @SequenceGenerator(name="seq_id_prj_proj_desemb_rec", sequenceName="seq_id_prj_proj_desemb_rec")
public class PrjProjetoDesembolsoRecurso implements Serializable {
	@Id @Column(name="id") @GeneratedValue(generator="seq_id_prj_proj_desemb_rec")
	private Integer id;
	
	@ManyToOne @JoinColumn(name="id_cronograma_fisico")
	private PrjCronogramaFisico cronogramaFisico;
	
	@ManyToOne @JoinColumn(name="id_recurso")
	private PrjProjetoRecurso recurso;
	
	@Column(name="quantidade")
	private Double quantidade;
	
	public PrjProjetoDesembolsoRecurso() { }

	public PrjProjetoDesembolsoRecurso(PrjCronogramaFisico cronogramaFisico, PrjProjetoRecurso recurso, Double quantidade) {
		this.cronogramaFisico = cronogramaFisico;
		this.recurso = recurso;
		this.quantidade = quantidade;
	}

	public Integer getId() { return id; }
	public void setId(Integer id) { this.id = id; }

	public PrjCronogramaFisico getCronogramaFisico() { return cronogramaFisico; }
	public void setCronogramaFisico(PrjCronogramaFisico cronogramaFisico) { this.cronogramaFisico = cronogramaFisico; }

	public PrjProjetoRecurso getRecurso() { return recurso; }
	public void setRecurso(PrjProjetoRecurso recurso) { this.recurso = recurso; }

	public Double getQuantidade() { return quantidade; }
	public void setQuantidade(Double quantidade) { this.quantidade = quantidade; }
}
