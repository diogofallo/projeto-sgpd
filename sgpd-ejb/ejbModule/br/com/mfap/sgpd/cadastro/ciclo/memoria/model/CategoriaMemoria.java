package br.com.mfap.sgpd.cadastro.ciclo.memoria.model;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

@Entity @Table(name="tipo_categoria_memoria")
public class CategoriaMemoria implements Serializable {
	@Id @Column(name="id")
	private Integer id;
	
	@Column(name="descricao")
	private String descricao;
	
	@ManyToOne @JoinColumn(name="id_tipo_memoria")
	private TipoMemoria tipoMemoria;
	
	public CategoriaMemoria() { }
	
	public Integer getId() { return id; }
	public void setId(Integer id) { this.id = id; }
	
	public String getDescricao() { return descricao; }
	public void setDescricao(String descricao) { this.descricao = descricao; }
	
	public TipoMemoria getTipoMemoria() { return tipoMemoria; }
	public void setTipoMemoria(TipoMemoria tipoMemoria) { this.tipoMemoria = tipoMemoria; }
}
