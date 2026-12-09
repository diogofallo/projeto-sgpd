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
import br.com.mfap.sgpd.prj.participante.model.PrjProjetoParticipante;

@Entity @Table(name="prj_projeto_desemb_particip") @SequenceGenerator(name="seq_id_prj_proj_desemb_parti", sequenceName="seq_id_prj_proj_desemb_parti")
public class PrjProjetoDesembolsoParticipante implements Serializable {
	@Id @Column(name="id") @GeneratedValue(generator="seq_id_prj_proj_desemb_parti")
	private Integer id;
	
	@ManyToOne @JoinColumn(name="id_cronograma_fisico")
	private PrjCronogramaFisico cronogramaFisico;
	
	@ManyToOne @JoinColumn(name="id_participante")
	private PrjProjetoParticipante participante;
	
	@Column(name="quantidade")
	private Double quantidade;
	
	public PrjProjetoDesembolsoParticipante() { }

	public PrjProjetoDesembolsoParticipante(PrjCronogramaFisico cronogramaFisico, PrjProjetoParticipante participante, Double quantidade) {
		this.cronogramaFisico = cronogramaFisico;
		this.participante = participante;
		this.quantidade = quantidade;
	}

	public Integer getId() { return id; }
	public void setId(Integer id) { this.id = id; }

	public PrjCronogramaFisico getCronogramaFisico() { return cronogramaFisico; }
	public void setCronogramaFisico(PrjCronogramaFisico cronogramaFisico) { this.cronogramaFisico = cronogramaFisico; }

	public PrjProjetoParticipante getParticipante() { return participante; }
	public void setParticipante(PrjProjetoParticipante participante) { this.participante = participante; }

	public Double getQuantidade() { return quantidade; }
	public void setQuantidade(Double quantidade) { this.quantidade = quantidade; }
}
