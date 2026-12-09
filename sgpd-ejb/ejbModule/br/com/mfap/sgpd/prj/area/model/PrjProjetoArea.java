package br.com.mfap.sgpd.prj.area.model;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

import br.com.mfap.sgpd.prj.projeto.model.PrjProjeto;

@Entity @Table(name="prj_projeto_area") @SequenceGenerator(name="seq_id_prj_projeto_area", sequenceName="seq_id_prj_projeto_area")
public class PrjProjetoArea implements Serializable {
	@Id @Column(name="id") @GeneratedValue(generator="seq_id_prj_projeto_area")
	private Integer id;
	
	@ManyToOne @JoinColumn(name="id_projeto")
	private PrjProjeto projeto;
	
	@ManyToOne @JoinColumn(name="id_area")
	private PrjArea area;
	
	@Column(name="predominante")
	private String predominante;
	
	public PrjProjetoArea() { }
	
	public PrjProjetoArea(PrjProjeto projeto, PrjArea area, String predominante) {
		this.projeto = projeto;
		this.area = area;
		this.predominante = predominante;
	}
	
	public Integer getId() { return id; }
	public void setId(Integer id) { this.id = id; }
	
	public PrjProjeto getProjeto() { return projeto; }
	public void setProjeto(PrjProjeto projeto) { this.projeto = projeto; }

	public PrjArea getArea() { return area; }
	public void setArea(PrjArea area) { this.area = area; }
	
	public String getPredominante() { return predominante; }
	public void setPredominante(String predominante) { this.predominante = predominante; }
	
	public boolean isBPredominante() { return predominante != null && predominante.equals("S"); }
	public void setBPredominante(boolean predominante) { this.predominante = (predominante ? "S" : "N"); }
}
