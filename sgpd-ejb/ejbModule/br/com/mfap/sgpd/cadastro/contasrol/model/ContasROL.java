package br.com.mfap.sgpd.cadastro.contasrol.model;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;


@Entity
public class ContasROL implements Serializable {
	@Id @Column(name="id")
	private Integer id;
		
	public ContasROL() { }

	public Integer getId() { return id; }
	public void setId(Integer id) { this.id = id; }

}
