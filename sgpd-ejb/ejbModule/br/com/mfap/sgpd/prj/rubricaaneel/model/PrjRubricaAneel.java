package br.com.mfap.sgpd.prj.rubricaaneel.model;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity @Table(name="prj_rubrica_aneel")
public class PrjRubricaAneel implements Serializable {
	@Id @Column(name="id")
	private Integer id;
	
	@Column(name="descricao")
	private String descricao;
	
	@Column(name="tipo_recurso")
	private String tipoRecurso;
	
	@Column(name="ordem")
	private Integer ordem;
	
	@Column(name="codigo")
	private String codigo;
	
	@Column(name="xml")
	private int xml;
	
	public PrjRubricaAneel() { }
	
	public PrjRubricaAneel(Integer id) {
		this.id = id;
	}

	public Integer getId() { return id; }
	public void setId(Integer id) { this.id = id; }

	public String getDescricao() { return descricao; }
	public void setDescricao(String descricao) { this.descricao = descricao; }

	public String getTipoRecurso() { return tipoRecurso; }
	public void setTipoRecurso(String tipoRecurso) { this.tipoRecurso = tipoRecurso; }
	
	public Integer getOrdem() { return ordem; }
	public void setOrdem(Integer ordem) { this.ordem = ordem; }
	
	public String getCodigo() { return codigo; }
	public void setCodigo(String codigo) { this.codigo = codigo; }

	public int getXml() { return xml; }
	public void setXml(Integer xml) { this.xml = xml; }
	
	public boolean equals(Object o) {
		if(o instanceof PrjRubricaAneel) {
			PrjRubricaAneel r = (PrjRubricaAneel) o;
			if(r.getId().equals(id)) {
				return true;
			}
		}
		
		return false;
	}
}
