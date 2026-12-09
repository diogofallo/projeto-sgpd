package br.com.mfap.sgpd.prj.area.model;

import java.io.Serializable;
import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.Table;

@Entity @Table(name="prj_area")
public class PrjArea implements Serializable {
	@Id @Column(name="id")
	private Integer id;
	
	@Column(name="descricao")
	private String descricao;
	
	@ManyToOne @JoinColumn(name="id_area_pai")
	private PrjArea areaPai;
	
	@OneToMany(mappedBy="areaPai")
	private List<PrjArea> areaFilhosList;
	
	public PrjArea() { }
	
	public PrjArea(Integer id) {
		this.id = id;
	}

	public Integer getId() { return id; }
	public void setId(Integer id) { this.id = id; }

	public String getDescricao() { return descricao; }
	public void setDescricao(String descricao) { this.descricao = descricao; }

	public PrjArea getAreaPai() { return areaPai; }
	public void setAreaPai(PrjArea areaPai) { this.areaPai = areaPai; }

	public List<PrjArea> getAreaFilhosList() { return areaFilhosList; }
	public void setAreaFilhosList(List<PrjArea> areaFilhosList) { this.areaFilhosList = areaFilhosList; }
	
	public boolean equals(Object o) {
		if(o instanceof PrjArea) {
			PrjArea a = (PrjArea) o;
			if(a.id == null && id == null) {
				return true;
			} else if(a.id != null && id != null && id.equals(a.id)) {
				return true;
			}
		}
		
		return false;
	}
}
