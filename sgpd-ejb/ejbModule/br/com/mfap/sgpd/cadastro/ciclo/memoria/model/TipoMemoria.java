package br.com.mfap.sgpd.cadastro.ciclo.memoria.model;

import java.io.Serializable;
import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.Table;

@Entity @Table(name="tipo_memoria")
public class TipoMemoria implements Serializable {
	@Id @Column(name="id")
	private Integer id;
	
	@Column(name="descricao")
	private String descricao;
	
	@OneToMany(mappedBy="tipoMemoria")
	private List<CategoriaMemoria> categoriaMemoriaList;
	
	public TipoMemoria() { }

	public Integer getId() { return id; }
	public void setId(Integer id) { this.id = id; }

	public String getDescricao() { return descricao; }
	public void setDescricao(String descricao) { this.descricao = descricao; }

	public List<CategoriaMemoria> getCategoriaMemoriaList() { return categoriaMemoriaList; }
	public void setCategoriaMemoriaList(List<CategoriaMemoria> categoriaMemoriaList) { this.categoriaMemoriaList = categoriaMemoriaList; }
}
