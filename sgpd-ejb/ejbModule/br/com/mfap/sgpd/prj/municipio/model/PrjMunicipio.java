package br.com.mfap.sgpd.prj.municipio.model;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

@Entity @Table(name="prj_municipio")
public class PrjMunicipio implements Serializable {
	@Id @Column(name="id")	
	private Integer id;
	
	@Column(name="nome")
	private String nome;
	
	@ManyToOne @JoinColumn(name="sigla_uf")
	private PrjUf uf;
	
	public PrjMunicipio() { }
	
	public PrjMunicipio(Integer id) {
		this.id = id;
	}

	public Integer getId() { return id; }
	public void setId(Integer id) { this.id = id; }

	public String getNome() { return nome; }
	public void setNome(String nome) { this.nome = nome; }

	public PrjUf getUf() { return uf; }
	public void setUf(PrjUf uf) { this.uf = uf; }
}
