package br.com.mfap.sgpd.acompanhamento.publicacao.model;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

import br.com.mfap.sgpd.prj.cronogramafisico.model.PrjCicloProjeto;

@Entity @Table(name="publicacoes") @SequenceGenerator(name="seq_id_publicacoes", sequenceName="seq_id_publicacoes")
public class Publicacao implements Serializable {
	@Id @Column(name="id") @GeneratedValue(generator="seq_id_publicacoes")
	private Integer id;
	
	@Column(name="origem")
	private String origem;
	
	@Column(name="evento")
	private String evento;
	
	@Column(name="local")
	private String local;
	
	@Column(name="artigo")
	private String artigo;
	
	@Column(name="autor")
	private String autor;
	
	@ManyToOne @JoinColumn(name="id_prj_ciclo_projeto")
	private PrjCicloProjeto prjCicloProjeto;
	
	@Column(name="mes")
	private Integer mes;
	
	public Publicacao() { }

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getOrigem() {
		return origem;
	}

	public void setOrigem(String origem) {
		this.origem = origem;
	}

	public String getEvento() {
		return evento;
	}

	public void setEvento(String evento) {
		this.evento = evento;
	}

	public String getLocal() {
		return local;
	}

	public void setLocal(String local) {
		this.local = local;
	}

	public String getArtigo() {
		return artigo;
	}

	public void setArtigo(String artigo) {
		this.artigo = artigo;
	}

	public PrjCicloProjeto getPrjCicloProjeto() {
		return prjCicloProjeto;
	}

	public void setPrjCicloProjeto(PrjCicloProjeto prjCicloProjeto) {
		this.prjCicloProjeto = prjCicloProjeto;
	}

	public Integer getMes() {
		return mes;
	}

	public void setMes(Integer mes) {
		this.mes = mes;
	}

	public String getAutor() {
		return autor;
	}

	public void setAutor(String autor) {
		this.autor = autor;
	}
}
