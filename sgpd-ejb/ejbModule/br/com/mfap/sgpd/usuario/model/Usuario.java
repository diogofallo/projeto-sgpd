package br.com.mfap.sgpd.usuario.model;

import java.io.Serializable;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

import org.jboss.seam.annotations.Name;

import br.com.mfap.sgpd.grupo.model.Grupo;
import br.com.mfap.sgpd.idioma.model.Idioma;
import br.com.mfap.sgpd.util.Crypto;

@Entity @Name("usuario") @Table(name="USUARIO") @SequenceGenerator(name="seq", sequenceName="seq_id_usuario")
public class Usuario implements Serializable {
	@Id @Column(name="ID") @GeneratedValue(generator="seq")
	private Integer id;

	@ManyToOne @JoinColumn(name="ID_IDIOMA")
	private Idioma idioma;
	
	@ManyToOne @JoinColumn(name="ID_GRUPO")
	private Grupo grupo;

	@Column(name="USERNAME")
	private String username;

	@Column(name="NOME")
	private String nome;

	@Column(name="PASSWORD")
	private String password;

	public Usuario() { }

	public Integer getId() { return this.id; }
	public void setId(Integer id) { this.id = id; }

	public Idioma getIdioma() { return this.idioma; }
	public void setIdioma(Idioma idioma) { this.idioma = idioma; }
	
	public Grupo getGrupo() { return grupo; }
	public void setGrupo(Grupo grupo) { this.grupo = grupo; }

	public String getUsername() { return this.username; }
	public void setUsername(String username) { this.username = username; }

	public String getNome() { return this.nome; }
	public void setNome(String nome) { this.nome = nome; }

	public String getPassword() { return this.password; }
	public void setPassword(String password) { 
		this.password = Crypto.toMD5(password); 
	}
}
