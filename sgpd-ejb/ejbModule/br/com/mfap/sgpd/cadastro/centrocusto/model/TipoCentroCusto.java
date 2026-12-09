package br.com.mfap.sgpd.cadastro.centrocusto.model;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

@Entity @Table(name="tipo_centro_custo") @SequenceGenerator(name="seq_id_tipo_centro_custo", sequenceName="seq_id_tipo_centro_custo")
public class TipoCentroCusto implements Serializable {
	@Id @Column(name="id") @GeneratedValue(generator="seq_id_tipo_centro_custo")
	private Integer id;
	
	@Column(name="descricao")
	private String descricao;
	
	public TipoCentroCusto() { }

	public Integer getId() { return id; }
	public void setId(Integer id) { this.id = id; }

	public String getDescricao() { return descricao; }
	public void setDescricao(String descricao) { this.descricao = descricao; }
	
	public boolean equals(Object o) {
		if(o instanceof TipoCentroCusto) {
			TipoCentroCusto tcc = (TipoCentroCusto) o;
			if(tcc.getId().equals(id)) {
				return true;
			}
		}
		
		return false;
	}
}
