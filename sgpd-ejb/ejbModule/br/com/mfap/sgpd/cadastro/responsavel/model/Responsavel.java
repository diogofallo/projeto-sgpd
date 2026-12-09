package br.com.mfap.sgpd.cadastro.responsavel.model;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

@Entity @Table(name="responsavel") @SequenceGenerator(name="seq_id_responsavel", sequenceName="seq_id_responsavel")
public class Responsavel implements Serializable {
	@Id @Column(name="id") @GeneratedValue(generator="seq_id_responsavel")
	private Integer id;
	
	@Column(name="nome")
	private String nome;
	
	@Column(name="email")
	private String email;
	
	@Column(name="ramal")
	private String ramal;
	
	public Responsavel() { }

	public Integer getId() { return id; }
	public void setId(Integer id) { this.id = id; }

	public String getNome() { return nome; }
	public void setNome(String nome) { this.nome = nome; }

	public String getEmail() { return email; }
	public void setEmail(String email) { this.email = email; }

	public String getRamal() { return ramal; }
	public void setRamal(String ramal) { this.ramal = ramal; }
	
	public boolean equals(Object o) {
		if(o instanceof Responsavel) {
			Responsavel r = (Responsavel)o;
			if(r.getId().equals(id)) {
				return true;
			}
		}
		
		return false;
	}
}
