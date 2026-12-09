package br.com.mfap.sgpd.idioma.model;

import java.io.Serializable;
import java.util.Locale;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.persistence.Transient;

import org.jboss.seam.annotations.Name;

@Entity @Name("idioma") @Table(name="IDIOMA") @SequenceGenerator(name="seq", sequenceName="seq_id_idioma")
public class Idioma implements Serializable {
	@Id @Column(name="ID") @GeneratedValue(generator="seq")
	private Integer id;

	@Column(name="DESCRICAO")
	private String descricao;

	@Column(name="LINGUAGEM")
	private String linguagem;

	@Column(name="PAIS")
	private String pais;

	public Idioma() { }

	public Integer getId() { return this.id; }
	public void setId(Integer id) { this.id = id; }

	public String getDescricao() { return this.descricao; }
	public void setDescricao(String descricao) { this.descricao = descricao; }

	public String getLinguagem() { return this.linguagem; }
	public void setLinguagem(String linguagem) { this.linguagem = linguagem; }

	public String getPais() { return this.pais; }
	public void setPais(String pais) { this.pais = pais; }
	
	@Transient
	public Locale getLocale() {
		return new Locale(linguagem, pais);
	}
	
	public boolean equals(Object o) {
		if(o instanceof Idioma) {
			Idioma i = (Idioma)o;
			
			if(i.id.equals(id))
				return true;
		}
		
		return false;
	}
	
	public String toString() {
		return descricao;
	}
}
