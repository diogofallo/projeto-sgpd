package br.com.mfap.sgpd.prj.entidade.model;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity @Table(name="prj_tipo_entidade")
public class PrjTipoEntidade implements Serializable {
	@Id @Column(name="id")
	private Integer id;
	
	@Column(name="descricao")
	private String descricao;
	
	public PrjTipoEntidade() { }
	
	public PrjTipoEntidade(Integer id) {
		this.id = id;
	}

	public Integer getId() { return id; }
	public void setId(Integer id) { this.id = id; }

	public String getDescricao() { return descricao; }
	public void setDescricao(String descricao) { this.descricao = descricao; }
	
	public boolean equals(Object o) {
		if(o instanceof PrjTipoEntidade) {
			PrjTipoEntidade t = (PrjTipoEntidade)o;
			if(t.getId().equals(id)) {
				return true;
			}
		}
		
		return false;
	}
}
