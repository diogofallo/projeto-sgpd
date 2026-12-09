package br.com.mfap.sgpd.prj.participante.model;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity @Table(name="prj_categoria_participante")
public class PrjCategoriaParticipante implements Serializable {
	@Id @Column(name="id")
	private Integer id;
	
	@Column(name="descricao")
	private String descricao;
	
	@Column(name="codigo")
	private String codigo;
	
	@Column(name="xml")
	private int xml;
	
	public PrjCategoriaParticipante() { }
	
	public PrjCategoriaParticipante(Integer id) {
		this.id = id;
	}
	
	public Integer getId() { return id; }
	public void setId(Integer id) { this.id = id; }

	public String getDescricao() { return descricao; }
	public void setDescricao(String descricao) { this.descricao = descricao; }
	
	public String getCodigo() { return codigo; }
	public void setCodigo(String codigo) { this.codigo = codigo; }

	public int getXml() { return xml; }
	public void setXml(Integer xml) { this.xml = xml; }
}
