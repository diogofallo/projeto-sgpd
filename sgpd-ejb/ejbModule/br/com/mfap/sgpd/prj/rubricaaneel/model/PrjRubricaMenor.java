package br.com.mfap.sgpd.prj.rubricaaneel.model;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

@Entity @Table(name="prj_rubrica_menor")
public class PrjRubricaMenor implements Serializable {
	@Id @Column(name="id")
	private Integer id;
	
	@Column(name="descricao")
	private String descricao;
	
	@ManyToOne @JoinColumn(name="id_rubrica_aneel")
	private PrjRubricaAneel rubricaAneel;
	
	@Column(name="ordem")
	private Integer ordem;
	
	public PrjRubricaMenor() { }
	
	public PrjRubricaMenor(Integer id) {
		this.id = id;
	}

	public Integer getId() { return id; }
	public void setId(Integer id) { this.id = id; }

	public String getDescricao() { return descricao; }
	public void setDescricao(String descricao) { this.descricao = descricao; }

	public PrjRubricaAneel getRubricaAneel() { return rubricaAneel; }
	public void setRubricaAneel(PrjRubricaAneel rubricaAneel) { this.rubricaAneel = rubricaAneel; }

	public Integer getOrdem() { return ordem; }
	public void setOrdem(Integer ordem) { this.ordem = ordem; }

	public boolean equals(Object o) {
		if(o instanceof PrjRubricaMenor) {
			PrjRubricaMenor r = (PrjRubricaMenor) o;
			if(r.getId().equals(id)) {
				return true;
			}
		}
		
		return false;
	}
	
	public int hashCode() {
		if(id == null)
			return super.hashCode();
		else
			return id;
	}
}
