package br.com.mfap.sgpd.cadastro.classecontabil.model;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

@Entity @Table(name="aplicacao") @SequenceGenerator(name="seq_id_aplicacao", sequenceName="seq_id_aplicacao")
public class Aplicacao implements Serializable {
	@Id @Column(name="id") @GeneratedValue(generator="seq_id_aplicacao")
	private Integer id;
	
	@Column(name="descricao")
	private String descricao;
	
	public Aplicacao() { }

	public Integer getId() { return id; }
	public void setId(Integer id) { this.id = id; }

	public String getDescricao() { return descricao; }
	public void setDescricao(String descricao) { this.descricao = descricao; }
	
	public boolean equals(Object o) {
		if(o instanceof Aplicacao) {
			Aplicacao a = (Aplicacao) o;
			if(a.getId().equals(id)) {
				return true;
			}
		}
		
		return false;
	}
}
