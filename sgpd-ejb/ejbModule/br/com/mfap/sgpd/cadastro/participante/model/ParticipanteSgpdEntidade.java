package br.com.mfap.sgpd.cadastro.participante.model;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

import br.com.mfap.sgpd.prj.entidade.model.PrjEntidade;

@Entity @Table(name="part_sgpd_entidade") @SequenceGenerator(name="seq_id_part_sgpd_entidade", sequenceName="seq_id_part_sgpd_entidade")
public class ParticipanteSgpdEntidade implements Serializable {
	@Id @Column(name="id") @GeneratedValue(generator="seq_id_part_sgpd_entidade")
	private Integer id;
	
	@ManyToOne @JoinColumn(name="id_participante_sgpd")
	private ParticipanteSgpd participanteSgpd;
	
	@ManyToOne @JoinColumn(name="id_entidade")
	private PrjEntidade prjEntidade;
	
	@Column(name="ativo")
	private String ativo;
	
	public ParticipanteSgpdEntidade() { }

	public Integer getId() { return id; }
	public void setId(Integer id) { this.id = id; }

	public ParticipanteSgpd getParticipanteSgpd() { return participanteSgpd; }
	public void setParticipanteSgpd(ParticipanteSgpd participanteSgpd) { this.participanteSgpd = participanteSgpd; }

	public PrjEntidade getPrjEntidade() { return prjEntidade; }
	public void setPrjEntidade(PrjEntidade prjEntidade) { this.prjEntidade = prjEntidade; }

	public String getAtivo() { return ativo; }
	public void setAtivo(String ativo) { this.ativo = ativo; }
	
	public boolean getBAtivo() { return ativo != null && ativo.equals("S"); }
	public void setBAtivo(boolean ativo) { this.ativo = ativo ? "S" : "N"; }
	
	public Integer getHashCode() {
		return this.hashCode();
	}
}
