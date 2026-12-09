package br.com.mfap.sgpd.prj.risco.model;

import java.io.Serializable;

import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.Lob;
import javax.persistence.OneToOne;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

import br.com.mfap.sgpd.prj.projeto.model.PrjProjeto;

@Entity @Table(name="prj_risco") @SequenceGenerator(name="seq_id_prj_risco", sequenceName="seq_id_prj_risco")
public class PrjRisco implements Serializable {
	@Id @Column(name="id") @GeneratedValue(generator="seq_id_prj_risco")
	private Integer id;
	
	@Lob @Basic(optional=true, fetch=FetchType.LAZY) @Column(name="fatores")
	private String fatores;
	
	@OneToOne @JoinColumn(name="id_projeto")
	private PrjProjeto projeto;
	
	public PrjRisco() { }
	
	public PrjRisco(PrjProjeto projeto, String fatores) {
		this.projeto = projeto;
		this.fatores = fatores;
	}

	public Integer getId() { return id; }
	public void setId(Integer id) { this.id = id; }

	public String getFatores() { return fatores; }
	public void setFatores(String fatores) { this.fatores = fatores; }

	public PrjProjeto getProjeto() { return projeto; }
	public void setProjeto(PrjProjeto projeto) { this.projeto = projeto; }
}
