package br.com.mfap.sgpd.cadastro.ciclo.model;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

@Entity @Table(name="ciclo_despacho") @SequenceGenerator(name="seq_id_ciclo_despacho", sequenceName="seq_id_ciclo_despacho")
public class DespachoCiclo implements Serializable {
	@Id @Column(name="id") @GeneratedValue(generator="seq_id_ciclo_despacho")
	private Integer id;
	
	@OneToOne @JoinColumn(name="id_ciclo")
	private Ciclo ciclo;
	
	@Column(name="data")
	private Date data;
	
	@Column(name="numero")
	private String numero;
	
	public DespachoCiclo() { }

	public Integer getId() { return id; }
	public void setId(Integer id) { this.id = id; }

	public Ciclo getCiclo() { return ciclo; }
	public void setCiclo(Ciclo ciclo) { this.ciclo = ciclo; }

	public Date getData() { return data; }
	public void setData(Date data) { this.data = data; }

	public String getNumero() { return numero; }
	public void setNumero(String numero) { this.numero = numero; }
}
