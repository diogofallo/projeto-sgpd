package br.com.mfap.sgpd.cadastro.link.model;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

import br.com.mfap.sgpd.cadastro.categorialink.model.CategoriaLink;

@Entity @Table(name="link") @SequenceGenerator(name="seq_id_link", sequenceName="seq_id_link")
public class Link implements Serializable {
	@Id @Column(name="id") @GeneratedValue(generator="seq_id_link")
	private Integer id;
	
	@ManyToOne @JoinColumn(name="id_categoria_link")
	private CategoriaLink categoriaLink;
	
	@Column(name="url")
	private String url;
	
	@Column(name="titulo")
	private String titulo;
	
	public Link() { }

	public Integer getId() { return id; }
	public void setId(Integer id) { this.id = id; }

	public CategoriaLink getCategoriaLink() { return categoriaLink; }
	public void setCategoriaLink(CategoriaLink categoriaLink) { this.categoriaLink = categoriaLink; }

	public String getUrl() { return url; }
	public void setUrl(String url) { this.url = url; }

	public String getTitulo() { return titulo; }
	public void setTitulo(String titulo) { this.titulo = titulo; }
}
