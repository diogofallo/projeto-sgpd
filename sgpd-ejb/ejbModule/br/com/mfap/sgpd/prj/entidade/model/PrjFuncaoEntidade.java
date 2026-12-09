package br.com.mfap.sgpd.prj.entidade.model;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity @Table(name="prj_funcao_entidade")
public class PrjFuncaoEntidade implements Serializable {
	@Id @Column(name="id")
	private Integer id;
	
	@Column(name="descricao")
	private String descricao;
	
	@Column(name="coperada")
	private String coperada;
	
	public PrjFuncaoEntidade() { }
	
	public PrjFuncaoEntidade(Integer id) {
		this.id = id;
	}

	public Integer getId() { return id; }
	public void setId(Integer id) { this.id = id; }

	public String getDescricao() { return descricao; }
	public void setDescricao(String descricao) { this.descricao = descricao; }

	public String getCoperada() { return coperada; }
	public void setCoperada(String coperada) { this.coperada = coperada; }
	
	public boolean getBCoperada() { return coperada != null && coperada.equals("S"); }
	public void setBCoperada(boolean coperada) { this.coperada = (coperada ? "S" : "N"); }
}
