package br.com.mfap.sgpd.prj.beneficio.model;

import java.io.Serializable;
import java.util.List;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.Table;

@Entity @Table(name="PRJ_TIPO_BENEFICIO")
public class PrjTipoBeneficio implements Serializable {
	@Id
	private Integer id;

	private String descricao;

	@OneToMany(mappedBy="tipoBeneficio")
	private List<PrjBeneficio> beneficioList;

	public PrjTipoBeneficio() { }
	
	public PrjTipoBeneficio(Integer id) { 
		this.id = id;
	}

	public Integer getId() { return this.id; }
	public void setId(Integer id) { this.id = id; }

	public String getDescricao() { return this.descricao; }
	public void setDescricao(String descricao) { this.descricao = descricao; }

	public List<PrjBeneficio> getBeneficioList() { return beneficioList; }
	public void setBeneficioList(List<PrjBeneficio> beneficioList) { this.beneficioList = beneficioList; }
}
