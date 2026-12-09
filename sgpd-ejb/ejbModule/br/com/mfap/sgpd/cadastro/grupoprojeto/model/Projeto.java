package br.com.mfap.sgpd.cadastro.grupoprojeto.model;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

import br.com.mfap.sgpd.grupo.model.Grupo;
import br.com.mfap.sgpd.usuario.model.Usuario;

@Entity @Table(name="projeto") @SequenceGenerator(name="seq_id_projeto", sequenceName="seq_id_projeto")
public class Projeto implements Serializable{
	@Id @Column(name="id") @GeneratedValue(generator="seq_id_projeto")
	private Integer id;
	
	@Column(name="titulo")
	private String titulo;
	
	@Column(name="data_criacao")
	private Date dataCriacao;

	@Column(name="descricao")
	private String descricao;
	
	@ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="id_usuario")
	private Usuario usuario;
	
	@OneToMany(mappedBy = "projeto", cascade={CascadeType.ALL}, fetch=FetchType.LAZY)
    private List<ProjetoPrjProjeto> projetoPrjProjeto;
	
	public Projeto () {}

	public Integer getId() {
		return id;
	}

	public List<ProjetoPrjProjeto> getProjetoPrjProjeto() {
		return projetoPrjProjeto;
	}

	public void setProjetoPrjProjeto(List<ProjetoPrjProjeto> projetoPrjProjeto) {
		this.projetoPrjProjeto = projetoPrjProjeto;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getTitulo() {
		return titulo;
	}

	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}

	public Date getDataCriacao() {
		return dataCriacao;
	}

	public void setDataCriacao(Date dataCriacao) {
		this.dataCriacao = dataCriacao;
	}

	public String getDescricao() {
		return descricao;
	}

	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}

	public Usuario getUsuario() {
		return usuario;
	}

	public void setUsuario(Usuario usuario) {
		this.usuario = usuario;
	}
	
	public boolean equals(Object o) {
		if(o instanceof Projeto) {
			Projeto g = (Projeto) o;
			if(g.getId().equals(this.id))
				return true;
		}
		
		return false;
	}
}
