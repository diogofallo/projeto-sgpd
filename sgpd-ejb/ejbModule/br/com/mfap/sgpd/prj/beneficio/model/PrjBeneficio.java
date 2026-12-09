package br.com.mfap.sgpd.prj.beneficio.model;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

@Entity @Table(name="PRJ_BENEFICIO")
public class PrjBeneficio implements Serializable {
	@Id @Column(name="id")
	private Integer id;
	
	@ManyToOne @JoinColumn(name="ID_TIPO_BENEFICIO")
	private PrjTipoBeneficio tipoBeneficio;

	@Column(name="descricao")
	private String descricao;
	
	@Column(name="complementar")
	private String complementar;

	public PrjBeneficio() { }
	
	public PrjBeneficio(Integer id) { 
		this.id = id; 
	}
	
	public Integer getId() { return id; }
	public void setId(Integer id) { this.id = id; }

	public PrjTipoBeneficio getTipoBeneficio() { return tipoBeneficio; }
	public void setTipoBeneficio(PrjTipoBeneficio tipoBeneficio) { this.tipoBeneficio = tipoBeneficio; }

	public String getDescricao() { return descricao; }
	public void setDescricao(String descricao) { this.descricao = descricao; }

	public String getComplementar() { return complementar; }
	public void setComplementar(String complementar) { 	this.complementar = complementar; }
}
