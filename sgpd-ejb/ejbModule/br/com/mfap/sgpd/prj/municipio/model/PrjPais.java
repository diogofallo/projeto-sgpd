package br.com.mfap.sgpd.prj.municipio.model;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity @Table(name="prj_pais")
public class PrjPais implements Serializable {
	@Id @Column(name="sigla")
	private String sigla;
	
	@Column(name="nome")
	private String nome;
	
	public PrjPais() { }
	
	public PrjPais(String sigla) {
		this.sigla = sigla;
	}

	public String getSigla() { return sigla; }
	public void setSigla(String sigla) { this.sigla = sigla; }

	public String getNome() { return nome; }
	public void setNome(String nome) { this.nome = nome; }
	
	public boolean equals(Object o) {
		if(o instanceof PrjPais) {
			PrjPais p = (PrjPais)o;
			if(p.getSigla().equals(sigla)) {
				return true;
			}
		}
		
		return false;
	}
}
