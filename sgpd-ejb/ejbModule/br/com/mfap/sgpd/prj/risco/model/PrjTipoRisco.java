package br.com.mfap.sgpd.prj.risco.model;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity @Table(name="prj_tipo_risco")
public class PrjTipoRisco implements Serializable {
	@Id @Column(name="id")
	private Integer id;
	
	@Column(name="descricao")
	private String descricao;
	
	public PrjTipoRisco() { }
	
	public PrjTipoRisco(Integer id) {
		this.id = id;
	}

	public Integer getId() { return id; }
	public void setId(Integer id) { this.id = id; }

	public String getDescricao() { return descricao; }
	public void setDescricao(String descricao) { this.descricao = descricao; }
}
